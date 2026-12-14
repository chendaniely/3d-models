# 3d-models Phase 3: the phase-start council

Four read-only reviewers (goal fit and scenarios, reliability, security and privacy, simplicity)
read Phase 3's plan, the spec's Phase 3 rows and the Q&A page (`70e7c20`), against the code as
built in the `phase-3` working tree, not yet committed: `scripts/bunny.py`,
`tests/test_bunny_ball_holder.py` and the two models. Their reports follow as they gave them,
before anything acts on them; paths to scratch files outside the repo are left out. What became of
each finding is in the phase start commit that follows.

## Goal fit and scenarios

Nothing changed. The built files match the plan's listings exactly, and the 18 tests pass. The two
versions differ as Dan asked: A's loop sits behind the ears with its hole running front to back,
B's sits on the shell's back with its hole running side to side. The bbox and volume tests confirm
the difference.

1. **Important.** `models/bunny-ball-holder-back-loop/model.yml:3,33`; `back_z` in
   `scripts/bunny.py`. B's loop is at z=10. By eval.json's own centre-of-mass numbers, the
   assembled holder's centre of mass is at z≈47 solid with a 26 g ball, and about 30 at 15% infill.
   Either way it is above the loop and 43 mm in front of it. On a keyring B tips head-forward until
   the shell's lower back meets the bag. So "hangs flat against a bag, its face out" (Dan's reason in
   Q&A 1) is neither met nor tested. Any loop on the shell's back sits below the centre of mass,
   because the head is the heavy part. Fix: take it to Dan (move the loop to the back of the neck or
   head, or keep it and say it leans). Add a test that each loop sits above the combined
   `center_of_mass`. A passes: 94.8 against 47, leaning back about 8°.
2. **Important.** `scripts/gallery.py:139-141`, which writes `website/models/bunny-*.qmd:108`. The
   generated page tells readers to change `clearance` "for your printer's fit (the fit-test coupon
   finds it)". In this model `clearance` is the room round the ball, and it sets the snap. At 0.2 mm
   the rim is 1.34 mm narrower than the ball, outside S39's 0.4–1.2. Fix: rename the parameter
   (`ball_clearance`), or let model.yml turn that line off.
