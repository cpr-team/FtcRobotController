
package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "FlowerAuto", group = "Autonomous")
public class FlowerAuto extends AutoFunctionsLinear {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(131.9975, 116.809, 180);
    private final Pose point1 = poseFactory.of(115, 125.7442, 230);
    private final Pose point2 = poseFactory.of(116.0226, 95, 0);
    private final Pose point3 = poseFactory.of(130.1364, 95, 0);
    private final Pose point5 = poseFactory.of(127, 23, 0);
    private final Pose point6 = poseFactory.of(114, 15.1748, -230);
    private final Pose point7 = poseFactory.of(127.9684, 22.3475, -152.8195);
    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                //assistedaim(),
                follow(follower, path2()),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6()),
                follow(follower, path7())
        );
    }
    private Command assistedaim() {
        return Command.build().setExecute(this::AssistedAim).setDone(() -> assistedaimDone);
    }
    @Override
    public void runOpMode() throws InterruptedException {
        super.runOpMode();

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }


    public Path path1() {
        return Paths.line(start, point1).linear(start, point1);
    }

    public Path path2() {
        return Paths.line(point1, point2).linear(point1, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).linear(point2, point3);
    }

    public Path path4() {
        return Paths.line(point3, point2).linear(point3, point2);
    }

    public Path path5() {
        return Paths.line(point2, point5).linear(point2, point5);
    }

    public Path path6() {
        return Paths.line(point5, point6).linear(point5, point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).reverseTangent();
    }
}
