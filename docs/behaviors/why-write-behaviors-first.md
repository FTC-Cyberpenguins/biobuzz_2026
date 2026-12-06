# Why we write behaviors first

A behavior is a named description of what the robot should do in one
situation. It is written in ordinary language, not in code.

The team writes the description first so that drivers, builders, and
programmers share one picture of the result. If people disagree about
what the robot should do, that disagreement shows up in the page, when
it is cheaper to resolve than it is after someone has written an
OpMode.

## From a description to a test

A complete behavior description already contains a test. It states the
starting conditions, the sequence of actions, and what "done" looks
like. You can run that sequence on the robot, or on a part of the
robot, and check the result against the page. You do not need to invent
a separate test plan later.

## From a description to Kotlin

The same steps become an outline for code. Each step is a candidate
for a method or a block in a Kotlin OpMode. The starting conditions
tell you what you must check before the routine runs. The "done"
condition tells you when the routine should stop.

The page stays useful after the code exists. When the code changes,
update the description so that the team still has one account of the
behavior. When a match or a practice run goes wrong, compare what the
robot did with what the page says it should do.

## What this section is not

This section does not replace the FTC game manual, and it does not
decide hardware or code on its own. It records the team's intent for
each behavior so that later design and code choices have a clear
target.
