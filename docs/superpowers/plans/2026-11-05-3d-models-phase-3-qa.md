# 3d-models Phase 3: questions and answers

Questions that came up in Phase 3, each with Dan's answer in his words. Phase 2's are on
[Phase 2's Q&A page](2026-11-05-3d-models-phase-2-qa.md), kickoff's on the
[kickoff Q&A page](../specs/2026-11-05-3d-models-qa.md).

## The bunny ball holder (2026-12-13)

Dan shared a photo of someone else's print, a round white bunny that holds a neon-green pickleball
in its body, and asked, in his words: "i'm looking for this 3d file for a pickelball holder". The
nearest match found was a paid listing on another site, which couldn't be opened past its bot
check. He then asked for a design of his own: "you have an mcp to cadcraft, can you design a 3d
print model?" It was worked out in a scratch folder (a short design, its decisions and a four-task
plan), until he asked: "let's move this model and proccess into my
https://github.com/chendaniely/3d-models repo". This page, the spec's Phase 3 rows and Phase 3's
plan carry that work here; the photo stays out of the repo, since the print in it isn't his.

The batch, as it was asked: (1) how the holder attaches; (2) which balls it grips. Questions 3 to 5
are Dan's instructions, recorded as answers.

| # | Question | Answer | Dan's reason, in his words |
|---|---|---|---|
| 1 | Scenario: Dan is heading to the court with the holder on his bag. How should it attach? | Both: version A with a loop between the ears (behind them, seen from the front), so it hangs upright with the ball underneath, and version B with a loop on the back of the body, so it hangs flat against the bag. Not chosen: a loop between the ears alone (the recommended option), a loop on the back alone, or no loop | "let's build A and B" |
| 2 | Scenario: Dan snaps a ball into the holder and walks to the court with it bouncing on his bag. Which balls should it grip firmly? | Not answered: Dan sent his next message instead. Decided without Dan 1, below | none given |
| 3 | Dan's instruction, after CADCraft turned out to draw in 2D only and its CLI wasn't installed: which tool builds it? | SolidCraft, through `solidcraft-cli`, as every model here is (0.63.0, as installed: decided without Dan 7); its MCP server stays unregistered for now | "Yes, use the CLI" |
| 4 | Dan's instruction: how the plan runs | Inline, in the session (superpowers:executing-plans), with one fresh review of the whole branch at the end | "Native, build it here" |
| 5 | Dan's instruction: where the work lives | This repo, as Phase 3, by its rules (`AGENTS.md`) | "let's move this model and proccess into my https://github.com/chendaniely/3d-models repo" |

## The phase-start council (2026-12-13)

The [phase-start council](2026-11-05-3d-models-phase-3-start-council.md) found three things only Dan
could decide. The batch: (6) the scratch folder's files, copied into the repo when the session
moved; (7) where version B's loop goes, since low on the shell it hangs head-down; (8) the bunny's
likeness, before anything on `phase-3` is pushed.

