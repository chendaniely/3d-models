"""The bunny ball holder (S39 to S42): a pickleball snaps up past a closed rim into a round shell,
a bunny's head glues onto the shell's neck, a keyring goes through a loop behind the ears (A) or
on the back of the head (B), above the holder's centre of mass, and the eyes and X mouth are sunk
into the face for a paint pen or a second colour. The fit is measured on the built STLs, at both
ball sizes."""

from __future__ import annotations

import json
import math
import struct
import subprocess
from functools import cache
from pathlib import Path

import pytest

import bunny
import models
from conftest import body, params

MODELS = Path(__file__).resolve().parent.parent / "models"
EAR = models.Model(MODELS / "bunny-ball-holder-ear-loop")
BACK = models.Model(MODELS / "bunny-ball-holder-back-loop")
BOTH = pytest.mark.parametrize("model", [EAR, BACK], ids=["ear-loop", "back-loop"])
SIZES = pytest.mark.parametrize("ball_d", [74.0, 73.0], ids=["outdoor", "indoor"])
INLAYS = ("Eye R inlay", "Eye L inlay", "Mouth inlay")
BALL_G = 26.0  # a pickleball weighs 22 to 26.5 g
ROD_R = 2.5  # half a 5 mm keyring's wire, or a small carabiner's


@cache
def vertices(path: Path) -> frozenset[tuple[float, float, float]]:
    """Every corner of a binary STL's triangles."""
    data = path.read_bytes()
    count = struct.unpack_from("<I", data, 80)[0]
    return frozenset(
        struct.unpack_from("<3f", data, 84 + 50 * i + 12 * k)
        for i in range(count)
        for k in (1, 2, 3)
    )


def stl(model: models.Model, ball_d: float) -> Path:
    return model.built("stl") if ball_d == 74.0 else model.sized("73 mm")


def inside(model: models.Model, ball_d: float) -> list[tuple[float, float, float]]:
    """The corners on the shell's inside: nearer the ball's centre than the middle of the wall."""
    p = params(model)
    middle = ball_d / 2 + p["ball_gap"] + p["wall"] / 2
    return [v for v in vertices(stl(model, ball_d)) if math.hypot(*v) < middle]


def rim(model: models.Model, ball_d: float) -> tuple[float, float]:
    """The shell's narrowest opening below the ball's equator: its radius, and its depth."""
    radius, depth = min((math.hypot(x, y), -z) for x, y, z in inside(model, ball_d) if z < 0)
    return radius, depth


@BOTH
def test_the_head_the_body_and_each_inlay_are_closed_bodies(model: models.Model) -> None:
    for name in ("Head", "Body", *INLAYS):
        b = body(model, name)
        assert b["closed"] and b["volume_mm3"] > 0
    assert body(model, "Head")["kernel"]["shells"] == 1  # the ears and the loop fused on
    assert body(model, "Body")["kernel"]["shells"] == 1  # the arms, the neck and the peg


@BOTH
def test_it_is_saved_for_an_outdoor_ball_and_comes_in_an_indoor_size(model: models.Model) -> None:
    p = params(model)
    assert p["ball_d"] == pytest.approx(74.0)
    assert models.sizes(model) == {"73 mm": {"ball_d": "73 mm"}}
    assert "clearance" not in p  # the gallery reads `clearance` as a dowel's printer fit


@BOTH
@SIZES
def test_nothing_touches_the_ball(model: models.Model, ball_d: float) -> None:
    p = params(model)
    nearest = min(math.hypot(*v) for v in vertices(stl(model, ball_d)))
    assert nearest == pytest.approx(ball_d / 2 + p["ball_gap"], abs=0.02)
    assert p["ball_gap"] >= 0.1


@BOTH
@SIZES
def test_the_ball_snaps_past_the_rim_and_barely_rattles(model: models.Model, ball_d: float) -> None:
    radius, depth = rim(model, ball_d)
    assert 0.4 <= ball_d - 2 * radius <= 1.2
    drop = depth - math.sqrt((ball_d / 2) ** 2 - radius**2)  # until the ball sits on the rim
    assert drop <= 1.5


