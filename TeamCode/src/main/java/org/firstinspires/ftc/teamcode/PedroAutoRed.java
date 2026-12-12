package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "PedroAutoRed", group = "Autonomous")
public class PedroAutoRed extends AutoFunctionsLinear {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

//    private final Pose start = poseFactory.of(133.20374370292015, 31.52300685872812 , 180);
//    private final Pose path1 = poseFactory.of(127.94, 7.62, 140);
//    private final Pose path2 = poseFactory.of(103.2, 25.75, 90);
//    private final Pose path3 = poseFactory.of(111.95, 120.14, 220);
//    private final Pose path4 = poseFactory.of(124.25, 125.34, 220);
//    private final Pose path5 = poseFactory.of(120.87, 102.78, 220);

    private final Pose start = poseFactory.of(138.2037, 118.136, 180);
    private final Pose path1 = poseFactory.of(122.5883, 123.8193, 225);

    private final Pose path2 = poseFactory.of(122.9643, 18.1254, 155);


    private final Pose path3 = poseFactory.of(132.72, 45, 180);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
      //          waitForAprilTag(),
                doShoot2(),
                follow(follower,path4())
        );
    }

    public Command autoRoutinePark() throws InterruptedException{
        telemetry.addData("LLD", LLD);
        telemetry.addLine("in park routine");

        if (LLD) {
            telemetry.addData("something", true);
            telemetry.update();

            return sequential(
                    doShoot2(),
                    follow(follower, path4())


            );
        }
        else {
            return sequential(
                    follow(follower, path2()),
                    doShoot2(),
                    follow(follower, path3())
            );
        }
    }

    private Command doShoot2() {
        return Command.build().setExecute(this::shoot2).setDone(()->shoot2Done);
    }


//    private Command waitForAprilTag(){
//        return Command.build().setExecute(this::autoLimeLightWait).setDone(()->limelightDone&&LLD);
//    }

    @Override
    public void runOpMode() throws InterruptedException {
        super.runOpMode();

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        intakeHold.setPosition(0);
        schedule(autoRoutine());
        boolean finished = false;
        while (opModeIsActive()) {
            Scheduler.execute();
            follower.update();

//            telemetry.addData("x", follower.pose().x());
//            telemetry.addData("y", follower.pose().y());
//            telemetry.addData("heading", follower.pose().heading());
//            telemetry.addData("LLD", LLD);
//            if (follower.currentPath() != null) {
//                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
//                telemetry.addData("Path number", follower.pathIndex());
//            }

//            if(!follower.isBusy() && !finished){
//                schedule(autoRoutinePark());
//                finished = true;
//            }
        }

    }

    public Path path1(){return line(start, path1).linear(start, path1);}
    public Path path2(){
        return line(path1, path2).linear(path1,path2);
    }
    public Path path3(){
        return line(path2, path3).linear(path2,path3);
    }
    public Path path4(){return line(path1,path3).linear(path1,path3);}
    //    public Path path1reverse(){
//        return line(path1,start).linear(path1,start);
//    }
//    public Path path2reverse(){
//        return line(path2,path1).linear(path2,path1);
//    }
    public Path path3reverse(){
        return line(path3,start).linear(path3,start);
    }
//    public Path reverse(){
//        return line(path4,path5).linear(path4,path5);
//    }
//    public Path reverse2(){
//        return line(path5,path6).linear(path5,path6);
//    }



}
