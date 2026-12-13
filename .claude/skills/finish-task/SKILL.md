---
name: finish-task
description: Close the current FitFlow task: review, quiz, tick it in the tracker, update the diagram and reading list.
disable-model-invocation: true
---

I think I've finished the current FitFlow task. Close it out as my mentor, following CLAUDE.md and CLAUDE.local.md.

1. Review what I built like a pull request (`git diff main...HEAD`, or the working tree if nothing is committed yet): what's good, what's risky, what a senior dev would change. Check that `./gradlew build` passes, and that tests ship with the change.
2. Quiz me on this task only, interview style. Wait for my answers. Grade them, correct anything weak or wrong, and retest with new wording until I pass.
3. When I pass: tick the task in the Sprint tracker in `docs/learning/sprint-plan.md`.
4. Extend or add this task's Mermaid diagram in `docs/learning/big-picture.md`, with one or two lines under it on the rule to remember.
5. Suggest one book, course or article specific to this task and add it under "Task picks" in `docs/learning/reading-list.md`.
6. If this task was the sprint's interview round: add each passed question with your polished model answer to `docs/learning/interview-rounds.md`, and write the sprint's closing summary under "Closed sprints".
7. Remind me to commit the learning-doc changes and to start a fresh session for the next task.

Notes from me, if any: $ARGUMENTS