@BOTH
@SIZES
def test_the_rim_is_a_closed_hoop_under_the_window(model: models.Model, ball_d: float) -> None:
    p = params(model)
    band = [v for v in inside(model, ball_d) if -p["grip"] <= v[2] <= -p["grip"] + 1]
    sectors = {int(math.degrees(math.atan2(y, x)) // 30) for x, y, _ in band}
    assert len(sectors) == 12  # the rim runs all the way round, the front included
    assert p["window_z"] - p["window_r"] >= -p["grip"] + 3.5


@BOTH
def test_the_indoor_size_is_the_same_holder_round_a_smaller_ball(model: models.Model) -> None:
    big, small = vertices(stl(model, 74.0)), vertices(stl(model, 73.0))

    def span(points, axis):
        return max(v[axis] for v in points) - min(v[axis] for v in points)

    assert span(big, 0) - span(small, 0) == pytest.approx(1.0, abs=0.02)
    assert max(v[2] for v in big) - max(v[2] for v in small) == pytest.approx(0.5, abs=0.02)


@BOTH
def test_the_shell_ends_grip_below_the_equator_its_arms_on_the_plate(model: models.Model) -> None:
    p, b = params(model), body(model, "Body")["bbox"]
    assert b["min"][2] == pytest.approx(-p["grip"], abs=0.01)
    assert 100 <= b["max"][0] - b["min"][0] <= 110  # the arms' tips
    feet = [v for v in vertices(model.built("stl")) if v[2] < -p["grip"] + 0.01]
    assert max(abs(x) for x, _, _ in feet) > p["r_out"] + 5  # each arm's tip stands on the plate


@BOTH
def test_the_peg_goes_into_the_socket_with_play_and_room_for_glue(model: models.Model) -> None:
    p = params(model)
    assert p["socket_r"] - p["peg_r"] == pytest.approx(p["peg_play"])
    assert 0.1 <= p["peg_play"] <= 0.3
    assert p["socket_depth"] - p["peg_l"] >= 0.3
    top = body(model, "Body")["bbox"]["max"][2]
    assert top == pytest.approx(p["neck_top"] + p["peg_l"], abs=0.01)


@BOTH
def test_the_head_stands_flat_on_the_neck_and_covers_it(model: models.Model) -> None:
    p, head = params(model), body(model, "Head")
    h = head["bbox"]
    assert h["min"][2] == pytest.approx(p["neck_top"], abs=0.01)
    assert 70 <= h["max"][2] - h["min"][2] <= 80  # to the ears' tips
    assert 57 <= h["max"][0] - h["min"][0] <= 62
    lift = p["head_lift"] / (p["head_r"] * p["head_sz"])
    assert p["head_r"] * p["head_sy"] * math.sqrt(1 - lift**2) > p["neck_r"]  # the flat's width
    assert head["face_types"]["cylinder"] >= 3  # the socket and both eyes are cut into it


@BOTH
def test_the_inlays_fill_two_eyes_and_an_x_mouth_sunk_into_the_face(model: models.Model) -> None:
    p, inlays = params(model), [body(model, name) for name in INLAYS]
    eye = math.pi * p["eye_r"] ** 2
    mouth = 2 * p["mouth_w"] * p["mouth_l"] - p["mouth_w"] ** 2  # two strokes, crossed once
    for inlay, area in zip(inlays, (eye, eye, mouth), strict=True):
        assert inlay["volume_mm3"] == pytest.approx(area * p["recess"], rel=0.15)
        assert inlay["bbox"]["max"][1] < 0  # on the face, towards -Y
    assert 0.6 <= p["recess"] <= 1.2


@BOTH
def test_the_loop_hangs_the_holder_from_above_its_centre_of_mass(model: models.Model) -> None:
    p, parts = params(model), [body(model, name) for name in ("Head", "Body", *INLAYS)]
    mass = BALL_G + sum(b["mass_g"] for b in parts)  # printed solid, the ball's centre at z = 0
    centre = sum(b["mass_g"] * b["center_of_mass"][2] for b in parts) / mass
    assert p["loop_z"] + p["loop_R"] - p["loop_r"] > centre + 10  # where the keyring bears
    assert 2 * (p["loop_R"] - p["loop_r"]) >= 2 * ROD_R + 0.5


def test_the_ear_loop_stands_behind_the_ears_clear_of_the_head() -> None:
    p = params(EAR)
    assert p["loop_R"] + p["loop_r"] - p["loop_up"] >= 2  # sunk into the head
    assert p["loop_z"] - ROD_R > p["head_z"] + p["head_r"] * p["head_sz"]  # a rod clears its top
    assert p["loop_y"] - p["loop_r"] > p["ear_r"] * p["ear_sy"]  # behind the ears
    ring = [v for v in vertices(EAR.built("stl")) if abs(v[0]) < 8 and abs(v[1] - p["loop_y"]) < 3]
    top = p["loop_z"] + p["loop_R"] + p["loop_r"]
    assert max(v[2] for v in ring) == pytest.approx(top, abs=0.3)  # the ring is built there


def test_the_back_loop_stands_off_the_back_of_the_head() -> None:
    p = params(BACK)
    assert 2 * p["loop_r"] - p["loop_gap"] >= 2  # sunk into the head
    assert p["loop_y"] - ROD_R > p["head_r"] * p["head_sy"]  # a rod clears the head's back
    back = body(BACK, "Head")["bbox"]["max"][1]
    assert back == pytest.approx(p["loop_y"] + p["loop_R"] + p["loop_r"], abs=0.01)


@BOTH
def test_the_notes_give_the_fit_numbers(model: models.Model) -> None:
    p = params(model)
    notes = " ".join(models.read_yml(model)["notes"].split())  # Markdown: a line break is a space
    radius, _ = rim(model, 74.0)
    assert f"about {74.0 - 2 * radius:.1f} mm narrower than the ball" in notes
    assert f"{2 * p['peg_play']:.1f} mm wider than the peg" in notes
    assert f"sunk {p['recess']:g} mm" in notes
    assert f"its {2 * (p['loop_R'] - p['loop_r']):g} mm hole" in notes


@BOTH
def test_the_saved_design_is_the_generators(model: models.Model) -> None:
    saved = json.loads(model.design.read_text(encoding="utf-8"))["params"]
    made = [c["params"] for c in bunny.design(model.slug) if c["command"] == "parameters.add"]
    pairs = [(s["name"], s["expr"], s["comment"]) for s in saved]
    assert pairs == [(m["name"], m["expression"], m["comment"]) for m in made]


def test_the_generator_runs_the_cli_solidcraft_cli_names(monkeypatch: pytest.MonkeyPatch) -> None:
    monkeypatch.setenv("SOLIDCRAFT_CLI", "/opt/other/solidcraft-cli")
    assert bunny.cli() == "/opt/other/solidcraft-cli"
    monkeypatch.delenv("SOLIDCRAFT_CLI")
    assert bunny.cli() == "solidcraft-cli"


def test_the_generator_refuses_a_folder_that_is_not_a_git_repo(tmp_path: Path) -> None:
    with pytest.raises(subprocess.CalledProcessError):
        bunny.git_dir(tmp_path)  # not into the folder itself, where its scripts would be committed