| # | Question | Answer | Dan's reason, in his words |
|---|---|---|---|
| 6 | Scenario: when the session moved into this repo, the app copied the scratch folder's `DESIGN.md`, `DECISIONS.md` and scratch plan in as untracked files; identical originals stay in the session's folder, one names the character, and they make `make check` fail. What does Dan expect? | Remove the three copies from the repo; the originals stay in the session's folder, and their content already lives on this page, in the spec and in the plan. Not chosen: moving them to a folder outside the repo, or leaving them untracked | none given: he chose the recommended option |
| 7 | Scenario: version B hangs from its loop on Dan's bag strap. The head weighs about three times the body (111 g against 38 g printed solid), so with the loop low on the back of the shell (10 mm up, the holder's centre of mass about 47 mm up with a ball in it) it swings head-down. What does Dan expect? | B's loop moves up to the back of the head, above the centre of mass: the shell rests against the bag and the bunny hangs upright, face out; a test holds each loop above the centre of mass. This changes answer 1's "a loop on the back of the body" to the back of the head. Not chosen: keeping the loop low and saying it hangs head-down, or dropping version B | none given: he chose the recommended option |
| 8 | Scenario: the bunny's round head, upright ears, dot eyes and X mouth look like a well-known children's character, and the repo and its gallery are public. What does Dan expect before anything on `phase-3` is pushed? (Told first: the scratch design's proportions were picked by eye from his photo; nothing was traced or measured from the print, and no file of it is used.) | Publish as it is: the X mouth stays, and both versions go to the public repo and gallery, still after his look at each binary file by name. Not chosen: a small smile in place of the X (the recommended option), or keeping `phase-3` off GitHub | none given |

## The phase end's Later rows (2026-12-14)

The phase end offers Dan each Later row Phase 3 added: plan it, keep it optional, or drop it. The
batch: (9) S43, his print; (10) S44, the generators' shared helper; (11) S45, a picture's view and a
size's label.

| # | Question | Answer | Dan's reason, in his words |
|---|---|---|---|
| 9 | Scenario: both bunny designs are ready, and S43 (Dan prints one, its rim first to try the snap, then pushes his own balls in) sits in Later. What does Dan expect? | Keep it optional: it stays in Later; Dan prints when he likes and says how it went, and the model's status then turns `printed`. Not chosen: a Phase 4 with a [Dan] task, or dropping it | none given: he chose the recommended option |
| 10 | Scenario: Dan asks for the next generated model. S44 would first give the generators one shared helper, one `make` target that writes and saves every generated design, and one overlap-check target. What does Dan expect? | Keep it optional: it stays in Later and is done as the first step of the next generated model, built against what that model needs. Not chosen: a small Phase 4 for it now, or dropping it | none given: he chose the recommended option |
| 11 | Scenario: a visitor browses the Models page; the two bunny cards look alike apart from their titles, and the 73 mm download says only "for 73 mm". S45 would let a `model.yml` pick its picture's view (from behind) and label a size ("for an indoor ball"). What does Dan expect? | Keep it optional: it stays in Later, and the titles and notes tell the versions and sizes apart for now. Not chosen: a small Phase 4 for it now, or dropping it | none given: he chose the recommended option |

## The push (2026-12-14)

| # | Question | Answer | Dan's reason, in his words |
|---|---|---|---|
| 12 | Scenario: `phase-3` is ready; pushing it publishes six binary files, `bunny-ball-holder-ear-loop.stl`, `bunny-ball-holder-ear-loop-73mm.stl`, `bunny-ball-holder-ear-loop.png`, `bunny-ball-holder-back-loop.stl`, `bunny-ball-holder-back-loop-73mm.stl` and `bunny-ball-holder-back-loop.png` (19.4 MB); the commits show a -0500 time zone (main's are -0700), and the Phase 3 docs say the design began from a photo of someone else's print. Dan was shown both pictures. What does Dan expect? | OK, all six by name: push `phase-3`, open the PR, and merge it once CI is green, then check the live gallery pages. Not chosen: leaving the merge to Dan, or not pushing yet | none given: he chose the recommended option |

## Decided without Dan

The mode is fully vibed, so each call below is the agent's, made on the evidence named, for Dan to
overrule.

1. **The ball fit** (question 2 unanswered): the holder is saved for a 74 mm outdoor ball, like the
   one in Dan's photo, and lists a 73 mm size for an indoor ball; `ball_d` changes both. If wrong:
   a ball of another size rattles or won't go in, until `ball_d` is changed and exported again.
2. **Two models, one per version:** `bunny-ball-holder-ear-loop` and
   `bunny-ball-holder-back-loop`, since a model here is one design in one folder
   (`scripts/models.py`). One generator, `scripts/bunny.py`, writes both designs' command scripts,
   as `scripts/gauges.py` does the gauges' (Phase 2, decided without Dan 6). If wrong: two pages
   where one would do.
3. **Two printed parts and a peg:** the head prints on its flat bottom and glues onto a peg on the
   body's neck, so neither part needs printing upside down. If wrong: a glued joint where one print
   would have held.
4. **The face sunk 0.8 mm,** for a paint pen, with the three inlays as bodies for a second colour
   on an AMS. If wrong: recesses too shallow to see, or a face better embossed.
5. **PETG,** since the shell's rim flexes each time a ball snaps past it. If wrong: PLA would do for
   a holder that rarely changes balls.
6. **An original design, not a copy:** the shapes (a squashed sphere for the head, stretched spheres
   for the ears, a sphere's shell for the body) and every size are this repo's own; no file of the
   photo's print or the paid listing is used. Its likeness to a well-known children's character is
   for Dan to judge before it's published (the spec's *Open items*). Settled: he chose to publish it
   as it is (Q&A 8).
7. **The CLI as installed, 0.63.0:** the bunny's designs are saved by solidcraft-cli 0.63.0 in its
   newer format (`solidcraft/90`), which 0.30.1, the version the earlier models were built with,
   may refuse; the README and the spec say so (the start council). If wrong: someone on 0.30.1
   can't open the bunny's `.sc` until they update.
8. **A fit that can't rattle** (the start council, reliability 3 and 4): `ball_gap` 0.15 mm,
   renamed from `clearance`, which the gallery reads as a dowel's printer fit; `grip` 6.5 mm; a
   0.5 mm bevel on the rim's inner edge, the socket's mouth and the peg's tip, against the first
   layer's squash. The ball drops about 1 mm before it rests on the rim, not 3. If wrong: a ball
   too tight to go in, until the rim is sanded or `ball_gap` raised; Dan's print decides (S43).
9. **The rim a closed hoop** (reliability 2): the window shrinks to an 18 mm radius, centred 15 mm
   up, so its bottom stays 3.5 mm above the rim. If wrong: less of the ball shows than in Dan's
   photo.
10. **The arms as feet and the face from one skin:** each arm's tip sinks 1 mm below the rim and is
    cut flat, standing on the plate, its lean a set of parameters; the three inlays are cut from
    one skin of the head (the simplicity review). If wrong: arms that look planted, not waving.
11. **Two routes through the slicer** (goal fit 3): one colour, split to objects and delete the
    inlays; an AMS, split to parts, delete the body, and import the STL again for the body. If
    wrong: a slicer whose menus differ needs its own words.
12. **The interference check as a command:** `uv run scripts/bunny.py . --check` (since Task 1's
    review, `make bunny-check`) runs it on both
    saved designs at both sizes, needing SolidCraft as `make models` does; the tests read the built
    STLs, so CI holds the fit without it (goal fit 5).
