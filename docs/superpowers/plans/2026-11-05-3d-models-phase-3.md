# 3d-models Phase 3: the bunny ball holder, implementation plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development
> (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use
> checkbox (`- [ ]`) syntax for tracking. The project's `AGENTS.md` holds every rule for running
> it and outranks this header where they differ. Moved in from a scratch folder at Dan's word
> (Phase 3 Q&A 5), its four tasks folded into one, since one generator writes every part of both
> versions; **revised at Phase 3's start** after the
> [phase-start council](2026-11-05-3d-models-phase-3-start-council.md) and Dan's answers to it
> (Q&A 6 to 8). Every listing below was run in the `phase-3` working tree before it went in. Dan
> chose to run it inline (Q&A 4).

**Goal:** a round bunny that holds a pickleball in its shell, the ball showing through a window in
front, its head glued onto a peg, its eyes and X mouth sunk for a paint pen or a second colour; in
two versions, a keyring loop behind the ears (A) and one on the back of the head (B) (Q&A 1 and
7), each with STLs for a 74 mm outdoor ball and a 73 mm indoor one, on the gallery as it is (Q&A
8).

**Architecture:** one generator, `scripts/bunny.py`, writes each version's SolidCraft command
script to the git directory, as `scripts/gauges.py` does the gauges'; `solidcraft-cli run` saves
each design as `models/<slug>/<slug>.sc`, every size a parameter, and Phase 1's `make models`
builds its STLs, picture and measurements. A test holds the fit, the joint, the loops and the face
to the spec from the measurements and the built STLs at both sizes; `make bunny-check` runs
SolidCraft's interference check on both designs.

**Tech Stack:** Phase 1's pipeline (Python 3.12 under uv, Quarto 1.11.6) with solidcraft-cli
0.63.0 (decided without Dan 7); PETG; a 74 mm outdoor pickleball, or a 73 mm indoor one.

**Spec:** `docs/superpowers/specs/2026-11-05-3d-models-design.md`

**Now:** Phase 3 merged (#9), its live pages checked. No phase is planned; S43 to S45 wait in Later.

***

## Global Constraints

- Every Phase 1 and Phase 2 constraint that applies holds (their plans' *Global Constraints*).
- The sizes and fits are the spec's *The bunny ball holder's design calls*, and the parameters in
  `scripts/bunny.py` carry them; S39 to S42 are the scenarios.
- Millimetres, Z up, the ball's centre at the origin, the face towards -Y.
- Nothing in the repo names the character the bunny resembles, and the photo Dan shared stays out:
  the print in it isn't his.
- No standing push OK: each push waits for `make leaks privacy models-check` to pass and for Dan's
  OK naming every STL and picture it adds (`AGENTS.md`; Q&A 8 settled the likeness).

## Review Focus

1. **A ball of another size:** an indoor ball (73 mm) must snap in and not rattle; the tests read
   the 73 mm STLs as well as the 74 mm ones, and `--check` runs at both sizes.
2. **A peg too tight on a real printer:** 0.15 mm a side may bind on a printer that prints wide;
   the socket's mouth is bevelled, and the notes say to sand the peg or set `peg_play` to 0.25 mm.
3. **Overhangs and first layers:** the head's underside, the ears, the loop, the arms and the
   inside of the shell's dome need tree supports, and the rim a brim; the print settings say so.
   Not testable here.
4. **A loop pulling out, or hanging the holder head-down:** each loop is one body with the head,
   sunk at least 2 mm, and above the holder's centre of mass; the tests hold all three.
5. **Paint-pen recesses too shallow to see:** the inlays' volumes prove the recesses are 0.8 mm
   deep over the eyes' and the mouth's areas; the notes give the depth.

***

### Task 1: The bunny ball holder, both versions

> **Built differently** (closed 2026-12-14; commits `e9e8b2d`, `c1aa296`): the review's small
> fixes, after the listing below: the interference check is `make bunny-check`, as `AGENTS.md`'s
> *Commands* asks, listed in the README; `scripts/bunny.py` runs the CLI that `SOLIDCRAFT_CLI`
> names and asks git for its directory with `check=True`; the window's comment says 3.5 mm; the
> tests also compare each saved design's parameter comments with the generator's, read the 73 mm
> STLs in the closed-hoop test at the spec's 3.5 mm, and test `cli()` and `git_dir()`; `bunny` is
> first-party in `pyproject.toml`. The listing stays as planned.

**Ruling:** the peg's play (0.1 to 0.3 mm), the glue room (0.3 mm or more) and the inlays' depth
(within 15%) are held by ranges, not S40's and S42's exact 0.15, 0.5 and 0.8 mm, so S43 can tune
`peg_play` without a test change; the build is exact. If wrong: a drift inside the range goes
unseen until a print.

**Ruling:** the no-touch test reads the STL's corners, which sit on the true surface; its flat
facets sag up to 0.026 mm inwards, so the ball has about 0.124 mm in the mesh against the design's
0.15. `make bunny-check` checks the exact solids. If wrong: nothing, at that size.

Task 1's review findings, which its close named by number only (the reports aren't in the repo):

| Finding | Severity | Where | Fate |
|---|---|---|---|
| Standards 1: the interference check a raw command | Minor | `scripts/bunny.py:9-11` | fixed, `make bunny-check` (`c1aa296`) |
| Standards 2: the CLI's name hard-coded | Minor | `scripts/bunny.py:360-363` | fixed, `SOLIDCRAFT_CLI` (`c1aa296`) |
| Standards 3: `check()` and `__main__` untested | Minor | `scripts/bunny.py` | phase-end list |
| Standards 4: `git_dir` without `check=True` | Minor | `scripts/bunny.py:333-337` | fixed (`c1aa296`) |
| Standards 5 to 11: the version chosen by slug, `loop()`'s fixed `translate`, `neck_top` twice, `SIZES`'s name, the tuple of constants, `vertices()` and `INLAYS` duplicated | Minor | `scripts/bunny.py`, `tests/test_bunny_ball_holder.py` | phase-end list |
| Standards 12: `bunny` not first-party for ruff | Minor | `pyproject.toml:35` | fixed (`c1aa296`) |
| Spec 1: the window's comment said 3 mm | Minor | `scripts/bunny.py:70` | fixed, designs saved again (`c1aa296`) |
| Spec 2 and 6: the hoop test's bound, and only at 74 mm | Minor | `tests/test_bunny_ball_holder.py:98-101` | fixed (`c1aa296`) |
| Spec 3 and 5: ranges, not the spec's exact numbers | Minor | `tests/test_bunny_ball_holder.py:128-129, 152` | ruling, above |
| Spec 4: the STL's facets sag 0.026 mm | Minor | `tests/test_bunny_ball_holder.py:82` | ruling, above |
| Spec 7: S41 overstated how the holder hangs | Minor | the spec's S41 | fixed in the close (`5240621`), and again in `ce9427e` |

**Tier:** 2 · **Scenarios:** S39, S40, S41, S42

**Files:**
- Create: `scripts/bunny.py`, `tests/test_bunny_ball_holder.py`
- Create: `models/bunny-ball-holder-ear-loop/` and `models/bunny-ball-holder-back-loop/`, each
  holding `model.yml`, the design `<slug>.sc` and what `make models` builds from it
- Modify: the spec (S39 to S42 built), `README.md` (its status), the plan (the close)

**Interfaces:**
- Consumes: `scripts/models.py`'s `Model`, `sizes()` and `read_yml()`; `tests/conftest.py`'s
  `body()` and `params()`; `make models`.
- Produces: two models whose bodies are `Body`, `Head`, `Eye R inlay`, `Eye L inlay` and
  `Mouth inlay`, with the parameters `scripts/bunny.py` names (`ball_d`, `ball_gap`, `grip`,
  `peg_play`, `recess`, `loop_R`, `loop_y`, `loop_z`, and the rest); `bunny.design(slug)`.

- [x] **Step 0: Record the base:** `git rev-parse HEAD > "$(git rev-parse --git-dir)/TASK_BASE"`.
- [x] **Step 1: Write the failing test,** `tests/test_bunny_ball_holder.py`:

```python
"""The bunny ball holder (S39 to S42): a pickleball snaps up past a closed rim into a round shell,
a bunny's head glues onto the shell's neck, a keyring goes through a loop behind the ears (A) or
on the back of the head (B), above the holder's centre of mass, and the eyes and X mouth are sunk
into the face for a paint pen or a second colour. The fit is measured on the built STLs, at both
ball sizes."""

from __future__ import annotations

import json
import math
import struct
from functools import cache
from pathlib import Path

import bunny
import pytest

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
def test_the_rim_is_a_closed_hoop_under_the_window(model: models.Model) -> None:
    p = params(model)
    band = [v for v in inside(model, 74.0) if -p["grip"] <= v[2] <= -p["grip"] + 1]
    sectors = {int(math.degrees(math.atan2(y, x)) // 30) for x, y, _ in band}
    assert len(sectors) == 12  # the rim runs all the way round, the front included
    assert p["window_z"] - p["window_r"] >= -p["grip"] + 3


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
    assert [(s["name"], s["expr"]) for s in saved] == [(m["name"], m["expression"]) for m in made]
```

- [x] **Step 2: Run it; watch it fail.** `make test`. Expected: the new tests fail, each for a
  missing model (`FileNotFoundError` for its eval.json) or, over a build from before the council,
  for the council's findings (no `ball_gap`, an open rim, B's loop below the centre of mass, the
  arms off the plate, the notes' numbers); the rest pass.
- [x] **Step 3: Write the generator,** `scripts/bunny.py`:

```python
# /// script
# requires-python = ">=3.12"
# ///
"""The bunny ball holder's designs: writes <git dir>/<slug>-script.json for the repo given as
argv[1], one per version, the keyring loop behind the ears or on the back of the head; each, run
by solidcraft-cli, saves models/<slug>/<slug>.sc. Then `make models` builds them.

    uv run scripts/bunny.py .            then, for each:  solidcraft-cli run <the script>
    uv run scripts/bunny.py . --check    each saved design at 74 and 73 mm, with a test ball and
                                         a 5 mm rod through its loop: SolidCraft's interference
                                         check must find no overlap (needs solidcraft-cli)

Millimetres, Z up, the ball's centre at the origin, the face towards -Y. Five bodies: Body (the
shell that holds the ball, its arms, its neck and the peg), Head (glued onto the peg, with the
loop) and the three inlays (the eyes and the X mouth, in a second colour). Every size is a
parameter of the saved design: changing ball_d (73 mm for an indoor ball) rebuilds the holder."""

import json
import math
import subprocess
import sys
import tempfile
from pathlib import Path

EAR, BACK = "bunny-ball-holder-ear-loop", "bunny-ball-holder-back-loop"
INLAYS = ("Eye R inlay", "Eye L inlay", "Mouth inlay")

# The sizes the chamfers' edge picks are worked out from; each pick then follows its edge.
BALL_D, BALL_GAP, WALL, GRIP, NECK_H, PEG_R, PEG_L, PEG_PLAY, CHAMFER = (
    74,
    0.15,
    2.4,
    6.5,
    4,
    4,
    6.5,
    0.15,
    0.5,
)


def P(name, expr, comment, unit=None):
    p = {"name": name, "expression": expr, "comment": comment}
    if unit is not None:
        p["unit"] = unit
    return {"command": "parameters.add", "params": p}


def cmd(command, **params):
    return {"command": command, "params": params}


SIZES = [
    P("ball_d", f"{BALL_D} mm", "the ball: 74 mm for an outdoor ball, about 73 for an indoor one"),
    P(
        "ball_gap",
        f"{BALL_GAP} mm",
        "room round the ball inside the shell: small, so it can't rattle",
    ),
    P("wall", f"{WALL} mm", "the shell's thickness"),
    P(
        "grip",
        f"{GRIP} mm",
        "how far below the ball's equator the shell reaches: the ball snaps past",
    ),
    P("chamfer", f"{CHAMFER} mm", "the rim's, the socket's and the peg's bevels"),
    P("r_in", "ball_d / 2 + ball_gap", "the shell's inside"),
    P("r_out", "r_in + wall", "the shell's outside"),
    P("window_r", "18 mm", "the round window in front, where the ball shows"),
    P("window_z", "15 mm", "the window's centre: its bottom stays 3 mm above the rim"),
    P("arm_r", "4.5 mm", "the stubby arms"),
    P("arm_in", "4 mm", "how far inside the shell's outside each arm starts"),
    P("arm_y", "-6 mm", "each arm's shoulder, forward of the ball's centre"),
    P("arm_z", "6 mm", "each arm's shoulder, above the ball's centre"),
    P("arm_reach", "12.5 mm", "each arm's tip, out past its shoulder"),
    P("arm_fwd", "4 mm", "each arm's tip, forward of its shoulder"),
    P("foot", "1 mm", "how far each tip sinks below the rim, cut flat as a foot on the plate"),
    P("neck_r", "12 mm", "the neck on top of the shell"),
    P("neck_h", f"{NECK_H} mm", "the neck's height above the shell"),
    P("neck_top", "r_out + neck_h", "where the head sits"),
    P("peg_r", f"{PEG_R} mm", "the peg on the neck that the head glues onto"),
    P("peg_l", f"{PEG_L} mm", "the peg's length"),
    P("peg_play", f"{PEG_PLAY} mm", "room on each side of the peg in the head's socket"),
    P("socket_r", "peg_r + peg_play", "the head's socket"),
    P("socket_depth", "7 mm", "the socket's depth: deeper than the peg, for the glue"),
    P("head_r", "29 mm", "half the head's width"),
    P("head_sy", "0.92", "the head's depth, as a share of its width", unit=""),
    P("head_sz", "0.88", "the head's height, as a share of its width", unit=""),
    P("head_lift", "22 mm", "the head's centre above where it sits: its bottom is cut flat"),
    P("head_z", "neck_top + head_lift", "the head's centre"),
    P("ear_r", "9 mm", "an ear, before it is stretched"),
    P("ear_sx", "0.8", "an ear's width, as a share of ear_r", unit=""),
    P("ear_sy", "0.5", "an ear's thickness, as a share of ear_r", unit=""),
    P("ear_sz", "2", "an ear's length, as a share of ear_r", unit=""),
    P("ear_x", "13 mm", "each ear's centre off the middle"),
    P("ear_lift", "35.5 mm", "the ears' centres above the head's"),
    P("ear_tilt", "10 deg", "how far each ear leans out", unit="deg"),
    P(
        "recess",
        "0.8 mm",
        "how deep the eyes and the mouth are sunk, for a paint pen or the inlays",
    ),
    P("eye_r", "2 mm", "an eye"),
    P("eye_x", "9 mm", "each eye off the middle"),
    P("eye_up", "2 mm", "the eyes above the head's centre"),
    P("mouth_w", "1.6 mm", "each stroke of the X mouth: its width"),
    P("mouth_l", "7 mm", "each stroke of the X mouth: its length"),
    P("mouth_down", "8 mm", "the mouth below the head's centre"),
    P("loop_R", "5 mm", "the keyring loop: its ring, to the middle of its wire"),
    P("loop_r", "2 mm", "the loop's wire; its hole is 2 * (loop_R - loop_r) across"),
]

EAR_LOOP = [
    P("loop_y", "8 mm", "the loop's centre behind the head's, behind the ears"),
    P("loop_up", "4.5 mm", "the loop's centre above the head's surface there"),
    P(
        "loop_z",
        "head_z + head_r * head_sz * sqrt(1 - pow(loop_y / (head_r * head_sy), 2)) + loop_up",
        "the loop's centre height",
    ),
]

BACK_LOOP = [
    P("loop_gap", "1.5 mm", "the loop's hole, off the back of the head"),
    P("loop_z", "head_z", "the loop's centre height: the head's, above the centre of mass"),
    P(
        "loop_y",
        "head_r * head_sy + loop_R - loop_r + loop_gap",
        "the loop's centre behind the head's",
    ),
]

ARM_DZ = "(arm_r - grip - foot - arm_z) / 1 mm"  # the tip's drop below the shoulder, a number
ARM_LEN = f"sqrt(pow(arm_reach / 1 mm, 2) + pow(arm_fwd / 1 mm, 2) + pow({ARM_DZ}, 2)) * 1 mm"


def ellipsoid(name, inset=None):
    """The head's shape, or (with `inset`) the same shape that much smaller on every half-axis."""
    radius = "head_r" if inset is None else f"head_r - {inset}"
    factors = (
        [1, "head_sy", "head_sz"]
        if inset is None
        else [
            1,
            f"(head_r * head_sy - {inset}) / ({radius})",
            f"(head_r * head_sz - {inset}) / ({radius})",
        ]
    )
    return [  # scaled at the origin, then moved: solid.scale's origin takes numbers only
        cmd("solid.sphere", radius=radius, body_name=name),
        cmd("solid.scale", bodies=[name], factors=factors),
        cmd("solid.move", bodies=[name], translate=[0, 0, "head_z"]),
    ]


def loop(axis, translate):
    """The keyring loop: a ring turned so its hole runs along `axis`, moved, fused to the head."""
    turn = [1, 0, 0] if axis == "Y" else [0, 1, 0]  # the ring's hole starts along Z
    return [
        cmd("solid.torus", major="loop_R", minor="loop_r", body_name="Loop"),
        cmd("solid.move", bodies=["Loop"], axis=turn, angle="90 deg"),
        cmd("solid.move", bodies=["Loop"], translate=translate),
        cmd("solid.combine", target="Head", tools=["Loop"], operation="join"),
    ]


def chamfer(body, x, z):
    """Bevel the round edge through (x, 0, z) on `body`; the pick follows it as sizes change."""
    return cmd(
        "solid.chamfer", edges=[[round(x, 3), 0, round(z, 3)]], distance="chamfer", body=body
    )


def shell():
    """The shell round the ball, with its arms, neck and peg. The inside is cut last, so nothing
    joined to it reaches in towards the ball; its rim is a closed hoop under the window."""
    r_in = BALL_D / 2 + BALL_GAP
    neck_top = r_in + WALL + NECK_H
    ops = [
        cmd("solid.sphere", radius="r_out", body_name="Body"),
        cmd(
            "solid.cylinder",
            radius="neck_r",
            height="neck_top - r_in",
            base=[0, 0, "r_in"],
            operation="join",
            targets=["Body"],
        ),
        cmd(
            "solid.cylinder",
            radius="peg_r",
            height="peg_l",
            base=[0, 0, "neck_top"],
            operation="join",
            targets=["Body"],
        ),
    ]
    for side in ("", "-"):  # each arm leans forward and down, its rounded tip a foot on the plate
        ops += [
            cmd(
                "solid.cylinder",
                radius="arm_r",
                height=ARM_LEN,
                base=[f"{side}(r_out - arm_in)", "arm_y", "arm_z"],
                axis=[f"{side}arm_reach / 1 mm", "-arm_fwd / 1 mm", ARM_DZ],
                operation="join",
                targets=["Body"],
            ),
            cmd(
                "solid.sphere",
                radius="arm_r",
                center=[
                    f"{side}(r_out - arm_in + arm_reach)",
                    "arm_y - arm_fwd",
                    "arm_r - grip - foot",
                ],
                operation="join",
                targets=["Body"],
            ),
        ]
    return ops + [
        cmd("solid.sphere", radius="r_in", operation="cut", targets=["Body"]),
        cmd(
            "solid.box",
            length="2 * r_out + 40 mm",
            width="2 * r_out + 40 mm",
            height="r_out",
            center=[0, 0, "-grip - r_out / 2"],
            operation="cut",
            targets=["Body"],
        ),
        cmd(
            "solid.cylinder",
            radius="window_r",
            height="r_out + 20 mm",
            base=[0, 0, "window_z"],
            axis=[0, -1, 0],
            operation="cut",
            targets=["Body"],
        ),
        chamfer("Body", math.sqrt(r_in**2 - GRIP**2), -GRIP),  # the rim's inner edge: a lead-in
        chamfer("Body", PEG_R, neck_top + PEG_L),  # the peg's tip
    ]


def head(ear_loop):
    """The head: a squashed sphere with two leaning ears and the loop, its bottom cut flat round
    a socket for the peg; then the face sunk into it."""
    neck_top = BALL_D / 2 + BALL_GAP + WALL + NECK_H
    ops = ellipsoid("Head")
    for side, name, tilt in (("", "Ear R", "ear_tilt"), ("-", "Ear L", "-ear_tilt")):
        ops += [
            cmd("solid.sphere", radius="ear_r", body_name=name),
            cmd("solid.scale", bodies=[name], factors=["ear_sx", "ear_sy", "ear_sz"]),
            cmd("solid.move", bodies=[name], axis=[0, 1, 0], angle=tilt),
            cmd("solid.move", bodies=[name], translate=[f"{side}ear_x", 0, "head_z + ear_lift"]),
            cmd("solid.combine", target="Head", tools=[name], operation="join"),
        ]
    ops += loop("Y", [0, "loop_y", "loop_z"]) if ear_loop else loop("X", [0, "loop_y", "loop_z"])
    ops += [
        cmd(
            "solid.box",
            length="4 * head_r",
            width="4 * head_r",
            height="2 * head_r",
            center=[0, 0, "neck_top - head_r"],
            operation="cut",
            targets=["Head"],
        ),
        cmd(
            "solid.cylinder",
            radius="socket_r",
            height="socket_depth + 1 mm",
            base=[0, 0, "neck_top - 1 mm"],
            operation="cut",
            targets=["Head"],
        ),
        chamfer("Head", PEG_R + PEG_PLAY, neck_top),  # the socket's mouth, a first layer
    ]
    return ops + face()


def face():
    """The eyes and the X mouth: shapes run out through the face, each kept only where it crosses
    the head's outer `recess` of skin. Those are the three inlays; they are cut from the head,
    kept."""
    ops = ellipsoid("Skin") + ellipsoid("Skin core", inset="recess")
    ops.append(cmd("solid.combine", target="Skin", tools=["Skin core"], operation="cut"))
    for name, x in zip(INLAYS[:2], ("eye_x", "-eye_x"), strict=True):
        ops.append(
            cmd(
                "solid.cylinder",
                radius="eye_r",
                height="head_r",
                base=[x, 0, "head_z + eye_up"],
                axis=[0, -1, 0],
                body_name=name,
            )
        )
    for name, angle in ((INLAYS[2], "45 deg"), ("Stroke", "-45 deg")):
        ops += [
            cmd(
                "solid.box",
                length="mouth_w",
                width="head_r",
                height="mouth_l",
                center=[0, 0, 0],
                body_name=name,
            ),
            cmd("solid.move", bodies=[name], axis=[0, 1, 0], angle=angle),
            cmd("solid.move", bodies=[name], translate=[0, "-head_r / 2", "head_z - mouth_down"]),
        ]
    ops.append(cmd("solid.combine", target=INLAYS[2], tools=["Stroke"], operation="join"))
    ops += [
        cmd("solid.combine", target=name, tools=["Skin"], operation="intersect", keep_tools=True)
        for name in INLAYS
    ]
    return ops + [
        cmd("solid.remove", bodies=["Skin"]),
        cmd("solid.combine", target="Head", tools=list(INLAYS), operation="cut", keep_tools=True),
    ]


def save(slug):
    return cmd("file.save_as", path=f"models/{slug}/{slug}.sc", format="json", cache=False)


def design(slug):
    ear = slug == EAR
    return SIZES + (EAR_LOOP if ear else BACK_LOOP) + shell() + head(ear) + [save(slug)]


def git_dir(root):
    out = subprocess.run(
        ["git", "rev-parse", "--git-dir"], cwd=root, capture_output=True, text=True
    )
    return (root / out.stdout.strip()).resolve()


def check(root):
    """Each saved design at 74 and 73 mm, a test ball at the ball's place and a rod through the
    loop: print what SolidCraft's interference check finds, and fail on any overlap."""
    rods = {
        EAR: {"base": [0, "loop_y - 15 mm", "loop_z"], "axis": [0, 1, 0]},
        BACK: {"base": ["-15 mm", "loop_y", "loop_z"], "axis": [1, 0, 0]},
    }
    clean = True
    for slug, rod in rods.items():
        for ball in ("74 mm", "73 mm"):
            script = [
                cmd("parameters.change", name="ball_d", expression=ball),
                cmd("solid.sphere", diameter="ball_d", body_name="Test ball"),
                cmd("solid.cylinder", radius="2.5 mm", height="30 mm", body_name="Test rod", **rod),
                cmd("inspect.interference"),
            ]
            with tempfile.TemporaryDirectory() as scratch:
                path, out = Path(scratch) / "check.json", Path(scratch) / "out.json"
                path.write_text(json.dumps({"commands": script}))
                design_path = root / "models" / slug / f"{slug}.sc"
                subprocess.run(
                    [
                        "solidcraft-cli",
                        "run",
                        str(path),
                        "--in",
                        str(design_path),
                        "--results",
                        "--json-out",
                        str(out),
                        "--quiet",
                    ],
                    check=True,
                )
                found = json.loads(out.read_text())[-1]
            found = found.get("result", found)
            print(
                slug,
                ball,
                "bodies",
                found["checked"],
                "overlaps",
                found["interferences"],
                "unchecked",
                found["unchecked"],
            )
            clean = clean and not found["interferences"] and not found["unchecked"]
    return clean


if __name__ == "__main__":
    root = Path(sys.argv[1]).resolve()
    if sys.argv[2:] == ["--check"]:
        sys.exit(0 if check(root) else 1)
    for slug in (EAR, BACK):
        (root / "models" / slug).mkdir(parents=True, exist_ok=True)
        out = git_dir(root) / f"{slug}-script.json"
        cmds = design(slug)
        out.write_text(json.dumps({"commands": cmds}, indent=1) + "\n")
        print(out, len(cmds))
```

- [x] **Step 4: Write each model's `model.yml`.** `models/bunny-ball-holder-ear-loop/model.yml`:

```yaml
title: Bunny ball holder, loop behind the ears
summary: >-
  A round bunny that holds a pickleball in its shell, with a loop behind its ears for a keyring or a carabiner.
status: designed
material: PETG
size: a 74 mm outdoor ball
sizes:
  73 mm: {ball_d: 73 mm}
print:
  Parts: one STL holds the body, the head and the face's three inlays, put together; the notes say how to split it
  Orientation: as saved, split apart, the head on its flat bottom and the body on its rim, its arms' tips on the plate
  Layer height: 0.2 mm
  Walls: 3
  Infill: 15%
  Supports: tree supports, under the head, the ears, the loop and the arms, and inside the shell's dome
  Plate: a brim round the body's rim, and elephant's-foot compensation on, since the rim and the head's socket print as first layers
notes: |
  A round bunny holds a pickleball in its shell, the ball showing through a round window in front.
  Push the ball up into the shell from below: the rim is a closed hoop about 0.7 mm narrower than
  the ball, bevelled so the ball starts in straight, so it snaps past and stays in, with 0.15 mm
  of room inside so it can't rattle. The STL is for a 74 mm outdoor ball; the 73 mm one is for an
  indoor ball. If another ball sits loose or won't go in, change `ball_d` in the `.sc` to the
  ball's own size and export again.

  The head glues onto the peg on the body's neck: the socket is 0.3 mm wider than the peg and half
  a millimetre deeper, for the glue. If the peg won't go in, sand it, or set `peg_play` to 0.25 mm
  and export again. Print in PETG: the rim stretches as the ball goes in, where PLA may crack.

  The eyes and the X mouth are sunk 0.8 mm into the face. For one colour, split the STL to objects,
  delete the three small inlays, and colour the recesses with a black paint pen. For a second
  colour with an AMS, the inlays have to stay in their recesses: import the STL, split it to
  parts (not objects), delete the body part, and give the three inlays the second filament; then
  import the STL again, split it to objects, and keep only the body.

  The loop stands behind the ears, its 6 mm hole running front to back, for a keyring or a small
  carabiner; the holder hangs upright from it, the ball underneath. If the hole prints tight, clear
  it with a 6 mm drill.
```

  `models/bunny-ball-holder-back-loop/model.yml`:

```yaml
title: Bunny ball holder, loop on the back of the head
summary: >-
  A round bunny that holds a pickleball in its shell, with a loop on the back of its head so it hangs upright against a bag.
status: designed
material: PETG
size: a 74 mm outdoor ball
sizes:
  73 mm: {ball_d: 73 mm}
print:
  Parts: one STL holds the body, the head and the face's three inlays, put together; the notes say how to split it
  Orientation: as saved, split apart, the head on its flat bottom and the body on its rim, its arms' tips on the plate
  Layer height: 0.2 mm
  Walls: 3
  Infill: 15%
  Supports: tree supports, under the head, the ears, the loop and the arms, and inside the shell's dome
  Plate: a brim round the body's rim, and elephant's-foot compensation on, since the rim and the head's socket print as first layers
notes: |
  A round bunny holds a pickleball in its shell, the ball showing through a round window in front.
  Push the ball up into the shell from below: the rim is a closed hoop about 0.7 mm narrower than
  the ball, bevelled so the ball starts in straight, so it snaps past and stays in, with 0.15 mm
  of room inside so it can't rattle. The STL is for a 74 mm outdoor ball; the 73 mm one is for an
  indoor ball. If another ball sits loose or won't go in, change `ball_d` in the `.sc` to the
  ball's own size and export again.

  The head glues onto the peg on the body's neck: the socket is 0.3 mm wider than the peg and half
  a millimetre deeper, for the glue. If the peg won't go in, sand it, or set `peg_play` to 0.25 mm
  and export again. Print in PETG: the rim stretches as the ball goes in, where PLA may crack.

  The eyes and the X mouth are sunk 0.8 mm into the face. For one colour, split the STL to objects,
  delete the three small inlays, and colour the recesses with a black paint pen. For a second
  colour with an AMS, the inlays have to stay in their recesses: import the STL, split it to
  parts (not objects), delete the body part, and give the three inlays the second filament; then
  import the STL again, split it to objects, and keep only the body.

  The loop stands off the back of the head, its 6 mm hole running side to side, for a keyring or a
  small carabiner. It sits above the holder's centre of mass, so on a bag the shell rests against
  the bag and the bunny hangs upright, face out. If the hole prints tight, clear it with a 6 mm
  drill.
```

- [x] **Step 5: Build the designs.** `uv run scripts/bunny.py .`, then `solidcraft-cli run
  .git/bunny-ball-holder-ear-loop-script.json` and `solidcraft-cli run
  .git/bunny-ball-holder-back-loop-script.json` (each saves its `.sc`), then `make models`.
  Expected: `2 built`. Then `uv run scripts/bunny.py . --check`. Expected, for each version at 74
  and 73 mm: `bodies 7 overlaps [] unchecked []`.
- [x] **Step 6: Run the checks; they pass.** `make test`, then `make check`.
- [x] **Step 7: Commit.** Write the message to a file:

```text
feat(models): 🤖 the bunny ball holder, a loop behind the ears or on the back of the head

Two models from one generator, scripts/bunny.py, as the gauges' is: a
round bunny that holds a pickleball in its shell, its head glued onto a
peg, its eyes and X mouth sunk 0.8 mm with three inlays for a second
colour; version A's keyring loop stands behind the ears, B's on the
back of the head, each above the holder's centre of mass (Phase 3 Q&A
1 and 7). Each is saved for a 74 mm outdoor ball with a 73 mm size for
an indoor one: the rim a closed hoop about 0.7 mm narrower than the
ball, the ball 0.15 mm clear inside. The tests hold S39 to S42 from
the measurements and the built STLs at both sizes; <the output line
that showed them failing>. `uv run scripts/bunny.py . --check`,
SolidCraft's interference check with a test ball and a 5 mm rod
through each loop, finds no overlap at either size.

Plan: docs/superpowers/plans/2026-11-05-3d-models-phase-3.md Task 1
Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>
```

  `git add scripts/bunny.py tests/test_bunny_ball_holder.py models/bunny-ball-holder-ear-loop
  models/bunny-ball-holder-back-loop`, `git commit -F <file>`, `git log -1 --format='%(trailers)'`.
  Nothing is pushed (*Global Constraints*).
- [x] **Step 8: Review, look forward, close.** Tier 2: Matt's `code-review`, two axes in two
  subagents, from the base; fix Critical and Important; at most one re-review. No later task
  consumes this one's names but the phase end. Docs: S39 to S42 `built` in the spec, the README's
  status names the bunny. The close, from `docs/agents/close-task.txt`:

```text
docs(plan): 🤖 close Task 1: the bunny ball holder, both versions

The bunny ball holder is built in two versions from one generator, each
saved for a 74 mm ball with a 73 mm size; S39 to S42 are built.

Drift: <each departure from this listing, or none>
Rulings: <each, or none>
Phase-end: <each finding deferred, or none>
Forward: none
Tier: 2
Rounds: <the reviews run, by whom, and how many re-reviews>
Findings: <each finding, or none>

Plan: docs/superpowers/plans/2026-11-05-3d-models-phase-3.md Task 1
Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>
```

### Task 2: Phase end

The same nine steps as Phase 2's Task 15, each one box ending in its commit
(`docs(plan): 🤖 phase end step K: <what it did>`, with
`Plan: docs/superpowers/plans/2026-11-05-3d-models-phase-3.md Phase end`), resumed at the first
unticked box. This is the last phase planned: step 5 offers Dan each Later row by *Asking Dan*.

- [x] **1. The final whole-branch review:** Matt's `code-review`, two axes in two subagents, from
  `101b87f` (the merge base with `main`): 2 important and 15 minor findings. One fix pass, each fix
  its own commit: an angle parameter shown in degrees on the model pages (`3713483`, escaped from
  Phase 1's gallery); `make bunny-check` with uv's `--frozen`, which broke the target
  (`28481f8`) until it ran the script through the project's frozen Python (`155ed1c`); the docs
  the review found untrue, and the bunny on the overview diagram (`ce9427e`). No re-review: no
  fix changed behaviour beyond its finding, and the broken target was caught by running it.

  **Ruling:** `AGENTS.md`'s command list now names `make bunny-check`: a fact added to the rules
  file, no rule changed. If wrong: Dan reverts one sentence.

  **Ruling:** Q&A 4's "one fresh review of the whole branch at the end" is executing-plans'
  default; `AGENTS.md`'s *Each task's loop*, which outranks it (*Overrides*), adds Task 1's own
  review, so the branch had two. If wrong: one round of review spent.
- [x] **2. The rest of the ledger copied into the plan:** its one line, `Task 1: complete (commits
  0a70660..5240621, 5 parked)`, which Task 1's close carries; then its git-ignored folder removed
- [x] **3. The phase-end council** (`…-phase-3-end-council.md`, with its Design-page line): no
  critical findings, 3 important (the notes' fix for a tight rim; the generator's inline block and
  a shared helper for the next generator), 22 minor
- [x] **4. The phase-end list worked through:** five rows fixed in `1eebe3f`, two moved to Later
  (S44); the end council's findings fixed in `1eebe3f`, `b5ef976` and `c55ab15`, or moved to
  Later (S44, S45), as its decisions table records
- [x] **5. The forward look, and the Later rows offered to Dan:** no later phase is planned, so
  nothing to rewrite; Phase 3's three Later rows, S43 to S45, all stay optional (Q&A 9 to 11)
- [x] **6. The retro** (`…-phase-3-retro.md`, with its Design-page line): next phase, Tier 2 with
  one reviewer under both headings
- [x] **7. The changelog and status**
- [x] **8. The PR:** `chore(repo): 🤖 merge Phase 3: the bunny ball holder (#N)`; it adds the
  two models' STL and PNG files, which no scan can read, so the push waits for Dan's look at each
  by name
- [x] **9. After the merge:** both pages are live, their viewers load, and the live site loads
  nothing from another host: checked 2026-12-14 in the app's browser (Claude in Chrome wasn't
  connected), the two pages, their ten files and the Models page, every request to
  `chendaniely.github.io`, no console errors

***

## Phase-end list

| Source | Severity | File | Item | Status |
|---|---|---|---|---|
| Phase start, reliability 9 | Minor | `scripts/gauges.py` | It writes its scripts to `<root>/.git/`, which is a file in a git worktree; `scripts/bunny.py` asks `git rev-parse --git-dir` | Later, S44 |
| Task 1, Standards 3 | Minor | `scripts/bunny.py` | `check()` and the `__main__` block have no tests: `conftest.fake_cli` can't answer `--results` | Later, S44 |
| Task 1, Standards 5 and 6 | Minor | `scripts/bunny.py` | The version is chosen by comparing the slug in three places (`design()`, `head()`, `check()`'s rods); `loop()`'s `translate` never varies; one table of the two versions would do | fixed, `1eebe3f` |
| Task 1, Standards 7 and 9 | Minor | `scripts/bunny.py` | `neck_top` is worked out twice in Python, and nine constants are assigned by position in one tuple | fixed, `1eebe3f` |
| Task 1, Standards 8 | Minor | `scripts/bunny.py` | `SIZES` holds every parameter, its name clashing with `model.yml`'s `sizes:` and the test's `SIZES` | fixed, `1eebe3f` |
| Task 1, Standards 10 and 11 | Minor | `tests/test_bunny_ball_holder.py` | `vertices()` repeats `conftest.stl_extents`'s parsing, and `INLAYS` copies `bunny.INLAYS` | fixed, `1eebe3f` |
| Phase end, final review, standards 8 | Minor | `scripts/bunny.py`, `tests/test_bunny_ball_holder.py`, the Makefile's help | The indoor size, 73 mm, is written in five places; `check()` doesn't read `model.yml`'s sizes, since the script runs without the project's YAML reader | fixed, `1eebe3f`: `check()` reads `model.yml`'s sizes |
