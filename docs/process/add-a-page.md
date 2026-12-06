# Add a documentation page

Add or edit a Markdown page on a branch, then open a pull request
against `main` so the team can review the rendered docs.

For a robot behavior, also follow
[Write a behavior description](../behaviors/write-a-behavior-description.md).

## Create the change

1. Update your local copy of `main` so you start from the latest
   team docs.
2. Create a branch with a short name, such as
   `docs/drive-forward-and-stop`.
3. Add or edit a Markdown file under `docs/`. For a new behavior,
   copy `docs/behaviors/template.md` to a new file in
   `docs/behaviors/`.
4. Build the site locally and confirm that the build exits with no
   warnings. See [Build the docs locally](build-the-docs-locally.md).
5. Commit your changes and push the branch to GitHub.

You can do these steps with `git` at the command line, or with the
Git tools in Android Studio or GitHub.

## Open a pull request

1. Open a pull request from your branch into `main`.
2. Wait for the Docs workflow to finish on the pull request.
3. Download the `docs-site` artifact from the workflow run to review
   the built HTML, including your new page.
4. Request a review from a teammate or a mentor.
5. Merge the pull request after the review is complete and the Docs
   workflow has succeeded.

A merge to `main` publishes the site to
[https://ftc-cyberpenguins.github.io/biobuzz_2026/](https://ftc-cyberpenguins.github.io/biobuzz_2026/).
