package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.Disabled
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp

/**
 * TeleOp written in Kotlin. It only prints telemetry. It does not use motors,
 * servos, or sensors, so the robot configuration can be empty.
 *
 * The FTC SDK is Java. Kotlin uses those Java classes as they are.
 * [LinearOpMode], [TeleOp], [Disabled], `telemetry`, and `gamepad1` are all
 * Java. Extending a Java class uses `:`, and a Java annotation sits on the
 * class the same way it would in Java. No wrapper library is required.
 *
 * [Disabled] keeps "Kotlin Hello" off the Driver Station list. Delete that
 * line when you want to select and run it.
 */
@TeleOp(name = "Kotlin Hello", group = "Linear OpMode")
@Disabled
class KotlinHelloOpMode : LinearOpMode() {

    /**
     * The robot controller calls this when the driver picks this OpMode and
     * presses INIT. A LinearOpMode does its whole job inside this one method,
     * in three steps:
     *
     * 1. Init — the lines before [waitForStart].
     * 2. Wait — [waitForStart] does not return until the driver presses start.
     * 3. Loop — `while (opModeIsActive())` runs until the driver presses STOP.
     *
     * The Java method declares `throws InterruptedException`. Kotlin does not
     * make you repeat checked exceptions from Java, so `override fun` has no
     * `throws` clause.
     */
    override fun runOpMode() {
        // INIT. Runs once, when the driver presses INIT.
        // addData only stores a line. The Driver Station does not see it yet.
        telemetry.addData("Status", "Initialized")
        // update() sends every stored line to the Driver Station.
        // Skip it, and the screen stays blank.
        telemetry.update()

        // WAIT. The program holds here until the driver presses the start button.
        // Nothing below this line runs during init.
        waitForStart()

        // Counts loop passes so the Driver Station shows that the program is alive.
        var loops = 0

        // LOOP. opModeIsActive() stays true only while this OpMode should keep
        // running. The SDK sets it to false when the driver presses STOP, and
        // when the match clock runs out.
        // Check opModeIsActive() in the loop condition. while (true) would
        // ignore STOP, so the controller could not end the program when the
        // driver asked.
        while (opModeIsActive()) {
            loops += 1

            // gamepad1 is the Java Gamepad object for driver 1. left_stick_x
            // and left_stick_y are public fields on that class. Kotlin reads a
            // Java field directly. Each stick is about -1.0 to 1.0, and 0 at rest.
            telemetry.addData("Status", "Running")
            telemetry.addData("Loops", loops)
            telemetry.addData("Left stick X", gamepad1.left_stick_x)
            telemetry.addData("Left stick Y", gamepad1.left_stick_y)
            // Send the four lines above. addData alone does not refresh the screen.
            telemetry.update()

            // Wait 50 ms so the counter climbs slowly enough to read.
            // sleep() is a Java method on LinearOpMode. It only calls
            // Thread.sleep. When the driver presses STOP, the SDK interrupts
            // this thread, and sleep() returns early because of that interrupt.
            // sleep() does not check opModeIsActive(). The loop ends on the
            // next test of while (opModeIsActive()), which is now false.
            sleep(50)
        }
    }
}
