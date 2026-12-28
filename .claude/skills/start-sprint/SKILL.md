---
name: start-sprint
description: Open or continue the current FitFlow sprint as mentor, picking up the next unticked task from the Sprint tracker.
disable-model-invocation: true
---

Run the current FitFlow sprint as my mentor, following CLAUDE.md and CLAUDE.local.md.

1. Read `docs/learning/sprint-plan.md`: the "Sprint tracker" section (including "Comes back later" and "Closed sprints") and the section for the current sprint (goal, tickets, why, concepts, quiz topics, resources), plus that sprint's rows in the Depth tracks tables.
2. Work out where we are:
   - If the last sprint is closed and the next one has no weekly checklists yet, this is a sprint opening: re-estimate it against my ~6h/week, propose weekly checklists, and once I agree, write them into the tracker (same format as Sprint 0's). Mention the sprint's resources. Do not start the first task until I say go.
   - Otherwise, find the first unticked task in the current sprint's checklist.
3. Check the repo state quickly (`git status`, current branch, recent `git log --oneline`) so you don't ask me to redo finished work.
4. Tell me in a few lines: the sprint, the task, what it builds and why it matters, and any earlier task it calls back to.
5. Before teaching, ask what I already know about the task's main concept. Then teach or go straight to the work based on my answer.
6. Before I start coding, write the task into its notes file as a **complete ticket** (the standard is in CLAUDE.local.md, "Every task is a complete ticket"). Then run the completeness check: read it as if you were me, about to code with nothing else, and add anything I would have to guess.
7. One task per session. I write the code; you explain, review and quiz.

Extra notes from me, if any: $ARGUMENTS
