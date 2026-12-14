# 3d-models Phase 3: retro

Phase 3 ran on `phase-3`, 2026-12-13 to 2026-12-14: the bunny ball holder, a round bunny that holds
a pickleball, in two versions (a keyring loop behind the ears, or on the back of the head), each
with STLs for a 74 mm outdoor ball and a 73 mm indoor one; run inline and fully vibed. It began
outside the repo: Dan asked for a print he'd seen, then for his own design, worked out in a scratch
folder until he asked to move it here (Q&A 5). The plan is
[Phase 3's plan](2026-11-05-3d-models-phase-3.md); its councils are the
[start council](2026-11-05-3d-models-phase-3-start-council.md) and the
[end council](2026-11-05-3d-models-phase-3-end-council.md).

## 1. Departures from the plan

- **The scratch plan's four tasks became one,** since one generator writes every part of both
  versions and `make models` already exports them.
- **The start council reshaped the design** before Task 1 was committed: version B's loop moved
  from the back of the shell to the back of the head, above the centre of mass (Q&A 7); the rim
  became a closed hoop with 0.15 mm round the ball, so it can't rattle; the fits were bevelled
  against the first layer's squash; the arms' tips became feet on the plate; the slicer's routes
  were written out (decided without Dan 7 to 12).
- **Built differently** (Task 1): the review's small fixes after the listing, among them the
  interference check as `make bunny-check`.
- **Rulings:** ranges, not exact numbers, in three tests, so S43 can tune `peg_play`; the STL's
  facet sag in the no-touch test; a fact added to `AGENTS.md`'s command list; two reviews where Q&A
  4 described one; the plan's findings table kept.
- **A slip of the agent's own:** `28481f8` gave `make bunny-check` uv's `--frozen`, which broke it,
  and its message said the check ran as before; the failure was hidden by piping make's output into
  `tail`. `155ed1c` repaired it, and `1eebe3f` removed the cause (the script's inline block).

## 2. Items carried forward

- **Optional (Later), kept so by Dan:** S43, his print, the rim tried first (Q&A 9); S44, the
  generators' shared helper, targets and tests, done first with the next generated model (Q&A 10);
  S45, a picture's view and a size's label (Q&A 11).
- **To Dan, with the push:** the commits' time zone, and the published text about where the design
  came from (the end council, security 1 and 2).

## 3. Metrics per tier

One task, Tier 2. Fix commits: 8 (`c1aa296`; `3713483`, `28481f8`, `155ed1c`, `ce9427e`;
`1eebe3f`, `b5ef976`, `c55ab15`), one of them repairing another.

| Review | Rounds | Critical | Important | Minor |
|---|---|---|---|---|
| Start council (four lenses) | 1 | 1 | 15 | 14 |
| Task 1, Tier 2 (standards, spec) | 1, no re-review | 0 | 0 | 19 |
| Final whole-branch review (standards, spec) | 1, no re-review | 0 | 2 | 15 |
| End council (four lenses) | 1 | 0 | 3 | 22 |

Bugs found later by CI or by use: none yet; the branch hasn't been pushed, so CI hasn't run it, and
nothing is printed. One bug escaped an earlier phase: the gallery showed an angle in radians as
degrees (escaped from Phase 1's gallery work, found by the final review, `3713483`).

**Retuning:** Task 1's standards axis found nothing important or critical, so the next phase runs
Tier 2 with one reviewer under both headings. No next phase is planned; the next plan takes it.

## 4. Starting over

- **Start in the repo.** The scratch folder's copies came in when the session moved, and cost a
  critical finding and a question to Dan (Q&A 6); the scratch plan's numbers had to be re-argued
  against the repo's rules.
- **Read the installed tools' versions first.** The docs said solidcraft-cli 0.30.1; 0.63.0 built
  the designs, in a newer format.
- **Work out the physics before the shapes:** where a hung part's centre of mass sits, how far a
  ball drops in its cavity, and whether a rim is a hoop or a C. The start council found all three.
- **Never pipe a check into `tail` before a commit:** an exit code hidden by a pipe let a broken
  target be committed as working.