3. **Important.** Both `model.yml:10` against `:29-30`. "Split the STL to objects" drops each inlay
   to the plate away from its recess, so the AMS step ("load the head and its inlays as one object of
   several parts") can't follow from it. The paint-pen route never says to delete the three 0.8 mm
   inlay slivers. Fix: spell out both routes (one colour: split to objects, delete the inlays; AMS:
   body as its own object, head and inlays split to parts), or export the parts separately.
4. **Important.** Plan :24, Q&A :25 (answer 3), README :41 and spec :71 all say SolidCraft 0.30.1.
   Both bunny `build.json:9` files record solidcraft-cli 0.63.0, and their `.sc` files are format
   `solidcraft/90`; every other model is `/48`. Dan's app (D3) may not open them, and `make models`
   may fail on the documented version. Fix: record the upgrade (Q&A or decided-without-Dan, then
   README, spec and plan), or rebuild under 0.30.1.
5. **Important.** `tests/test_bunny_ball_holder.py:45-54, 64-82`. The S39 snap and loose fit, and
   the S40 socket play and flat cover, are arithmetic on the parameters. The 73 mm case never reads
   the 73 mm STL. "Nothing touches the ball" rests on a one-off script kept outside the repo,
   recorded only in a commit message. The geometry itself is right; measured on the STLs: the
   nearest vertex to the ball's centre is 37.5 mm, and 37.0 in the 73 mm STL; the rim's inside
   radius is 36.64 and 36.13 mm, so the rim is 0.73 and 0.75 mm narrower than the ball. Tests that
   read the built files would therefore pass. Fix: test against the STLs, the `-73mm` ones included
   (conftest's `stl_extents`, nearest-vertex radius = `r_in`, rim vertices at z=−grip). Commit the
   interference script or its output.
6. **Minor.** `test:85-93`. The test holds the inlays' volumes but not that they were cut out of the
   head; a failed cut would leave the face solid and still pass. Fix: assert the Head has at least 3
   cylinder faces (the socket and two eyes), or that its volume drops by the inlays'.
7. **Minor.** Both `model.yml:15` (print settings): the supports list leaves out B's loop, whose
   underside floats at z=3, 11 mm above the plate; the arm tips bottom out at z=−7.5, 0.5 mm above
   the plate, too low for a support, so they print as sagging islands (drop them to −8 as feet, or
   raise them); the body stands 58 mm tall on a 2.45 mm-wide C-shaped rim (suggest a brim); the 6 mm
   loop holes print horizontally and may close up below a 5 mm wire (suggest drilling them out).
8. **Minor.** The window (`window_r` 24, centred at z=−6) cuts about 81° out of the rim; the STL's
   rim ends at y=−30.9. The remaining 278° C still holds the ball, since it is more than 180°. But
   the snap will be softer than the full-ring "0.7 mm narrower" in the notes suggests. Note it for
   S43 (does the ball stay in on a bouncing bag?).

Verdict: A meets the goal, and S39–S42 are built correctly, but several docs are wrong. Before the
close: settle B's hang with Dan, fix the clearance text, the slicer steps and the version records,
and make the fit tests read the built files.

## Reliability

What holds up, checked first: the tests are CI-safe (all 18 pass in 0.05 s, read only the committed
eval.json and model.yml files, never call SolidCraft, and use no machine-specific path); the design
follows `ball_d` (both designs re-evaluated at 73 mm with `solidcraft-cli eval --param "ball_d=73
mm"`: all five bodies stay closed with one shell each, the Body gets 1.0 mm narrower and 0.5 mm
lower, the neck and head drop 0.5 mm, `back_y` moves from 43.13 to 42.61, and the rim stays 0.75 mm
narrower than the ball); all four STLs are watertight; lint and format pass.

1. **Important (top priority: version B doesn't hang as described).** `scripts/bunny.py:84`
   (`back_z` 10 mm), `models/bunny-ball-holder-back-loop/model.yml:3,33`. Combining eval.json's
   masses and centres of mass with a 26 g ball, the assembled holder's centre of mass sits at
   z≈30–47 mm (head printed 35% to 100% dense), y≈1. B's hole top is at z=13, y=43: below the centre
   of mass and 42 mm behind it. On a keyring it pivots about the hole's X axis and swings forward,
   away from the bag, until it hangs head-down. "Hangs flat against a bag, its face out" is wrong.
   Fix: put B's loop above the centre of mass (back of the head, or upper back, z≳55). Add a CI test
   from eval.json: hole top z > assembled centre-of-mass z. A already passes (97.8 vs ≤47).
2. **Important.** `bunny.py:39-40,175-183`; `tests/test_bunny_ball_holder.py:24-27,54`. The window
   spans z −30 to 18, so it cuts about 75–82° out of the front of the rim. A front snapshot shows an
   arch open at the bottom. The rim is a C-clip, not the closed hoop that `rim()` and the notes' "0.7
   mm narrower" assume. A C goes in more easily, comes out more easily, and its free ends are the
   weakest point. Fix: either keep a closed band below the window (assert window_z − window_r ≥
   −grip + 3 mm and resize the window), or say "C-shaped" in S39 and the notes and let S43 decide.
3. **Important.** `bunny.py:34-36`; `model.yml:19`; spec S39; plan Review Focus 1 ("not rattle").
   With 0.5 mm clearance in a spherical cavity, the ball drops 2.83 mm onto the rim's square inner
   corner before it touches (2.78 mm at 73), from d = g − √(g² − c(2r+c)). That is 3.3 mm of vertical
   travel, so it will rattle. "0.5 mm all round" holds only while the ball is centred. Fix: clearance
   ≈0.15 mm with grip ≈6 mm keeps the rim 0.68 mm narrower than the ball and cuts the drop to about
   1.0 mm. Add a test that bounds the drop.
4. **Important.** Both fits are printed as first layers: the body prints on its rim and the head on
   its flat bottom. Elephant's foot narrows the rim and the socket mouth by roughly 0.2–0.4 mm. The
   rim could end up about 1.1 mm narrower than the ball, and the socket's 0.15 mm play can disappear
   at the mouth. Fix: a 0.5 mm × 45° chamfer on the rim's inner edge, the socket mouth and the peg
   tip. Mention elephant's-foot compensation in the print settings.
5. **Important (wrong doc, reproducibility).** `README.md:41` and `plan:24` say solidcraft-cli
   0.30.1. Both bunny build.json files record 0.63.0, and both .sc files are format
   `solidcraft/90`; every other model is `/48`. SolidCraft's own docs say older versions "may
   refuse" designs saved in a newer format. Fix: state the version the bunny needs.
6. **Minor.** `bunny.py:143-161`. The arms are placed with typed-in numbers; 13.68 mm is
   |(9.5,−4,−9)| worked out by hand. The arm tips bottom out at z=−7.5, 0.5 mm above the plate when
   the body prints on its rim: a support sliver, or the tip prints in air. Each arm cylinder's start
   cap pokes up to 3.1 mm out of the shell as a flat facet, visible at the shoulders. Fix: tip centre
   z = −grip + arm_r, so the tips rest on the plate; compute the length with `math.dist`; start the
   cylinder at r_out − 4 mm, and the final r_in cut trims the inside.
7. **Minor.** `model.yml:10,15` in both models. "Split to objects" drops the three 0.8 mm inlays
   loose onto the plate, which contradicts the notes' "one object of several parts". B's Supports
   row leaves out the loop, whose lower arc overhangs 11 mm above the plate.
8. **Minor.** `tests:45-54`. The 73 mm case is computed from formulas; no test reads `-73mm.stl`.
   Fix: assert with `conftest.stl_extents` that the 73 mm STL is 1.00 mm narrower in X and 0.50 mm
   lower than the 74 mm one.
9. **Minor.** `bunny.py:288` writes to `root/.git/`, which fails in a git worktree, where `.git` is a
   file (`gauges.py` has the same flaw). No test ties `bunny.py` to the saved .sc files, so drift
   between the generator and the designs goes unnoticed. Fix: use `git rev-parse --git-dir`, and add
   a test comparing `design(slug)`'s `parameters.add` list with each .sc's params.

Verdict: the tests, CI and the 73 mm rebuild are sound. Fix B's loop height (1) and the rim and
rattle claims (2–4) before S39 and S41 are called met.

## Security and privacy

**Security checklist (Phase 3, Task 1)**

- **Secrets: fine.** `gitleaks dir` on every new file and `gitleaks git` on `main..phase-3`: no
  leaks, and no tokens in the code or the listings.
- **Permissions: fine.** `scripts/bunny.py` writes only `<root>/.git/<slug>-script.json` and creates
  the `models/<slug>` folders. It installs no hooks and changes no file modes, and CI is untouched
  (`contents: read`).
- **Network exposure: not applicable to the code**, which makes no network calls. Only `main`
  deploys Pages (`ci.yml`), and `phase-3` has no upstream.
- **Failing closed: fine.** There is no try/except anywhere. The interference script uses
  `check=True` and hits a KeyError if a field is missing, and the tests fail with FileNotFoundError
  when there is no eval.json.
- **Injection: fine.** No shell is used: subprocess gets a list, JSON is written with `json.dumps`,
  and `gallery.py` escapes the free text in `model.yml`.
- **Logging: fine.** The scripts print a path as it was given and some counts. The commit and close
  messages hold no paths.

**Privacy.** Personal data: none in the Phase 3 files; no `/Users` paths, emails or places; `make
privacy` passes; the STL headers are only `SolidCraft STL <slug>`; the PNGs hold only the IHDR,
IDAT and IEND chunks. The github.com/chendaniely link is already on `main` (6 files), and the commit
author line was public before this phase. The photo: not in the tree; the PNGs are SolidCraft
renders. The character: neither the tracked files nor any commit in the history names it (0 hits);
decided without Dan 6 and the spec's open item leave the publishing call to Dan; findings 1 and 3
are the exceptions. Binaries: nothing has been pushed yet; finding 2 covers the risk.

**Tier:** Tier 2 is right. The generator and its tests have no safety role. The exposure risk sits
in the push gate, not in the code.

1. **Critical: the scratch files are now inside the repo.** `DECISIONS.md`, `DESIGN.md` and
   `docs/superpowers/plans/2026-12-13-bunny-holder.md` were not there at the first `git status`;
   they appeared during this review. `DECISIONS.md:34` names the trademarked character, which breaks
   plan line 47. `DESIGN.md:3` calls the model "a printable copy of the bunny holder in Dan's photo",
   and the scratch plan's line 133 says to tune proportions against the photo; both contradict "an
   original design" (Q&A, decided without Dan 6). There is no denylist, so nothing would stop these
   files from being committed. They also break `make test`:
   `tests/test_site.py::test_every_real_doc_is_listed_on_the_design_page` now fails, which blocks
   Steps 2 and 6. Fix: Dan moves all three files back out of the repo (AGENTS.md:51 says untracked
   files are not touched without Dan). Never make the test pass by adding the scratch plan to
   `design.qmd`. Tell Dan whether the photo tuning actually happened, since it bears on his likeness
   call.
2. **Important: two push rules conflict.** AGENTS.md:66 and :171–172 say that under the standing OK,
   asked when the plan is approved, "every commit is pushed"; AGENTS.md:12–15 says a standing OK also
   drops the request that names each binary file. Plan lines 49–50 say nothing is pushed before
   Dan's look and his likeness call, but plan lines 5–6 say AGENTS.md outranks the plan. So a
   standing OK given at approval would push Step 7's STLs and PNGs before the likeness call. Fix:
   when the plan is approved, ask the likeness question first, or scope the standing OK to exclude
   Phase 3. Record this in the Q&A, and add a "do not push" line to Steps 7 and 8.
3. **Important: the open item is narrower than the plan, and one of its options doesn't exist.**
   Spec lines 319–320 say "before Phase 3's models are pushed", but the committed docs (70e7c20)
   already describe the likeness, and that the design comes from someone else's paid print; if Dan
   keeps the bunny out, removing that commit means a reset, which AGENTS.md:131 never allows. The
   option "keep them out of the public gallery" has no mechanism: `gallery.py:29` has no hidden
   status, and in a public repo any pushed model is public anyway. Spec line 147 ("both on the live
   gallery") and plan line 684 (step 9) assume publishing. Fix: change the spec to "before anything
   on phase-3 is pushed", give the options as publish / change the face / keep the models off
   GitHub, and make "Done when" depend on Dan's call.
4. **Important (wrong doc): the SolidCraft version is wrong.** Both `build.json` files record
   `solidcraft-cli 0.63.0`, and the `.sc` files are `solidcraft/90`; the earlier models are 0.30.1
   and `/48`. Plan line 24, Q&A line 25, README:41 and spec:71 all say 0.30.1. Fix: record 0.63.0 in
   those lines, or ask Dan.

Verdict: the code is clean on every security item. Phase 3 shouldn't start building until Dan
removes the scratch files (1) and the push and likeness gate is fixed (2, 3).

## Simplicity

Each claim checked against the files. The 18 bunny tests pass, and the plan's listings match
`scripts/bunny.py` and the test file byte for byte.

1. **Important: leftover scratch files break `make check`.** Three untracked files are in no plan's
   Files list: `docs/superpowers/plans/2026-12-13-bunny-holder.md`, `DESIGN.md` and `DECISIONS.md`.
   Line 17 of the scratch plan names `DESIGN.md` as its spec. That plan is not on the Design page,
   so `tests/test_site.py:58-66` fails, which means Step 6 will fail too. The phase-3 plan header
   says these files were folded in, so the root files also duplicate the spec and the Q&A page. Fix:
   remove all three. They are untracked, so Dan decides (AGENTS.md:51).
2. **Important: the arm sizes are not parameters.** `bunny.py:148-157` uses five literal numbers
   that must agree with each other: 13.68 is the length of the vector (9.5, -4, -9), 8.1 = 9.5 −
   1.4, −10 = −6 − 4, and −3 = 6 − 9. Change one and the tip sphere comes off the arm. The only test
   is a 100-110 mm span check. The literal `1.5 mm` gap inside `back_y` (line 87) has the same
   problem. This makes the claim "Every size is a parameter" untrue (docstring lines 11-12, plan
   line 20). Fix: add parameters for the arm's lean (or at least derive all four numbers in Python
   from one tuple), and add a `loop_gap` parameter.
3. **Minor: the face is built more times than it needs to be.** Each inlay gets its own skin
   (`skin()`, lines 226-233), so the head's ellipsoid is built 4 times and the inner core 3 times:
   21 of the face's 34 commands. Simpler: build one skin and intersect each tool against it with
   `keep_tools`, letting the last intersect use up the skin (check that `keep_tools` works for
   intersect as for the cut at line 270); or make Eye L by mirroring Eye R across YZ with
   `solid.mirror` and `body.rename`. The comment at lines 237-239 describes an intersect splitting
   pieces apart, which this code never does; reword it.
4. **Minor:** `ellipsoid()` changes behaviour depending on the string value of its argument (`if
   radius == "head_r"`, line 95). Passing an `inset` argument instead would be clearer.
5. **Minor: some tests restate the code.** Test lines 51-52 and 67 repeat the parameter formulas
   word for word, so they test SolidCraft's arithmetic, not the design, and run 4 times because
   `ball_d` is parametrized at lines 45-46. The two "sunk ≥ 2 mm" checks copy the `loop_z` and
   `back_y` formulas (lines 102-104 and 113-114) and boil down to `loop_R + loop_r − loop_up ≥ 2` and
   `2·loop_r − 1.5 ≥ 2`, both 2.5. Fix: assert those two lines directly, and parametrize only the rim
   check.
6. **Minor: the two `model.yml` files share 30 of 33 lines.** That is fine, since the pipeline reads
   one file per folder. What is missing is a test tying the notes' numbers (0.7, 0.5, 0.3, 0.8 and 6
   mm) to the parameters, as `tests/test_rail_feet.py:67-73` does for the rail feet.
7. **Minor:** the `P`/`save`/main-loop code is duplicated with `scripts/gauges.py`. Leave it at two
   generators; share it when a third appears.
8. **Minor: some plan text is padding.** The Global Constraints restate the spec's numbers; a
   pointer to the spec would do. The header's history of the scratch folder belongs on the Q&A page.
   The one-off interference script patches `ball_d` by hand; `solidcraft-cli run --param
   ball_d="73 mm"` already does that.
9. **Minor: process size.** One task is the right size. With a single task, though, phase-end step 1
   (the final whole-branch review) reviews the same diff as Task 1's Tier-2 review; letting it cite
   Task 1's review would save a round. That is Dan's call.

**Fine as is:** the two versions sharing one generator through the `EAR_LOOP`/`BACK_LOOP` lists and
the boolean flags; two model folders, since the versions differ in shape, not just in a parameter.

Verdict: the generator and tests are close to minimal. Remove the stray scratch docs so `make
check` passes and turn the arm numbers into parameters before closing; the rest is optional
tidying.

## Decisions

Each claim was checked against the code before acting: the CLI's version (`solidcraft-cli
--version` prints 0.63.0), the centre of mass from eval.json, the rim's arc in the STL, and the
scratch copies against their originals in the session's folder. The reports' commit counted 17
minor findings; there are 14. "Fixed" means fixed in the phase start commit (docs) or in Task 1's
build, whose listing the phase start commit rewrites.

| Finding | Severity | Decision |
|---|---|---|
| Security 1, simplicity 1: the scratch folder's copies in the repo | Critical | Dan: removed (Q&A 6); he was told the scratch design's proportions were picked by eye from his photo (Q&A 8) |
| Goal fit 1, reliability 1: B's loop below the centre of mass | Important | Dan: the loop on the back of the head (Q&A 7); a test holds each loop above the centre of mass |
| Security 2 and 3: the push gate, and the likeness item's options | Important | Dan: publish as it is (Q&A 8); no standing push OK is asked, so each push waits for his look at its binary files by name; the spec's open item is settled |
| Goal fit 4, reliability 5, security 4: the CLI's version | Important | fixed: 0.63.0 in the README, the spec, the plan and the Q&A (decided without Dan 7) |
| Goal fit 2: `clearance` read by the gallery as a printer fit | Important | fixed: renamed `ball_gap` (decided without Dan 8) |
| Reliability 3 and 4: the rattle, and the first layer's squash | Important | fixed: `ball_gap` 0.15, `grip` 6.5, 0.5 mm bevels on the rim, the socket and the peg; a test bounds the drop at 1.5 mm (decided without Dan 8) |
| Reliability 2, goal fit 8: the rim a C-clip | Important | fixed: a closed hoop under a smaller window; a test holds it all the way round (decided without Dan 9) |
| Goal fit 3, reliability 7: the slicer's routes | Important | fixed: one-colour and AMS routes in the notes (decided without Dan 11) |
| Goal fit 5, reliability 8: tests on the parameters, not the build | Important | fixed: the fit tests read the built STLs at both sizes; the interference check is `uv run scripts/bunny.py . --check` (decided without Dan 12) |
| Simplicity 2, reliability 6: the arms' typed-in numbers, their tips above the plate | Important | fixed: the arm's lean as parameters, its length worked out by SolidCraft, the tips cut flat on the plate; `loop_gap` a parameter (decided without Dan 10) |
| Goal fit 6: the inlays' cut from the head untested | Minor | fixed: the head's cylinder faces (the socket and both eyes) |
| Goal fit 7: supports, the brim, the loop's hole | Minor | fixed in both `model.yml` files |
| Reliability 9: `.git/` in a worktree; the generator and the designs drifting apart | Minor | fixed for `scripts/bunny.py` (`git rev-parse --git-dir`) with a test comparing its parameters with each saved design's; `scripts/gauges.py`'s same flaw goes on the phase-end list |
| Simplicity 3 and 4: four skins; `ellipsoid()` keyed on a string | Minor | fixed: one skin, an `inset` argument |
| Simplicity 5 and 6: tests restating the code; the notes' numbers untested | Minor | fixed: direct checks, the rim's parametrized on the STLs only, and a test reading the notes' numbers from the build |
| Simplicity 7: the generators' shared helpers | Minor | kept, as the reviewer advised, until a third generator |
| Simplicity 8: the plan's padding | Minor | fixed: the constraints point at the spec; the check takes `ball_d` by `parameters.change`, as `make models` does |
| Simplicity 9: the phase end's review repeats Task 1's | Minor | Ruling: it runs as `AGENTS.md` says, from `main`'s merge base; with one task it costs one round |
