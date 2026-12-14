# 3d-models Phase 3: the phase-end council

Four read-only reviewers (goal fit and scenarios, reliability, security and privacy, simplicity)
read the whole of `phase-3` (`101b87f..aa3f1bc`: the bunny ball holder, its docs and the final
review's fixes) against the spec, the plan and the Q&A page. Their reports follow as they gave
them, before anything acts on them; paths to scratch files outside the repo are left out. What
became of each finding is in phase end step 4's commit and the decisions at the bottom.

## Goal fit and scenarios

The phase delivers what Dan asked: two versions, A with the loop behind the ears and B with it on
the back of the head, each with a 74 mm and a 73 mm STL. "Done means" holds for what's built, with
only the PR and step 9 (the live pages) left. Checked and fine: `uv run --frozen pytest -q` gives
334 passed; every built file matches its `build.json` hash; the notes' numbers match the geometry
(rim 0.68 mm narrower than the ball, socket 0.3 mm wider and 0.5 mm deeper, 6 mm hole, 0.8 mm
recess); each loop's hole direction in the code matches its notes and the check's test rod; each
STL comes apart into 5 pieces (body, head, three inlays), so both slicer routes in the notes work.

1. **Important.** `models/bunny-ball-holder-{ear,back}-loop/model.yml:22-23`. The notes' only fix
   for a ball that "won't go in" is to change `ball_d` to the ball's size. For a 74 mm ball in the
   74 mm STL that changes nothing. Decided without Dan 8 names this exact failure and its fix ("the
   rim sanded or `ball_gap` raised"), but the page doesn't. A closed PETG hoop 0.68 mm too small may
   be hard to push past: a rough estimate, not verified, is well over 100 N. Fix: one sentence. If
   the ball is the right size but won't go in, sand the bevel or set `grip` to 6 mm (rim about 0.52
   mm narrower). If it drops out, set `grip` to 7 mm (about 0.84 mm). Both stay inside the test's
   0.4–1.2 mm bound.
2. **Minor.** S41, `tests/test_bunny_ball_holder.py:160`, `back-loop/model.yml:35-37`. The test only
   shows each loop is above the centre of mass. B's centre of mass (y 0.7, z 47, with a 26 g ball)
   sits 31 mm in front of where the keyring bears (y 31.2, z 68.6). Hung free, from a carabiner on a
   strap, B tips about 55° face-down. On a flat bag it does rest near upright, because the shell's
   back (y 39.55) sticks out past the loop (38.18). So S41's claim holds as scoped, but the note
   gives the wrong reason ("above the centre of mass, so…"). A hangs only about 8° off. Fix: the
   note says B needs the bag behind it, and S41 says B's upright hang is argued, not tested.
3. **Minor.** S40 and S42 Proof columns, `tests/test_bunny_ball_holder.py:129`. `socket_r - peg_r ==
   peg_play` can't fail, because `scripts/bunny.py:88` defines `socket_r` that way. Nothing
   measures the built socket or checks that the inlays fill their recesses exactly; the only proof
   is `make bunny-check` finding no overlaps, and neither row names it. Fix: name `make bunny-check`
   in both rows, or measure the socket from the head's vertices.
4. **Minor.** `scripts/models.py:39` renders every model's picture from the same `iso` view. A's
   and B's pictures differ only by a loop about 15 px across, and A's is half hidden behind an ear.
   On the Models page the two cards look the same apart from their titles. Fix: let `model.yml`
   choose the view (from behind), or rely on the titles.
5. **Minor.** The Files list (`scripts/gallery.py:126-129`) reads "…-73mm.stl: for 73 mm" next to
   "for a 74 mm outdoor ball", so "indoor" appears only in the notes. Fix: the 73 mm line names the
   indoor ball.
6. **Minor (a surprise).** With a ball in, the holder can't stand on a table: the ball hangs 30.5
   mm below the rim and feet (`ball_d/2 − grip`), and the centre of mass sits about 47 mm above the
   ball's centre, so it tips over. The arms only act as feet on the print plate. Fix: a line in the
   notes.

Verdict: goal met, nothing Critical; add the rim fix (1) to the notes before the PR.

## Reliability

What holds up, each checked: CI should pass as it does here (the bunny STLs are plain git files,
not LFS, with `models/** -text`; the tests find them through `__file__`; nothing reads the clock or
the time zone; `pytest -q` gives 334 passed in 22 s; the bunny, gallery and mesh tests also pass
under `TZ=UTC`; models-check, lint and privacy pass). Export order can't break the tests:
`vertices()` builds a frozenset, and two exports of the same design hold the same 98,328
triangles. `make bunny-check` is not vacuous: after `parameters.change ball_d=73 mm` the Body
measures ±52.05 mm (±52.55 at 74), and a 74 mm test ball overlaps it; a 6.4 mm rod at the check's
rod position hits the Head in both versions, so the 5 mm rod really goes through each loop. The
design rebuilds from `bunny.py`: regenerating both designs gives JSON identical to the committed
`.sc` files except `name`. The loop and the peg are strong enough: each loop's two 12.6 mm² sides
hold roughly 400 N across layers; hanging puts about 1 N on them and on the peg.

1. **Minor:** `models/bunny-ball-holder-*/build.json:3`. Commit c1aa296 changed a comment in each
   `.sc` and recorded the new design hash, but kept the STL and PNG hashes from e9e8b2d. So
   build.json was updated by hand without a rebuild, and nothing says so. The ear-loop STL's
   triangles match a fresh export, so the files are right. Fix: add a ruling, or run `make models`.
2. **Minor:** `scripts/gallery.py:201-204`. Only `deg` is converted. eval.json gives every length
   in mm whatever the unit (`0.75 in` gives 19.05, `2 cm` gives 20, `0.1 m` gives 100). A future
   model's page would show "19.05 in". Fix: convert from mm and rad with a unit table, or always
   show mm.
3. **Minor:** `tests/test_bunny_ball_holder.py:197-202`. The test that the saved design is the
   generator's compares parameters only. A feature edited in `bunny.py` or in the app still passes.
   Fix: also compare each of the 53 features' type and expression fields with the matching command.
   This needs no SolidCraft, so it runs on CI.
4. **Minor:** `scripts/bunny.py:1-3` and the plan's phase-end list. The inline script block is what
   makes `uv run --frozen` refuse the script. The phase-end row's reason ("runs without the
   project's YAML reader") has been false since 155ed1c. Fix: drop the block, go back to `uv run
   --frozen scripts/bunny.py`, and have `check()` read `models.sizes()`.
5. **Minor:** `tests/test_bunny_ball_holder.py:212-214`. This test passes only while `GIT_DIR` is
   unset: `GIT_DIR=… git rev-parse --git-dir` succeeds outside a repo. A future git hook that sets
   `GIT_DIR` would fail it. Fix: unset `GIT_DIR` and `GIT_WORK_TREE` for the test.
6. **Minor, physical:** the 3.5 mm band under the window (`bunny.py:74`). The rim is 0.68 mm
   narrower than the ball, which stretches the hoop 0.92% (0.96% at 73 mm), more if elephant's-foot
   compensation is off. The 3.5 × 2.4 mm band is the most flexible part of the hoop, so it stretches
   most and is where a crack would likely start. Fix: in S43 or the notes, cut the body at z ≈ +5 mm
   in the slicer and print just the rim to test the snap first.
7. **Minor:** `model.yml:22`, both models. Under USA Pickleball's standard (from memory), balls run
   72.9 to 75.4 mm and up to 0.5 mm out of round; the 74 mm holder takes balls up to 74.3 mm. Fix:
   tell the user to measure the ball across several axes and use the largest.
8. **Minor:** `model.yml:16`. The head is 75 mm tall, with its centre of mass 24.5 mm up, on a flat
   of about 29 × 27 mm (about 556 mm² after the socket), only 1.5 mm wider than the neck front to
   back. Only the body gets a brim. Fix: brim the head too.
9. **Minor:** `model.yml:25-26`. The notes name no glue. PETG with 0.15 mm a side needs epoxy or gel
   CA, and version A hangs entirely on this joint. The round peg also lets the head turn while the
   glue sets. Fix: name the glue; optionally add a flat on the peg.

Verdict: CI-safe and reproducible, and `make bunny-check` is sound; no Critical or Important
findings, nine Minor ones for the phase-end list; whether the band survives the snap is S43's
question.

## Security and privacy

**Security checklist, the whole branch:**

- **Secrets: fine.** `gitleaks git --redact` over the range found no leaks, and the full `make
  leaks` history scan (174 commits) found none either. gitleaks skips binaries, so those were
  checked by hand (below).
- **Permissions: not applicable.** No workflow, file-mode, settings or ignore change. `ci.yml` is
  untouched: `contents: read`, and Pages deploys from main only.
- **Network exposure: not applicable.** There is no network code. `bunny.py` runs the local
  `solidcraft-cli`. Pushing phase-3 runs CI but deploys nothing.
- **Failing closed: fine.** `bunny.py` uses `check=True`, raises KeyError on a missing field, and
  exits non-zero on any overlap or unchecked body. In the gallery fix, a TypeError aborts before
  `rmtree`, so the old pages stay.
- **Injection: fine.** Subprocess calls take a list with no shell. JSON is written with
  `json.dumps`. `SOLIDCRAFT_CLI` works the same way as in models.py.
- **Logging: fine.** The scripts print only counts, plus a `.git` path to the terminal. No paths
  appear in commits.

**Privacy.** Personal data: the author and committer on all 15 commits are Dan's name and address,
identical to all 157 commits on main; no home-folder paths, addresses, hostnames or places appear
in the tree or the messages; `make privacy` and `make models-check` pass (12 models). The
character's name: 0 hits for the candidate names in the tree, every patch in the range, the 15
messages, the binaries' bytes, and the untracked and ignored files; a manual check only, since no
denylist exists yet. The photo: not in the history; both PNGs are SolidCraft renders.

**Binary files the push adds** (all added in e9e8b2d, never modified; 19,360,975 bytes in all):

- `models/bunny-ball-holder-ear-loop/bunny-ball-holder-ear-loop.stl`: 4,916,484
- `models/bunny-ball-holder-ear-loop/bunny-ball-holder-ear-loop-73mm.stl`: 4,900,684
- `models/bunny-ball-holder-ear-loop/bunny-ball-holder-ear-loop.png`: 165,322
- `models/bunny-ball-holder-back-loop/bunny-ball-holder-back-loop.stl`: 4,614,884
- `models/bunny-ball-holder-back-loop/bunny-ball-holder-back-loop-73mm.stl`: 4,598,084
- `models/bunny-ball-holder-back-loop/bunny-ball-holder-back-loop.png`: 165,517

Each STL header reads only `SolidCraft STL <slug>`; each file size is exactly 84 + 50 × the
triangle count, and every attribute byte is zero. Each PNG is 1200×900 and holds only IHDR, IDAT
and IEND, with nothing after IEND.

**Tier:** Tier 2 is right for the model; `3713483` is display-only feature code with a test, Tier 2
(Tier 3 would also fit), not higher. **AGENTS.md in ce9427e:** it only adds `make bunny-check` to
the command list and says `make check` skips it; the push gate, the Stops, the hooks, the gitleaks
config, CI and the ignore entries are untouched, so no guard is weakened.

1. **Minor: the commits' time zone gives a hint of location.** All 157 commits on main carry -0700;
   all 15 phase-3 commits carry -0500. The push shows publicly that Dan's machine changed time zone.
   It is only an offset, not a place. Fix: name it in the push request for Dan to accept. Removing
   it means rewriting history, which AGENTS.md never allows the agent; only Dan can choose that.
2. **Minor: the published text records where the design came from.** The start council quotes the
   scratch design calling the model "a printable copy of the bunny holder in Dan's photo", and the
   Q&A page says the photo shows someone else's print and that a paid listing exists. Both pages are
   linked from the public site's Design page, next to models that carry CC BY-NC. Dan was told this
   and settled the likeness in Q&A 8. Rewording these lines later won't remove them from history.
   Fix: none in the code; say in the push request that this text goes public with the binaries.

Verdict: security is clean, with no Critical or Important findings. Phase-3 is ready for the push
request naming the six binaries above, with findings 1 and 2 stated in it.

## Simplicity

The bunny tests pass (36 in 0.81 s).

1. **Important.** `scripts/bunny.py:1-3, 337-338, 358`; `tests/test_bunny_ball_holder.py:205-209`.
   The phase-end list's row on the indoor size no longer holds its reason: since `155ed1c`, `make
   bunny-check` runs the script with the project's Python, which has pyyaml and can `import
   models`. Simpler: delete the empty inline script block, which is what broke `28481f8`, and use
   `models.cli()` and `models.sizes()`. That removes `cli()` and its test, and the hard-coded 74 and
   73 mm. Fix now.
2. **Important (makes the next model cheaper).** `bunny.py:8` and the plan's Step 5: rebuilding a
   design takes three manual commands (the generator, `solidcraft-cli run` once per version, then
   `make models`). This phase did it twice (`e9e8b2d`, `c1aa296`), which breaks AGENTS.md's rule
   that a command run more than once becomes a target. `P()`, `save()` and the main block are also
   copied from `gauges.py`, and the gauges' copy still writes to `.git/`. Simpler: when the next
   generator arrives, add a `scripts/designs.py` with `P`, `cmd`, `save`, `git_dir`, and a step that
   writes and runs each script; one `make designs` target, and a general overlap-check target, so
   the next model doesn't add a new `<model>-check` named in five docs. Move the gauges' row and
   this helper to Later as one row.
3. **Minor.** The phase-end list's generator rows: fix now, in one commit, the version chosen by
   slug in three places (a `VERSIONS` table of loop parameters, ring axis and rod), `neck_top`
   worked out twice and the nine constants in one tuple, the `SIZES` name, and the test's copies of
   `INLAYS` and `conftest.stl_extents`'s parsing. Each should leave the generated scripts
   byte-identical (diff the JSON), so nothing is rebuilt and no new STL needs Dan's look. `check()`
   untested: Later, or drop it; `make bunny-check` is its test.
4. **Minor.** `tests:129`: `socket_r - peg_r == peg_play` restates `bunny.py:88`'s expression, so it
   can never fail. Drop it; the ranges below it hold.
5. **Minor.** The two `model.yml` files share 34 of their 37 or 38 lines. Keeping them separate is
   fine, but the untested sentences can drift apart. A short test that the print block and the
   first three notes paragraphs match costs less than generating the files.
6. **Minor.** Docs that went beyond AGENTS.md: the plan's findings table is a third copy of what the
   close commit and the phase-end list hold; the phase-end ruling on two reviews decides again what
   the start council ruled (simplicity 9); the listings have already drifted from the code (the
   "Built differently" note), but AGENTS.md requires them, so that cost is the rule's, not the
   phase's.

Verdict: the generator and test pair is about as simple as a fully parametric, STL-checked design
allows. Do items 1 and 3 now: one commit with no rebuild. Leave the shared helper and a
design-regeneration target for the next generated model.

## Decisions

Each claim was checked before acting. One didn't hold: reliability 1 read the unchanged STL and
picture hashes in `c1aa296`'s `build.json` as a hand edit, but `make models` rebuilt both models
there ("2 built"), and solidcraft-cli 0.63.0 exported byte-identical files, so their hashes stayed.

| Finding | Severity | Decision |
|---|---|---|
| Goal fit 1: no fix in the notes for a ball of the right size that won't go in | Important | fixed in `c55ab15`: sand the bevel or `grip` 6 mm; `grip` 7 mm if it falls out |
| Simplicity 1, reliability 4: the inline script block; `cli()`; the typed-in sizes | Important | fixed in `1eebe3f`: no block, `models.cli()` and `models.sizes()` |
| Simplicity 2: a shared helper and targets for the next generator | Important | Later, S44: worth doing when a third generator arrives |
| Simplicity 3: the phase-end list's generator rows | Minor | fixed in `1eebe3f`, the scripts byte-identical; `check()`'s test to Later, S44 |
| Goal fit 3, simplicity 4: a test that restated an expression; S40's and S42's proof | Minor | fixed in `1eebe3f` and `c55ab15` |
| Goal fit 2: why B hangs upright | Minor | fixed in `c55ab15`: the notes and S41 |
| Goal fit 4 and 5: the pictures alike; "for 73 mm" | Minor | Later, S45 |
| Goal fit 6: the holder can't stand | Minor | fixed in `c55ab15`: the notes say it hangs |
| Reliability 1: `build.json` thought edited by hand | Minor | not so (above); no change |
| Reliability 2: a length in another unit shown wrongly | Minor | fixed in `b5ef976` |
| Reliability 3: the drift test reads parameters only | Minor | Later, S44 |
| Reliability 5: the git-directory test and `GIT_DIR` | Minor | fixed in `1eebe3f` |
| Reliability 6 to 9: the band under the window, the ball's size, the head's brim, the glue | Minor | fixed in `c55ab15`: the notes and print settings; whether the band holds is S43's |
| Simplicity 5: the two `model.yml` files drifting apart | Minor | fixed in `c55ab15`: a test holds them alike |
| Simplicity 6: docs beyond `AGENTS.md` | Minor | Ruling: kept; the listings are the rules', and the findings table stands in for a close that named findings by number only. If wrong: a few dozen lines of plan to skip |
| Security 1 and 2: the commits' time zone; the published text on the design's origin | Minor | to Dan, in the push request |

