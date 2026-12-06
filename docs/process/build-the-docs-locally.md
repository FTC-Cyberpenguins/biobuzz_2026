# Build the docs locally

Build the HTML site on your computer so you can check a new or edited
page before you open a pull request.

You need Python 3.10 or later. Check the version with
`python3 --version` on macOS or Linux, or `py --version` on Windows.

Team documentation lives in `docs/`. The `doc/` folder is part of the
FTC SDK. Do not add team pages there.

The build writes HTML to `_site/` at the root of the repository. It
may also write to `docs/_build/`. Do not commit either folder. Both
are listed in `.gitignore`.

## Create a virtual environment and install dependencies

Run these commands from the root of the repository.

On macOS or Linux:

```bash
python3 -m venv .venv
source .venv/bin/activate
python -m pip install --upgrade pip
python -m pip install -r docs/requirements.txt
```

On Windows, in PowerShell or Command Prompt:

```text
py -3 -m venv .venv
.venv\Scripts\activate
python -m pip install --upgrade pip
python -m pip install -r docs\requirements.txt
```

You only need to create the virtual environment and install the
packages once per machine. The next time, activate `.venv` again and
skip to the build command.

## Build the site

With the virtual environment activated, run:

```bash
sphinx-build -n -W --keep-going -b html docs _site
```

The command must exit with status 0 and print no warnings. If it
reports an error, fix the page or the configuration and run the
command again.

Open `_site/index.html` in a web browser to read the site. After you
add a file under `docs/behaviors/`, confirm that the new page appears
in the Robot behaviors list.
