{
  "format": "solidcraft/90",
  "name": "bunny-ball-holder-ear-loop",
  "units": "mm",
  "params": [
    {
      "name": "ball_d",
      "expr": "74 mm",
      "unit": "mm",
      "comment": "the ball: 74 mm for an outdoor ball, about 73 for an indoor one",
      "model": false
    },
    {
      "name": "ball_gap",
      "expr": "0.15 mm",
      "unit": "mm",
      "comment": "room round the ball inside the shell: small, so it can't rattle",
      "model": false
    },
    {
      "name": "wall",
      "expr": "2.4 mm",
      "unit": "mm",
      "comment": "the shell's thickness",
      "model": false
    },
    {
      "name": "grip",
      "expr": "6.5 mm",
      "unit": "mm",
      "comment": "how far below the ball's equator the shell reaches: the ball snaps past",
      "model": false
    },
    {
      "name": "chamfer",
      "expr": "0.5 mm",
      "unit": "mm",
      "comment": "the rim's, the socket's and the peg's bevels",
      "model": false
    },
    {
      "name": "r_in",
      "expr": "ball_d / 2 + ball_gap",
      "unit": "mm",
      "comment": "the shell's inside",
      "model": false
    },
    {
      "name": "r_out",
      "expr": "r_in + wall",
      "unit": "mm",
      "comment": "the shell's outside",
      "model": false
    },
    {
      "name": "window_r",
      "expr": "18 mm",
      "unit": "mm",
      "comment": "the round window in front, where the ball shows",
      "model": false
    },
    {
      "name": "window_z",
      "expr": "15 mm",
      "unit": "mm",
      "comment": "the window's centre: its bottom stays 3.5 mm above the rim",
      "model": false
    },
    {
      "name": "arm_r",
      "expr": "4.5 mm",
      "unit": "mm",
      "comment": "the stubby arms",
      "model": false
    },
    {
      "name": "arm_in",
      "expr": "4 mm",
      "unit": "mm",
      "comment": "how far inside the shell's outside each arm starts",
      "model": false
    },
    {
      "name": "arm_y",
      "expr": "-6 mm",
      "unit": "mm",
      "comment": "each arm's shoulder, forward of the ball's centre",
      "model": false
    },
    {
      "name": "arm_z",
      "expr": "6 mm",
      "unit": "mm",
      "comment": "each arm's shoulder, above the ball's centre",
      "model": false
    },
    {
      "name": "arm_reach",
      "expr": "12.5 mm",
      "unit": "mm",
      "comment": "each arm's tip, out past its shoulder",
      "model": false
    },
    {
      "name": "arm_fwd",
      "expr": "4 mm",
      "unit": "mm",
      "comment": "each arm's tip, forward of its shoulder",
      "model": false
    },
    {
      "name": "foot",
      "expr": "1 mm",
      "unit": "mm",
      "comment": "how far each tip sinks below the rim, cut flat as a foot on the plate",
      "model": false
    },
    {
      "name": "neck_r",
      "expr": "12 mm",
      "unit": "mm",
      "comment": "the neck on top of the shell",
      "model": false
    },
    {
      "name": "neck_h",
      "expr": "4 mm",
      "unit": "mm",
      "comment": "the neck's height above the shell",
      "model": false
    },
    {
      "name": "neck_top",
      "expr": "r_out + neck_h",
      "unit": "mm",
      "comment": "where the head sits",
      "model": false
    },
    {
      "name": "peg_r",
      "expr": "4 mm",
      "unit": "mm",
      "comment": "the peg on the neck that the head glues onto",
      "model": false
    },
    {
      "name": "peg_l",
      "expr": "6.5 mm",
      "unit": "mm",
      "comment": "the peg's length",
      "model": false
    },
    {
      "name": "peg_play",
      "expr": "0.15 mm",
      "unit": "mm",
      "comment": "room on each side of the peg in the head's socket",
      "model": false
    },
    {
      "name": "socket_r",
      "expr": "peg_r + peg_play",
      "unit": "mm",
      "comment": "the head's socket",
      "model": false
    },
    {
      "name": "socket_depth",
      "expr": "7 mm",
      "unit": "mm",
      "comment": "the socket's depth: deeper than the peg, for the glue",
      "model": false
    },
    {
      "name": "head_r",
      "expr": "29 mm",
      "unit": "mm",
      "comment": "half the head's width",
      "model": false
    },
    {
      "name": "head_sy",
      "expr": "0.92",
      "unit": "",
      "comment": "the head's depth, as a share of its width",
      "model": false
    },
    {
      "name": "head_sz",
      "expr": "0.88",
      "unit": "",
      "comment": "the head's height, as a share of its width",
      "model": false
    },
    {
      "name": "head_lift",
      "expr": "22 mm",
      "unit": "mm",
      "comment": "the head's centre above where it sits: its bottom is cut flat",
      "model": false
    },
    {
      "name": "head_z",
      "expr": "neck_top + head_lift",
      "unit": "mm",
      "comment": "the head's centre",
      "model": false
    },
    {
      "name": "ear_r",
      "expr": "9 mm",
      "unit": "mm",
      "comment": "an ear, before it is stretched",
      "model": false
    },
    {
      "name": "ear_sx",
      "expr": "0.8",
      "unit": "",
      "comment": "an ear's width, as a share of ear_r",
      "model": false
    },
    {
      "name": "ear_sy",
      "expr": "0.5",
      "unit": "",
      "comment": "an ear's thickness, as a share of ear_r",
      "model": false
    },
    {
      "name": "ear_sz",
      "expr": "2",
      "unit": "",
      "comment": "an ear's length, as a share of ear_r",
      "model": false
    },
    {
      "name": "ear_x",
      "expr": "13 mm",
      "unit": "mm",
      "comment": "each ear's centre off the middle",
      "model": false
    },
    {
      "name": "ear_lift",
      "expr": "35.5 mm",
      "unit": "mm",
      "comment": "the ears' centres above the head's",
      "model": false
    },
    {
      "name": "ear_tilt",
      "expr": "10 deg",
      "unit": "deg",
      "comment": "how far each ear leans out",
      "model": false
    },
    {
      "name": "recess",
      "expr": "0.8 mm",
      "unit": "mm",
      "comment": "how deep the eyes and the mouth are sunk, for a paint pen or the inlays",
      "model": false
    },
    {
      "name": "eye_r",
      "expr": "2 mm",
      "unit": "mm",
      "comment": "an eye",
      "model": false
    },
    {
      "name": "eye_x",
      "expr": "9 mm",
      "unit": "mm",
      "comment": "each eye off the middle",
      "model": false
    },
    {
      "name": "eye_up",
      "expr": "2 mm",
      "unit": "mm",
      "comment": "the eyes above the head's centre",
      "model": false
    },
    {
      "name": "mouth_w",
      "expr": "1.6 mm",
      "unit": "mm",
      "comment": "each stroke of the X mouth: its width",
      "model": false
    },
    {
      "name": "mouth_l",
      "expr": "7 mm",
      "unit": "mm",
      "comment": "each stroke of the X mouth: its length",
      "model": false
    },
    {
      "name": "mouth_down",
      "expr": "8 mm",
      "unit": "mm",
      "comment": "the mouth below the head's centre",
      "model": false
    },
    {
      "name": "loop_R",
      "expr": "5 mm",
      "unit": "mm",
      "comment": "the keyring loop: its ring, to the middle of its wire",
      "model": false
    },
    {
      "name": "loop_r",
      "expr": "2 mm",
      "unit": "mm",
      "comment": "the loop's wire; its hole is 2 * (loop_R - loop_r) across",
      "model": false
    },
    {
      "name": "loop_y",
      "expr": "8 mm",
      "unit": "mm",
      "comment": "the loop's centre behind the head's, behind the ears",
      "model": false
    },
    {
      "name": "loop_up",
      "expr": "4.5 mm",
      "unit": "mm",
      "comment": "the loop's centre above the head's surface there",
      "model": false
    },
    {
      "name": "loop_z",
      "expr": "head_z + head_r * head_sz * sqrt(1 - pow(loop_y / (head_r * head_sy), 2)) + loop_up",
      "unit": "mm",
      "comment": "the loop's centre height",
      "model": false
    }
  ],
  "features": [
    {
      "id": 1,
      "name": "Sphere1",
      "suppressed": false,
      "body_names": [
        "Body"
      ],
      "requested_body_names": [
        "Body"
      ],
      "param_names": [
        "d1"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "r_out",
      "operation": "new_body"
    },
    {
      "id": 2,
      "name": "Cylinder1",
      "suppressed": false,
      "param_names": [
        "d2",
        "d3"
      ],
      "participants": [
        "Body"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "r_in"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "neck_r",
      "height": "neck_top - r_in",
      "operation": "join"
    },
    {
      "id": 3,
      "name": "Cylinder2",
      "suppressed": false,
      "param_names": [
        "d4",
        "d5"
      ],
      "participants": [
        "Body"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "neck_top"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "peg_r",
      "height": "peg_l",
      "operation": "join"
    },
    {
      "id": 4,
      "name": "Cylinder3",
      "suppressed": false,
      "param_names": [
        "d6",
        "d7"
      ],
      "participants": [
        "Body"
      ],
      "type": "cylinder",
      "base": [
        "(r_out - arm_in)",
        "arm_y",
        "arm_z"
      ],
      "axis": [
        "arm_reach / 1 mm",
        "-arm_fwd / 1 mm",
        "(arm_r - grip - foot - arm_z) / 1 mm"
      ],
      "radius": "arm_r",
      "height": "sqrt(pow(arm_reach / 1 mm, 2) + pow(arm_fwd / 1 mm, 2) + pow((arm_r - grip - foot - arm_z) / 1 mm, 2)) * 1 mm",
      "operation": "join"
    },
    {
      "id": 5,
      "name": "Sphere2",
      "suppressed": false,
      "param_names": [
        "d8"
      ],
      "participants": [
        "Body"
      ],
      "type": "sphere",
      "center": [
        "(r_out - arm_in + arm_reach)",
        "arm_y - arm_fwd",
        "arm_r - grip - foot"
      ],
      "radius": "arm_r",
      "operation": "join"
    },
    {
      "id": 6,
      "name": "Cylinder4",
      "suppressed": false,
      "param_names": [
        "d9",
        "d10"
      ],
      "participants": [
        "Body"
      ],
      "type": "cylinder",
      "base": [
        "-(r_out - arm_in)",
        "arm_y",
        "arm_z"
      ],
      "axis": [
        "-arm_reach / 1 mm",
        "-arm_fwd / 1 mm",
        "(arm_r - grip - foot - arm_z) / 1 mm"
      ],
      "radius": "arm_r",
      "height": "sqrt(pow(arm_reach / 1 mm, 2) + pow(arm_fwd / 1 mm, 2) + pow((arm_r - grip - foot - arm_z) / 1 mm, 2)) * 1 mm",
      "operation": "join"
    },
    {
      "id": 7,
      "name": "Sphere3",
      "suppressed": false,
      "param_names": [
        "d11"
      ],
      "participants": [
        "Body"
      ],
      "type": "sphere",
      "center": [
        "-(r_out - arm_in + arm_reach)",
        "arm_y - arm_fwd",
        "arm_r - grip - foot"
      ],
      "radius": "arm_r",
      "operation": "join"
    },
    {
      "id": 8,
      "name": "Sphere4",
      "suppressed": false,
      "param_names": [
        "d12"
      ],
      "participants": [
        "Body"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "r_in",
      "operation": "cut"
    },
    {
      "id": 9,
      "name": "Box1",
      "suppressed": false,
      "param_names": [
        "d13",
        "d14",
        "d15"
      ],
      "participants": [
        "Body"
      ],
      "type": "box",
      "corner": [
        0.0,
        0.0,
        "-grip - r_out / 2"
      ],
      "length": "2 * r_out + 40 mm",
      "width": "2 * r_out + 40 mm",
      "height": "r_out",
      "operation": "cut",
      "centred": true
    },
    {
      "id": 10,
      "name": "Cylinder5",
      "suppressed": false,
      "param_names": [
        "d16",
        "d17"
      ],
      "participants": [
        "Body"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "window_z"
      ],
      "axis": [0.0, -1.0, 0.0],
      "radius": "window_r",
      "height": "r_out + 20 mm",
      "operation": "cut"
    },
    {
      "id": 11,
      "name": "Chamfer1",
      "suppressed": false,
      "param_names": [
        "d18"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-52.546490684609346, -39.431431812424975, -6.500000000000012],
          "max": [52.54870670107976, 39.509964819975195, 50.050000000000004]
        }
      ],
      "edge_names": [
        "F8:side|F9:+z~1"
      ],
      "type": "chamfer",
      "edges": [
        [36.577, 0.0, -6.5]
      ],
      "distance": "chamfer",
      "body": "Body"
    },
    {
      "id": 12,
      "name": "Chamfer2",
      "suppressed": false,
      "param_names": [
        "d19"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-52.546490684609346, -39.431431812424975, -6.500000000000399],
          "max": [52.54870670107976, 39.509964819975195, 50.050000000000004]
        }
      ],
      "edge_names": [
        "F3:side|F3:top"
      ],
      "type": "chamfer",
      "edges": [
        [4.0, 0.0, 50.05]
      ],
      "distance": "chamfer",
      "body": "Body"
    },
    {
      "id": 13,
      "name": "Sphere5",
      "suppressed": false,
      "body_names": [
        "Head"
      ],
      "requested_body_names": [
        "Head"
      ],
      "param_names": [
        "d20"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "head_r",
      "operation": "new_body"
    },
    {
      "id": 14,
      "name": "Scale1",
      "suppressed": false,
      "param_names": [
        "d21",
        "d22",
        "d23",
        "d24"
      ],
      "type": "scale",
      "bodies": [
        "Head"
      ],
      "origin": [0.0, 0.0, 0.0],
      "factor": "1",
      "factors": [
        "1",
        "head_sy",
        "head_sz"
      ]
    },
    {
      "id": 15,
      "name": "Move1",
      "suppressed": false,
      "param_names": [
        "d25",
        "d26",
        "d27"
      ],
      "type": "move",
      "bodies": [
        "Head"
      ],
      "translate": [
        "0",
        "0",
        "head_z"
      ]
    },
    {
      "id": 16,
      "name": "Sphere6",
      "suppressed": false,
      "body_names": [
        "Ear R"
      ],
      "requested_body_names": [
        "Ear R"
      ],
      "param_names": [
        "d28"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "ear_r",
      "operation": "new_body"
    },
    {
      "id": 17,
      "name": "Scale2",
      "suppressed": false,
      "param_names": [
        "d29",
        "d30",
        "d31",
        "d32"
      ],
      "type": "scale",
      "bodies": [
        "Ear R"
      ],
      "origin": [0.0, 0.0, 0.0],
      "factor": "1",
      "factors": [
        "ear_sx",
        "ear_sy",
        "ear_sz"
      ]
    },
    {
      "id": 18,
      "name": "Move2",
      "suppressed": false,
      "param_names": [
        "d33",
        "d34",
        "d35",
        "d36"
      ],
      "type": "move",
      "bodies": [
        "Ear R"
      ],
      "translate": [
        "0",
        "0",
        "0"
      ],
      "rotate_axis": [0.0, 1.0, 0.0],
      "angle": "ear_tilt"
    },
    {
      "id": 19,
      "name": "Move3",
      "suppressed": false,
      "param_names": [
        "d37",
        "d38",
        "d39"
      ],
      "type": "move",
      "bodies": [
        "Ear R"
      ],
      "translate": [
        "ear_x",
        "0",
        "head_z + ear_lift"
      ]
    },
    {
      "id": 20,
      "name": "Combine1",
      "suppressed": false,
      "type": "combine",
      "target": "Head",
      "tools": [
        "Ear R"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 21,
      "name": "Sphere7",
      "suppressed": false,
      "body_names": [
        "Ear L"
      ],
      "requested_body_names": [
        "Ear L"
      ],
      "param_names": [
        "d40"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "ear_r",
      "operation": "new_body"
    },
    {
      "id": 22,
      "name": "Scale3",
      "suppressed": false,
      "param_names": [
        "d41",
        "d42",
        "d43",
        "d44"
      ],
      "type": "scale",
      "bodies": [
        "Ear L"
      ],
      "origin": [0.0, 0.0, 0.0],
      "factor": "1",
      "factors": [
        "ear_sx",
        "ear_sy",
        "ear_sz"
      ]
    },
    {
      "id": 23,
      "name": "Move4",
      "suppressed": false,
      "param_names": [
        "d45",
        "d46",
        "d47",
        "d48"
      ],
      "type": "move",
      "bodies": [
        "Ear L"
      ],
      "translate": [
        "0",
        "0",
        "0"
      ],
      "rotate_axis": [0.0, 1.0, 0.0],
      "angle": "-ear_tilt"
    },
    {
      "id": 24,
      "name": "Move5",
      "suppressed": false,
      "param_names": [
        "d49",
        "d50",
        "d51"
      ],
      "type": "move",
      "bodies": [
        "Ear L"
      ],
      "translate": [
        "-ear_x",
        "0",
        "head_z + ear_lift"
      ]
    },
    {
      "id": 25,
      "name": "Combine2",
      "suppressed": false,
      "type": "combine",
      "target": "Head",
      "tools": [
        "Ear L"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 26,
      "name": "Torus1",
      "suppressed": false,
      "body_names": [
        "Loop"
      ],
      "requested_body_names": [
        "Loop"
      ],
      "param_names": [
        "d52",
        "d53"
      ],
      "type": "torus",
      "center": [0.0, 0.0, 0.0],
      "major": "loop_R",
      "minor": "loop_r",
      "operation": "new_body"
    },
    {
      "id": 27,
      "name": "Move6",
      "suppressed": false,
      "param_names": [
        "d54",
        "d55",
        "d56",
        "d57"
      ],
      "type": "move",
      "bodies": [
        "Loop"
      ],
      "translate": [
        "0",
        "0",
        "0"
      ],
      "rotate_axis": [1.0, 0.0, 0.0],
      "angle": "90 deg"
    },
    {
      "id": 28,
      "name": "Move7",
      "suppressed": false,
      "param_names": [
        "d58",
        "d59",
        "d60"
      ],
      "type": "move",
      "bodies": [
        "Loop"
      ],
      "translate": [
        "0",
        "loop_y",
        "loop_z"
      ]
    },
    {
      "id": 29,
      "name": "Combine3",
      "suppressed": false,
      "type": "combine",
      "target": "Head",
      "tools": [
        "Loop"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 30,
      "name": "Box2",
      "suppressed": false,
      "param_names": [
        "d61",
        "d62",
        "d63"
      ],
      "participants": [
        "Head"
      ],
      "type": "box",
      "corner": [
        0.0,
        0.0,
        "neck_top - head_r"
      ],
      "length": "4 * head_r",
      "width": "4 * head_r",
      "height": "2 * head_r",
      "operation": "cut",
      "centred": true
    },
    {
      "id": 31,
      "name": "Cylinder6",
      "suppressed": false,
      "param_names": [
        "d64",
        "d65"
      ],
      "participants": [
        "Head"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "neck_top - 1 mm"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "socket_r",
      "height": "socket_depth + 1 mm",
      "operation": "cut"
    },
    {
      "id": 32,
      "name": "Chamfer3",
      "suppressed": false,
      "param_names": [
        "d66"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 0.0, 0.0],
          "min": [-28.999972792774734, -26.66190636076302, 43.55],
          "max": [28.997257408507178, 26.67826135524412, 118.82045455495788]
        }
      ],
      "edge_names": [
        "F30:+z|F31:side"
      ],
      "type": "chamfer",
      "edges": [
        [4.15, 0.0, 43.55]
      ],
      "distance": "chamfer",
      "body": "Head"
    },
    {
      "id": 33,
      "name": "Sphere8",
      "suppressed": false,
      "body_names": [
        "Skin"
      ],
      "requested_body_names": [
        "Skin"
      ],
      "param_names": [
        "d67"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "head_r",
      "operation": "new_body"
    },
    {
      "id": 34,
      "name": "Scale4",
      "suppressed": false,
      "param_names": [
        "d68",
        "d69",
        "d70",
        "d71"
      ],
      "type": "scale",
      "bodies": [
        "Skin"
      ],
      "origin": [0.0, 0.0, 0.0],
      "factor": "1",
      "factors": [
        "1",
        "head_sy",
        "head_sz"
      ]
    },
    {
      "id": 35,
      "name": "Move8",
      "suppressed": false,
      "param_names": [
        "d72",
        "d73",
        "d74"
      ],
      "type": "move",
      "bodies": [
        "Skin"
      ],
      "translate": [
        "0",
        "0",
        "head_z"
      ]
    },
    {
      "id": 36,
      "name": "Sphere9",
      "suppressed": false,
      "body_names": [
        "Skin core"
      ],
      "requested_body_names": [
        "Skin core"
      ],
      "param_names": [
        "d75"
      ],
      "type": "sphere",
      "center": [0.0, 0.0, 0.0],
      "radius": "head_r - recess",
      "operation": "new_body"
    },
    {
      "id": 37,
      "name": "Scale5",
      "suppressed": false,
      "param_names": [
        "d76",
        "d77",
        "d78",
        "d79"
      ],
      "type": "scale",
      "bodies": [
        "Skin core"
      ],
      "origin": [0.0, 0.0, 0.0],
      "factor": "1",
      "factors": [
        "1",
        "(head_r * head_sy - recess) / (head_r - recess)",
        "(head_r * head_sz - recess) / (head_r - recess)"
      ]
    },
    {
      "id": 38,
      "name": "Move9",
      "suppressed": false,
      "param_names": [
        "d80",
        "d81",
        "d82"
      ],
      "type": "move",
      "bodies": [
        "Skin core"
      ],
      "translate": [
        "0",
        "0",
        "head_z"
      ]
    },
    {
      "id": 39,
      "name": "Combine4",
      "suppressed": false,
      "type": "combine",
      "target": "Skin",
      "tools": [
        "Skin core"
      ],
      "operation": "cut",
      "keep_tools": false
    },
    {
      "id": 40,
      "name": "Cylinder7",
      "suppressed": false,
      "body_names": [
        "Eye R inlay"
      ],
      "requested_body_names": [
        "Eye R inlay"
      ],
      "param_names": [
        "d83",
        "d84"
      ],
      "type": "cylinder",
      "base": [
        "eye_x",
        0.0,
        "head_z + eye_up"
      ],
      "axis": [0.0, -1.0, 0.0],
      "radius": "eye_r",
      "height": "head_r",
      "operation": "new_body"
    },
    {
      "id": 41,
      "name": "Cylinder8",
      "suppressed": false,
      "body_names": [
        "Eye L inlay"
      ],
      "requested_body_names": [
        "Eye L inlay"
      ],
      "param_names": [
        "d85",
        "d86"
      ],
      "type": "cylinder",
      "base": [
        "-eye_x",
        0.0,
        "head_z + eye_up"
      ],
      "axis": [0.0, -1.0, 0.0],
      "radius": "eye_r",
      "height": "head_r",
      "operation": "new_body"
    },
    {
      "id": 42,
      "name": "Box3",
      "suppressed": false,
      "body_names": [
        "Mouth inlay"
      ],
      "requested_body_names": [
        "Mouth inlay"
      ],
      "param_names": [
        "d87",
        "d88",
        "d89"
      ],
      "type": "box",
      "corner": [0.0, 0.0, 0.0],
      "length": "mouth_w",
      "width": "head_r",
      "height": "mouth_l",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 43,
      "name": "Move10",
      "suppressed": false,
      "param_names": [
        "d90",
        "d91",
        "d92",
        "d93"
      ],
      "type": "move",
      "bodies": [
        "Mouth inlay"
      ],
      "translate": [
        "0",
        "0",
        "0"
      ],
      "rotate_axis": [0.0, 1.0, 0.0],
      "angle": "45 deg"
    },
    {
      "id": 44,
      "name": "Move11",
      "suppressed": false,
      "param_names": [
        "d94",
        "d95",
        "d96"
      ],
      "type": "move",
      "bodies": [
        "Mouth inlay"
      ],
      "translate": [
        "0",
        "-head_r / 2",
        "head_z - mouth_down"
      ]
    },
    {
      "id": 45,
      "name": "Box4",
      "suppressed": false,
      "body_names": [
        "Stroke"
      ],
      "requested_body_names": [
        "Stroke"
      ],
      "param_names": [
        "d97",
        "d98",
        "d99"
      ],
      "type": "box",
      "corner": [0.0, 0.0, 0.0],
      "length": "mouth_w",
      "width": "head_r",
      "height": "mouth_l",
      "operation": "new_body",
      "centred": true
    },
    {
      "id": 46,
      "name": "Move12",
      "suppressed": false,
      "param_names": [
        "d100",
        "d101",
        "d102",
        "d103"
      ],
      "type": "move",
      "bodies": [
        "Stroke"
      ],
      "translate": [
        "0",
        "0",
        "0"
      ],
      "rotate_axis": [0.0, 1.0, 0.0],
      "angle": "-45 deg"
    },
    {
      "id": 47,
      "name": "Move13",
      "suppressed": false,
      "param_names": [
        "d104",
        "d105",
        "d106"
      ],
      "type": "move",
      "bodies": [
        "Stroke"
      ],
      "translate": [
        "0",
        "-head_r / 2",
        "head_z - mouth_down"
      ]
    },
    {
      "id": 48,
      "name": "Combine5",
      "suppressed": false,
      "type": "combine",
      "target": "Mouth inlay",
      "tools": [
        "Stroke"
      ],
      "operation": "join",
      "keep_tools": false
    },
    {
      "id": 49,
      "name": "Combine6",
      "suppressed": false,
      "type": "combine",
      "target": "Eye R inlay",
      "tools": [
        "Skin"
      ],
      "operation": "intersect",
      "keep_tools": true
    },
    {
      "id": 50,
      "name": "Combine7",
      "suppressed": false,
      "type": "combine",
      "target": "Eye L inlay",
      "tools": [
        "Skin"
      ],
      "operation": "intersect",
      "keep_tools": true
    },
    {
      "id": 51,
      "name": "Combine8",
      "suppressed": false,
      "type": "combine",
      "target": "Mouth inlay",
      "tools": [
        "Skin"
      ],
      "operation": "intersect",
      "keep_tools": true
    },
    {
      "id": 52,
      "name": "Remove1",
      "suppressed": false,
      "type": "remove",
      "bodies": [
        "Skin"
      ]
    },
    {
      "id": 53,
      "name": "Combine9",
      "suppressed": false,
      "type": "combine",
      "target": "Head",
      "tools": [
        "Eye R inlay",
        "Eye L inlay",
        "Mouth inlay"
      ],
      "operation": "cut",
      "keep_tools": true
    }
  ],
  "next_id": 54,
  "next_component_color_index": 0
}