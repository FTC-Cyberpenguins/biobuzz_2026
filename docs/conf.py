"""Sphinx configuration for the BIOBUZZ 2026 team documentation."""

project = "BIOBUZZ 2026"
author = "FTC Cyberpenguins"
copyright = "2026, FTC Cyberpenguins"

extensions = [
    "myst_parser",
    "sphinxcontrib.mermaid",
]

source_suffix = {
    ".md": "markdown",
}

exclude_patterns = [
    "_build",
    "Thumbs.db",
    ".DS_Store",
]

myst_enable_extensions = [
    "colon_fence",
]
myst_heading_anchors = 3

# Pin the Mermaid JS release loaded in the HTML pages.
mermaid_version = "11.17.2"

html_theme = "furo"
html_title = "BIOBUZZ 2026 documentation"
html_theme_options = {
    "source_repository": "https://github.com/FTC-Cyberpenguins/biobuzz_2026",
    "source_branch": "main",
    "source_directory": "docs/",
}
