# 3d-models Phase 3: the bunny ball holder, implementation plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development
> (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use
> checkbox (`- [ ]`) syntax for tracking. The project's `AGENTS.md` holds every rule for running
> it and outranks this header where they differ. **Moved in from a scratch folder** (2026-12-13):
> Dan's request, a short design and a four-task plan were worked out outside the repo, then moved
> here at his word (Phase 3 Q&A 5). Their four tasks (the body, the head, the loops, the exports)
> are one task here, since one generator writes every part of both versions and `make models`
> already exports them. Every listing below was run in the `phase-3` working tree before it went
> in. Dan chose to run it inline (Q&A 4).

**Goal:** a round bunny that holds a pickleball in its shell, the ball showing through a window in
front, its head glued onto a peg, its eyes and X mouth sunk for a paint pen or a second colour; in
two versions, a keyring loop behind the ears (A) and one on the back (B) (Q&A 1), each with STLs
for a 74 mm outdoor ball and a 73 mm indoor one, on the gallery.

**Architecture:** one generator, `scripts/bunny.py`, writes each version's SolidCraft command
script to `.git/`, as `scripts/gauges.py` does the gauges'; `solidcraft-cli run` saves each design
as `models/<slug>/<slug>.sc`, every size a parameter, and Phase 1's `make models` builds its STLs,
picture and measurements. A test holds the fit, the joint, the loops and the face to the spec from
the measurements; SolidCraft's interference check, run once, proves nothing touches the ball.

**Tech Stack:** Phase 1's pipeline (Python 3.12 under uv, solidcraft-cli 0.30.1, Quarto 1.11.6);
PETG; a 74 mm outdoor pickleball, or a 73 mm indoor one.

**Spec:** `docs/superpowers/specs/2026-11-05-3d-models-design.md`

**Now:** Task 1: the bunny ball holder, both versions, open.

***

## Global Constraints

- Every Phase 1 and Phase 2 constraint that applies holds (their plans' *Global Constraints*):
  designs are plain-text JSON `.sc` files, `make models` builds them, `make check` passes.
- Each version is saved for a 74 mm outdoor ball and lists `73 mm: {ball_d: 73 mm}` as a size
  (decided without Dan 1).
- The shell's inside is `clearance` 0.5 mm clear of the ball; its wall is 2.4 mm; its rim reaches
  `grip` 8 mm below the ball's equator, so the opening is 0.4 to 1.2 mm narrower than the ball.
- The peg on the body's neck is 4.0 mm in radius and 6.5 mm long; the head's socket is 0.15 mm
  wider in radius (`peg_play`) and 7 mm deep.
- The eyes and the X mouth are sunk 0.8 mm (`recess`); three inlay bodies fill them exactly.
- Each loop is a ring with a 6 mm hole (`loop_R` 5, `loop_r` 2), sunk at least 2 mm into its part:
  A's behind the ears, its hole front to back; B's on the back of the shell, its hole side to side.
- Millimetres, Z up, the ball's centre at the origin, the face towards -Y.
- Nothing in the repo names the character the bunny resembles, and the photo Dan shared stays out:
  the print in it isn't his.
- Phase 3's STLs and pictures go out only after Dan's look at each by name and his call on the
  bunny's likeness (the spec's *Open items*); until then nothing is pushed.

## Review Focus

1. **An indoor ball (73 mm):** it must still snap in and not rattle; the test holds the rim's
   narrowing at 73 mm too, and the interference check runs at both sizes.
2. **A peg too tight on a real printer:** 0.15 mm a side may bind on a printer that prints wide;
   the notes say to sand it, or to set `peg_play` to 0.25 mm and export the head again.
3. **Overhangs:** the head's underside, the ears, the arms and the inside of the shell's dome need
   tree supports; the print settings say so. Not testable here.
4. **A loop pulling out of its part:** each loop must be one body with its part and sunk at least
   2 mm; the test holds both.
5. **Paint-pen recesses too shallow to see:** the inlays' volumes prove the recesses are 0.8 mm
   deep over the eyes' and the mouth's areas; the notes give the depth.

***

### Task 1: The bunny ball holder, both versions

**Tier:** 2 · **Scenarios:** S39, S40, S41, S42

**Files:**
- Create: `scripts/bunny.py`, `tests/test_bunny_ball_holder.py`
- Create: `models/bunny-ball-holder-ear-loop/` and `models/bunny-ball-holder-back-loop/`, each
  holding `model.yml`, the design `<slug>.sc` and what `make models` builds from it
- Modify: the spec (S39 to S42 built), `README.md` (its status), the plan (the close)

**Interfaces:**
- Consumes: `scripts/models.py`'s `Model` and `sizes()`; `tests/conftest.py`'s `body()` and
  `params()`; `make models`.
- Produces: two models whose bodies are `Body`, `Head`, `Eye R inlay`, `Eye L inlay` and
  `Mouth inlay`, with the parameters `scripts/bunny.py` names (`ball_d`, `clearance`, `r_in`,
  `peg_play`, `recess`, `loop_R`, and the rest).

- [ ] **Step 0: Record the base:** `git rev-parse HEAD > "$(git rev-parse --git-dir)/TASK_BASE"`.
- [ ] **Step 1: Write the failing test,** `tests/test_bunny_ball_holder.py`:

```python
"""The bunny ball holder (S39 to S42): a pickleball snaps up into a round shell, a bunny's head
glues onto the shell's neck, a keyring goes through a loop behind the ears or on the back, and the
eyes and X mouth are sunk into the face for a paint pen or a second colour."""

from __future__ import annotations

import math
from pathlib import Path

import pytest

import models
from conftest import body, params

MODELS = Path(__file__).resolve().parent.parent / "models"
EAR = models.Model(MODELS / "bunny-ball-holder-ear-loop")
BACK = models.Model(MODELS / "bunny-ball-holder-back-loop")
BOTH = pytest.mark.parametrize("model", [EAR, BACK], ids=["ear-loop", "back-loop"])
INDOOR_MM = 73.0  # an indoor ball, the size each model.yml lists
ROD_R = 2.5  # half a 5 mm keyring's wire, or a small carabiner's
INLAYS = ("Eye R inlay", "Eye L inlay", "Mouth inlay")


def rim(p: dict, ball_d: float) -> float:
    """The shell's opening, across its rim at z = -grip, for a ball of this size."""
    r_in = ball_d / 2 + p["clearance"]
    return 2 * math.sqrt(r_in**2 - p["grip"] ** 2)


@BOTH
def test_the_head_the_body_and_each_inlay_are_closed_bodies(model: models.Model) -> None:
    for name in ("Head", "Body", *INLAYS):
        b = body(model, name)
        assert b["closed"] and b["volume_mm3"] > 0
    assert body(model, "Head")["kernel"]["shells"] == 1  # the ears and any loop fused on
    assert body(model, "Body")["kernel"]["shells"] == 1  # the arms, neck, peg and any loop


@BOTH
def test_it_is_saved_for_an_outdoor_ball_and_comes_in_an_indoor_size(model: models.Model) -> None:
    assert params(model)["ball_d"] == pytest.approx(74.0)
    assert models.sizes(model) == {"73 mm": {"ball_d": "73 mm"}}


@BOTH
@pytest.mark.parametrize("ball_d", [74.0, INDOOR_MM])
def test_the_ball_snaps_past_the_rim_and_sits_loose_inside(
    model: models.Model, ball_d: float
) -> None:
    p = params(model)
    assert p["r_in"] == pytest.approx(p["ball_d"] / 2 + p["clearance"])
    assert p["r_out"] == pytest.approx(p["r_in"] + p["wall"])
    assert 0.3 <= p["clearance"] <= 0.8
    assert 0.4 <= ball_d - rim(p, ball_d) <= 1.2


@BOTH
def test_the_shell_ends_grip_below_the_equator_with_nothing_lower(model: models.Model) -> None:
    p, b = params(model), body(model, "Body")["bbox"]
    assert b["min"][2] == pytest.approx(-p["grip"], abs=0.01)
    assert 100 <= b["max"][0] - b["min"][0] <= 110  # the arms' tips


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
    p, h = params(model), body(model, "Head")["bbox"]
    assert h["min"][2] == pytest.approx(p["neck_top"], abs=0.01)
    assert 70 <= h["max"][2] - h["min"][2] <= 80  # to the ears' tips
    assert 57 <= h["max"][0] - h["min"][0] <= 62
    lift = p["head_lift"] / (p["head_r"] * p["head_sz"])
    flat_r = p["head_r"] * p["head_sy"] * math.sqrt(1 - lift**2)  # the flat's narrow way
    assert flat_r > p["neck_r"]


@BOTH
def test_the_inlays_fill_two_eyes_and_an_x_mouth_sunk_into_the_face(model: models.Model) -> None:
    p, inlays = params(model), [body(model, name) for name in INLAYS]
    eye = math.pi * p["eye_r"] ** 2
    mouth = 2 * p["mouth_w"] * p["mouth_l"] - p["mouth_w"] ** 2  # two strokes, crossed once
    for inlay, area in zip(inlays, (eye, eye, mouth), strict=True):
        assert inlay["volume_mm3"] == pytest.approx(area * p["recess"], rel=0.15)
        assert inlay["bbox"]["max"][1] < 0  # on the face, towards -Y
    assert 0.6 <= p["recess"] <= 1.2


def test_the_ear_loop_takes_a_keyring_behind_the_ears() -> None:
    p = params(EAR)
    assert p["loop_R"] - p["loop_r"] >= ROD_R + 0.25
    head_top = p["head_z"] + p["head_r"] * p["head_sz"]
    assert p["loop_z"] - ROD_R > head_top  # a rod through it, front to back, clears the head
    assert p["loop_y"] - p["loop_r"] > p["ear_r"] * p["ear_sy"]  # behind the ears
    across = p["loop_y"] / (p["head_r"] * p["head_sy"])
    surface = p["head_z"] + p["head_r"] * p["head_sz"] * math.sqrt(1 - across**2)
    assert surface - (p["loop_z"] - p["loop_R"] - p["loop_r"]) >= 2  # sunk into the head
    assert body(EAR, "Head")["volume_mm3"] > body(BACK, "Head")["volume_mm3"] + 100


def test_the_back_loop_takes_a_keyring_off_the_shell() -> None:
    p = params(BACK)
    assert p["loop_R"] - p["loop_r"] >= ROD_R + 0.25
    widest = math.sqrt(p["r_out"] ** 2 - (p["back_z"] - ROD_R) ** 2)  # the shell under the rod
    assert p["back_y"] - ROD_R > widest  # a rod through it, side to side, clears the shell
    surface = math.sqrt(p["r_out"] ** 2 - p["back_z"] ** 2)
    assert surface - (p["back_y"] - p["loop_R"] - p["loop_r"]) >= 2  # sunk into the shell
    back = body(BACK, "Body")["bbox"]["max"][1]
    assert back == pytest.approx(p["back_y"] + p["loop_R"] + p["loop_r"], abs=0.01)
    assert body(BACK, "Body")["volume_mm3"] > body(EAR, "Body")["volume_mm3"] + 100
```

- [ ] **Step 2: Run it; watch it fail.** `make test`. Expected: the 18 new tests fail with
  `FileNotFoundError: … bunny-ball-holder-back-loop.eval.json` (no model yet); the rest pass.
- [ ] **Step 3: Write the generator,** `scripts/bunny.py`:

```python
# /// script
# requires-python = ">=3.12"
# ///
"""The bunny ball holder's design scripts: writes .git/<slug>-script.json in the repo root given as
argv[1], one per version, the keyring loop behind the ears or on the back of the shell; each, run
by solidcraft-cli, saves models/<slug>/<slug>.sc. Then `make models` builds them.
Usage: uv run scripts/bunny.py .   then, for each:   solidcraft-cli run .git/<slug>-script.json

Millimetres, Z up, the ball's centre at the origin, the face towards -Y. Five bodies: Body (the
shell that holds the ball, its arms, its neck and the peg), Head (glued onto the peg) and the
three inlays (the eyes and the X mouth, in a second colour). Every size is a parameter of the
saved design: changing ball_d (73 mm for an indoor ball) rebuilds the whole holder."""

import json
import sys
from pathlib import Path

EAR, BACK = "bunny-ball-holder-ear-loop", "bunny-ball-holder-back-loop"


def P(name, expr, comment, unit=None):
    p = {"name": name, "expression": expr, "comment": comment}
    if unit is not None:
        p["unit"] = unit
    return {"command": "parameters.add", "params": p}


def cmd(command, **params):
    return {"command": command, "params": params}


SIZES = [
    P("ball_d", "74 mm", "the ball: 74 mm for an outdoor ball, about 73 for an indoor one"),
    P("clearance", "0.5 mm", "room round the ball inside the shell"),
    P("wall", "2.4 mm", "the shell's thickness"),
    P("grip", "8 mm", "how far below the ball's equator the shell reaches: the ball snaps past it"),
    P("r_in", "ball_d / 2 + clearance", "the shell's inside"),
    P("r_out", "r_in + wall", "the shell's outside"),
    P("window_r", "24 mm", "the round window in front, where the ball shows"),
    P("window_z", "-6 mm", "the window's centre, below the ball's"),
    P("arm_r", "4.5 mm", "the stubby arms"),
    P("neck_r", "12 mm", "the neck on top of the shell"),
    P("neck_h", "4 mm", "the neck's height above the shell"),
    P("neck_top", "r_out + neck_h", "where the head sits"),
    P("peg_r", "4 mm", "the peg on the neck that the head glues onto"),
    P("peg_l", "6.5 mm", "the peg's length"),
    P("peg_play", "0.15 mm", "room on each side of the peg in the head's socket"),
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
    P("recess", "0.8 mm", "how deep the eyes and the mouth are sunk, for a paint pen or the inlay"),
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
    P("back_z", "10 mm", "the loop's centre height, on the back of the shell"),
    P(
        "back_y",
        "sqrt(pow(r_out / 1 mm, 2) - pow(back_z / 1 mm, 2)) * 1 mm + loop_R - loop_r + 1.5 mm",
        "the loop's centre behind the ball's: its hole stands 1.5 mm off the shell",
    ),
]


def ellipsoid(name, radius):
    """The head's shape, or one `radius` inside it: a sphere stretched by head_sy and head_sz."""
    if radius == "head_r":
        factors = [1, "head_sy", "head_sz"]
    else:  # each half-axis `recess` shorter, so the shell between them is recess thick
        factors = [
            1,
            f"(head_r * head_sy - recess) / ({radius})",
            f"(head_r * head_sz - recess) / ({radius})",
        ]
    return [  # scaled at the origin, then moved: solid.scale's origin takes numbers only
        cmd("solid.sphere", radius=radius, body_name=name),
        cmd("solid.scale", bodies=[name], factors=factors),
        cmd("solid.move", bodies=[name], translate=[0, 0, "head_z"]),
    ]


def loop(axis, translate, onto):
    """The keyring loop: a ring turned so its hole runs along `axis`, moved, fused to `onto`."""
    turn = [1, 0, 0] if axis == "Y" else [0, 1, 0]  # the ring's hole starts along Z
    return [
        cmd("solid.torus", major="loop_R", minor="loop_r", body_name="Loop"),
        cmd("solid.move", bodies=["Loop"], axis=turn, angle="90 deg"),
        cmd("solid.move", bodies=["Loop"], translate=translate),
        cmd("solid.combine", target=onto, tools=["Loop"], operation="join"),
    ]


def shell(back_loop):
    """The shell round the ball, with its arms, neck, peg and (version B) the back loop. The
    inside is cut last, so nothing joined to it reaches in towards the ball."""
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
    for side in ("", "-"):  # each arm leans forward and down, its tip rounded
        ops += [
            cmd(
                "solid.cylinder",
                radius="arm_r",
                height="13.68 mm",
                base=[f"{side}(r_out - 1.4 mm)", "-6 mm", "6 mm"],
                axis=[9.5 if side == "" else -9.5, -4, -9],
                operation="join",
                targets=["Body"],
            ),
            cmd(
                "solid.sphere",
                radius="arm_r",
                center=[f"{side}(r_out + 8.1 mm)", "-10 mm", "-3 mm"],
                operation="join",
                targets=["Body"],
            ),
        ]
    if back_loop:
        ops += loop("X", [0, "back_y", "back_z"], "Body")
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
    ]


def head(ear_loop):
    """The head: a squashed sphere with two leaning ears, its bottom cut flat round a socket for
    the peg, (version A) the loop behind the ears; then the face sunk into it."""
    ops = ellipsoid("Head", "head_r")
    for side, name, tilt in (("", "EarR", "ear_tilt"), ("-", "EarL", "-ear_tilt")):
        ops += [
            cmd("solid.sphere", radius="ear_r", body_name=name),
            cmd("solid.scale", bodies=[name], factors=["ear_sx", "ear_sy", "ear_sz"]),
            cmd("solid.move", bodies=[name], axis=[0, 1, 0], angle=tilt),
            cmd("solid.move", bodies=[name], translate=[f"{side}ear_x", 0, "head_z + ear_lift"]),
            cmd("solid.combine", target="Head", tools=[name], operation="join"),
        ]
    if ear_loop:
        ops += loop("Y", [0, "loop_y", "loop_z"], "Head")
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
    ]
    return ops + face()


INLAYS = ("Eye R inlay", "Eye L inlay", "Mouth inlay")


def skin(name):
    """The head's outer `recess` of skin, as a body called `name`."""
    core = f"{name} core"
    return (
        ellipsoid(name, "head_r")
        + ellipsoid(core, "head_r - recess")
        + [cmd("solid.combine", target=name, tools=[core], operation="cut")]
    )


def face():
    """The eyes and the X mouth: shapes run out through the face, each kept only where it crosses
    the head's skin. Those are the three inlays (an intersect splits apart pieces that don't
    touch, so each is its own body), and they are cut from the head, kept."""
    ops = []
    for (name, x), inlay in zip((("Eye R", "eye_x"), ("Eye L", "-eye_x")), INLAYS[:2], strict=True):
        ops += skin(inlay) + [
            cmd(
                "solid.cylinder",
                radius="eye_r",
                height="head_r",
                base=[x, 0, "head_z + eye_up"],
                axis=[0, -1, 0],
                body_name=name,
            ),
            cmd("solid.combine", target=inlay, tools=[name], operation="intersect"),
        ]
    for name, angle in (("Stroke A", "45 deg"), ("Stroke B", "-45 deg")):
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
    return ops + [
        cmd("solid.combine", target="Stroke A", tools=["Stroke B"], operation="join"),
        *skin(INLAYS[2]),
        cmd("solid.combine", target=INLAYS[2], tools=["Stroke A"], operation="intersect"),
        cmd("solid.combine", target="Head", tools=list(INLAYS), operation="cut", keep_tools=True),
    ]


def save(slug):
    return cmd("file.save_as", path=f"models/{slug}/{slug}.sc", format="json", cache=False)


def design(slug):
    ear = slug == EAR
    loop_params = EAR_LOOP if ear else BACK_LOOP
    return SIZES + loop_params + shell(not ear) + head(ear) + [save(slug)]


if __name__ == "__main__":
    root = Path(sys.argv[1])
    for slug in (EAR, BACK):
        (root / "models" / slug).mkdir(parents=True, exist_ok=True)
        out = root / ".git" / f"{slug}-script.json"
        cmds = design(slug)
        out.write_text(json.dumps({"commands": cmds}, indent=1) + "\n")
        print(out, len(cmds))
```

- [ ] **Step 4: Write each model's `model.yml`.** `models/bunny-ball-holder-ear-loop/model.yml`:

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
  Parts: split the STL to objects in the slicer; it holds the body, the head and the face's three inlays, put together
  Orientation: as saved; split, each part drops to the plate the way up it prints, the head on its flat bottom and the body on its open rim
  Layer height: 0.2 mm
  Walls: 3
  Infill: 15%
  Supports: tree supports, under the head and the ears, under the arms and inside the shell's dome
notes: |
  A round bunny holds a pickleball in its shell, the ball showing through a window in front.
  Push the ball up into the shell from below: the rim is about 0.7 mm narrower than the ball, so
  it snaps past and stays in, with 0.5 mm of room inside. The STL is for a 74 mm outdoor ball;
  the 73 mm one is for an indoor ball. If another ball sits loose or won't go in, change
  `ball_d` in the `.sc` to the ball's own size and export again.

  The head glues onto the peg on the body's neck: the socket is 0.3 mm wider than the peg and
  half a millimetre deeper, for the glue. If the peg won't go in, sand it, or set `peg_play` to
  0.25 mm and export the head again. Print in PETG: its rim flexes as the ball goes in, where
  PLA may crack.

  The eyes and the X mouth are sunk 0.8 mm into the face. Colour them with a black paint pen, or
  print the three inlays in a second colour with an AMS: load the head and its inlays as one
  object of several parts and give the inlays the second filament.

  The loop stands behind the ears, its 6 mm hole running front to back, for a keyring or a small
  carabiner; the holder hangs from it upright, the ball underneath.
```

  `models/bunny-ball-holder-back-loop/model.yml`:

```yaml
title: Bunny ball holder, loop on the back
summary: >-
  A round bunny that holds a pickleball in its shell, with a loop on its back so it hangs flat against a bag.
status: designed
material: PETG
size: a 74 mm outdoor ball
sizes:
  73 mm: {ball_d: 73 mm}
print:
  Parts: split the STL to objects in the slicer; it holds the body, the head and the face's three inlays, put together
  Orientation: as saved; split, each part drops to the plate the way up it prints, the head on its flat bottom and the body on its open rim
  Layer height: 0.2 mm
  Walls: 3
  Infill: 15%
  Supports: tree supports, under the head and the ears, under the arms and inside the shell's dome
notes: |
  A round bunny holds a pickleball in its shell, the ball showing through a window in front.
  Push the ball up into the shell from below: the rim is about 0.7 mm narrower than the ball, so
  it snaps past and stays in, with 0.5 mm of room inside. The STL is for a 74 mm outdoor ball;
  the 73 mm one is for an indoor ball. If another ball sits loose or won't go in, change
  `ball_d` in the `.sc` to the ball's own size and export again.

  The head glues onto the peg on the body's neck: the socket is 0.3 mm wider than the peg and
  half a millimetre deeper, for the glue. If the peg won't go in, sand it, or set `peg_play` to
  0.25 mm and export the head again. Print in PETG: its rim flexes as the ball goes in, where
  PLA may crack.

  The eyes and the X mouth are sunk 0.8 mm into the face. Colour them with a black paint pen, or
  print the three inlays in a second colour with an AMS: load the head and its inlays as one
  object of several parts and give the inlays the second filament.

  The loop sits on the back of the shell, its 6 mm hole running side to side, for a keyring or a
  small carabiner; the holder hangs flat against a bag, its face out.
```

- [ ] **Step 5: Build the designs.** `uv run scripts/bunny.py .`, then
  `solidcraft-cli run .git/bunny-ball-holder-ear-loop-script.json` and
  `solidcraft-cli run .git/bunny-ball-holder-back-loop-script.json` (each saves its `.sc`), then
  `make models`. Expected: `2 built`. Then the interference check, run once, from a scratch file
  outside the repo:

```python
"""Run once: both bunny designs, at 74 and 73 mm, with a test ball and a 5 mm rod through each
loop; SolidCraft's interference check must find no overlap. Usage: python3 -I interference.py ."""
import json, subprocess, sys, tempfile
from pathlib import Path

root = Path(sys.argv[1])
ROD = {"ear": {"base": [0, -7, "loop_z"], "axis": [0, 1, 0]},
       "back": {"base": [-15, "back_y", "back_z"], "axis": [1, 0, 0]}}
for v, rod in ROD.items():
    for ball in ("74 mm", "73 mm"):
        script = root / ".git" / f"bunny-ball-holder-{v}-loop-script.json"
        cmds = json.loads(script.read_text())["commands"][:-1]  # all but the save
        for c in cmds:
            if c["command"] == "parameters.add" and c["params"]["name"] == "ball_d":
                c["params"]["expression"] = ball
        cmds += [
            {"command": "solid.sphere", "params": {"diameter": "ball_d", "body_name": "TestBall"}},
            {"command": "solid.cylinder",
             "params": {"radius": 2.5, "height": 30, "body_name": "Rod", **rod}},
            {"command": "inspect.interference", "params": {}},
        ]
        with tempfile.TemporaryDirectory() as tmp:
            path, out = Path(tmp) / "check.json", Path(tmp) / "out.json"
            path.write_text(json.dumps({"commands": cmds}))
            subprocess.run(["solidcraft-cli", "run", str(path), "--results", "--json-out", str(out)],
                           check=True, capture_output=True)
            last = json.loads(out.read_text())[-1]
        found = last.get("result", last)
        print(v, ball, "checked", found["checked"], "overlaps", found["interferences"],
              "unchecked", found["unchecked"])
```

  Expected, for each version at 74 and 73 mm: `checked 7 overlaps [] unchecked []`.
- [ ] **Step 6: Run the checks; they pass.** `make test`, then `make check`.
- [ ] **Step 7: Commit.** Write the message to a file:

```text
feat(models): 🤖 the bunny ball holder, a loop behind the ears or on the back

Two models from one generator, scripts/bunny.py, as the gauges' is: a
round bunny that holds a pickleball in its shell, its head glued onto a
peg, its eyes and X mouth sunk 0.8 mm with three inlays for a second
colour; version A's keyring loop stands behind the ears, B's on the
back (Phase 3 Q&A 1). Each is saved for a 74 mm outdoor ball with a
73 mm size for an indoor one. The tests hold S39 to S42 from the
measurements; they failed first with "18 failed", each a
FileNotFoundError for a model's eval.json. SolidCraft's interference
check, run once on both at 74 and 73 mm with a test ball and a 5 mm rod
through each loop, found no overlap.

Plan: docs/superpowers/plans/2026-11-05-3d-models-phase-3.md Task 1
Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>
```

  `git add scripts/bunny.py tests/test_bunny_ball_holder.py models/bunny-ball-holder-ear-loop
  models/bunny-ball-holder-back-loop`, `git commit -F <file>`, `git log -1 --format='%(trailers)'`.
- [ ] **Step 8: Review, look forward, close.** Tier 2: Matt's `code-review`, two axes in two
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

- [ ] **1. The final whole-branch review**
- [ ] **2. The rest of the ledger copied into the plan**
- [ ] **3. The phase-end council** (`…-phase-3-end-council.md`, with its Design-page line)
- [ ] **4. The phase-end list worked through**
- [ ] **5. The forward look, and the Later rows offered to Dan**
- [ ] **6. The retro** (`…-phase-3-retro.md`, with its Design-page line)
- [ ] **7. The changelog and status**
- [ ] **8. The PR:** `chore(repo): 🤖 merge Phase 3: the bunny ball holder (#N)`; it adds the
  two models' STL and PNG files, which no scan can read, so the push waits for Dan's look at each
  by name and his call on the likeness (the spec's *Open items*)
- [ ] **9. After the merge:** both pages are live, their viewers load, and the live site loads
  nothing from another host

***

## Phase-end list

| Source | Severity | File | Item | Status |
|---|---|---|---|---|
