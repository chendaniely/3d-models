"""The bunny ball holder's designs: writes <git dir>/<slug>-script.json for the repo given as
argv[1], one per version, the keyring loop behind the ears or on the back of the head; each, run
by solidcraft-cli, saves models/<slug>/<slug>.sc. Then `make models` builds them.

    uv run --frozen scripts/bunny.py .   then, for each:  solidcraft-cli run <the script>
    make bunny-check                     each saved design as saved and at each size its model.yml
                                         lists, with a test ball and a 5 mm rod through its loop:
                                         SolidCraft's interference check must find no overlap
                                         (needs SolidCraft; it runs this script with `. --check`)

SOLIDCRAFT_CLI names the CLI to run (default: solidcraft-cli), as for scripts/models.py.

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

import models

EAR, BACK = "bunny-ball-holder-ear-loop", "bunny-ball-holder-back-loop"
INLAYS = ("Eye R inlay", "Eye L inlay", "Mouth inlay")

# The sizes the chamfers' edge picks are worked out from; each pick then follows its edge.
BALL_D = 74
BALL_GAP = 0.15
WALL = 2.4
GRIP = 6.5
NECK_H = 4
PEG_R = 4
PEG_L = 6.5
PEG_PLAY = 0.15
CHAMFER = 0.5
R_IN = BALL_D / 2 + BALL_GAP
NECK_TOP = R_IN + WALL + NECK_H


def P(name, expr, comment, unit=None):
    p = {"name": name, "expression": expr, "comment": comment}
    if unit is not None:
        p["unit"] = unit
    return {"command": "parameters.add", "params": p}


def cmd(command, **params):
    return {"command": command, "params": params}


PARAMS = [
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
    P("window_z", "15 mm", "the window's centre: its bottom stays 3.5 mm above the rim"),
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

VERSIONS = {  # each version's loop: its parameters, its hole's direction, the check's test rod
    EAR: {
        "params": EAR_LOOP,
        "hole": "Y",
        "rod": {"base": [0, "loop_y - 15 mm", "loop_z"], "axis": [0, 1, 0]},
    },
    BACK: {
        "params": BACK_LOOP,
        "hole": "X",
        "rod": {"base": ["-15 mm", "loop_y", "loop_z"], "axis": [1, 0, 0]},
    },
}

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


def loop(hole):
    """The keyring loop: a ring turned so its hole runs along `hole`, moved to its place, fused to
    the head."""
    turn = [1, 0, 0] if hole == "Y" else [0, 1, 0]  # the ring's hole starts along Z
    return [
        cmd("solid.torus", major="loop_R", minor="loop_r", body_name="Loop"),
        cmd("solid.move", bodies=["Loop"], axis=turn, angle="90 deg"),
        cmd("solid.move", bodies=["Loop"], translate=[0, "loop_y", "loop_z"]),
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
        chamfer("Body", math.sqrt(R_IN**2 - GRIP**2), -GRIP),  # the rim's inner edge: a lead-in
        chamfer("Body", PEG_R, NECK_TOP + PEG_L),  # the peg's tip
    ]


def head(hole):
    """The head: a squashed sphere with two leaning ears and the loop (its hole along `hole`), its
    bottom cut flat round a socket for the peg; then the face sunk into it."""
    ops = ellipsoid("Head")
    for side, name, tilt in (("", "Ear R", "ear_tilt"), ("-", "Ear L", "-ear_tilt")):
        ops += [
            cmd("solid.sphere", radius="ear_r", body_name=name),
            cmd("solid.scale", bodies=[name], factors=["ear_sx", "ear_sy", "ear_sz"]),
            cmd("solid.move", bodies=[name], axis=[0, 1, 0], angle=tilt),
            cmd("solid.move", bodies=[name], translate=[f"{side}ear_x", 0, "head_z + ear_lift"]),
            cmd("solid.combine", target="Head", tools=[name], operation="join"),
        ]
    ops += loop(hole)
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
        chamfer("Head", PEG_R + PEG_PLAY, NECK_TOP),  # the socket's mouth, a first layer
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
    version = VERSIONS[slug]
    return PARAMS + version["params"] + shell() + head(version["hole"]) + [save(slug)]


def git_dir(root):
    """The repo's git directory, a worktree's too; fails outside a repo."""
    out = subprocess.run(
        ["git", "rev-parse", "--git-dir"], cwd=root, capture_output=True, text=True, check=True
    )
    return (root / out.stdout.strip()).resolve()


def check(root):
    """Each saved design, as saved and at each size its model.yml lists, with a test ball at the
    ball's place and a rod through the loop: print what SolidCraft's interference check finds,
    and fail on any overlap."""
    clean = True
    for slug, version in VERSIONS.items():
        model = models.Model(root / "models" / slug)
        for size, changes in {"as saved": {}, **models.sizes(model)}.items():
            script = [
                *(
                    cmd("parameters.change", name=name, expression=value)
                    for name, value in changes.items()
                ),
                cmd("solid.sphere", diameter="ball_d", body_name="Test ball"),
                cmd(
                    "solid.cylinder",
                    radius="2.5 mm",
                    height="30 mm",
                    body_name="Test rod",
                    **version["rod"],
                ),
                cmd("inspect.interference"),
            ]
            with tempfile.TemporaryDirectory() as scratch:
                path, out = Path(scratch) / "check.json", Path(scratch) / "out.json"
                path.write_text(json.dumps({"commands": script}))
                subprocess.run(
                    [
                        models.cli(),
                        "run",
                        str(path),
                        "--in",
                        str(model.design),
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
                size,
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
    for slug in VERSIONS:
        (root / "models" / slug).mkdir(parents=True, exist_ok=True)
        out = git_dir(root) / f"{slug}-script.json"
        cmds = design(slug)
        out.write_text(json.dumps({"commands": cmds}, indent=1) + "\n")
        print(out, len(cmds))
