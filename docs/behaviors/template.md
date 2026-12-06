# Behavior description template

Copy this page to a new Markdown file in `docs/behaviors/`. Rename the
file to a short name for the behavior, such as
`drive-forward-and-stop.md`. Replace the placeholder text in every
field.

This page is a template. The sample wording and the diagram below are
examples, not team decisions.

## Name

Short name of the behavior.

## Goal

One or two sentences on what success looks like.

## When it runs

Say Autonomous, TeleOp, or both. If this is a TeleOp behavior, name
the driver (gamepad 1 or gamepad 2) and the button, bumper, or
trigger that starts it.

## Starting conditions

List what must already be true. Include the robot's position, what it
is holding, and any mechanism that must already be in a known state.

## Step-by-step

Numbered steps that say what the robot does, in order.

1. First action.
2. Next action.

## What "done" looks like

Describe a result that someone can see or measure, such as a distance,
a heading, or a mechanism position.

## How we test it

List the setup, the action you trigger, and the measurement or
observation that confirms "done".

## Open questions

List anything the team still needs to decide. If there are no open
questions, write "None".

## State diagram

The following diagram is an **example** for a "drive forward and stop"
behavior. It is a placeholder. Replace the states so that they match
the behavior you are describing, or remove this section if you do not
need a diagram yet.

```{mermaid}
stateDiagram-v2
    [*] --> WaitingToStart
    WaitingToStart --> DrivingForward: OpMode starts
    DrivingForward --> Done: traveled the requested distance
    Done --> [*]
```
