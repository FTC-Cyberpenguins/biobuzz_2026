# Write a behavior description

Create a new behavior page from the template, fill every field, and
open a pull request so the team can review the description.

If you want the reason this comes before code, see
[Why we write behaviors first](why-write-behaviors-first.md).

## Write the page

1. Choose a short name that states the outcome, such as
   `drive-forward-and-stop`.
2. Copy [Behavior description template](template.md) to a new file in
   `docs/behaviors/`. Name the file after the behavior, in lowercase,
   with hyphens between words, and with a `.md` extension.
3. Fill in the goal, when the behavior runs, and the starting
   conditions. For "when it runs", say Autonomous, TeleOp, or both,
   and name the driver or the button when that applies.
4. Write the step-by-step sequence as a numbered list. Each step says
   what the robot does, not how the code will do it.
5. Write what "done" looks like in a way that someone can see or
   measure.
6. Write how the team will test the behavior. The test should check
   the "done" condition.
7. List open questions, or write that there are none.
8. If the behavior has more than one state, add or edit a Mermaid
   state diagram. The diagram in the template is an example only.
   Replace it so that it matches your steps, or remove it if you do
   not need a diagram yet.
9. Remove any leftover example or placeholder text from the template.
10. Build the docs locally and confirm that the new page appears with
    no warnings. See [Build the docs locally](../process/build-the-docs-locally.md).
11. Open a pull request that adds the page. See
    [Add a documentation page](../process/add-a-page.md).

## Review checklist

Use this list before you open the pull request, and again when you
review someone else's description.

- The name is short and describes the outcome.
- The goal is something you can observe.
- The page says when the behavior runs, including Autonomous or
  TeleOp, and the driver or button when that applies.
- Starting conditions are listed.
- The steps are in order and say what the robot does.
- "Done" is something you can see or measure.
- The test plan checks that "done" condition.
- Open questions are listed, or the page says there are none.
- Example or placeholder text from the template is gone.
- The file is not still named `template.md`.
