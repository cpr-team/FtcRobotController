package org.firstinspires.ftc.teamcode;
import java.util.ArrayList;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
public abstract class AutoFunctionsLinear extends LinearOpMode {
    protected DcMotor back_left;
    protected DcMotor back_right;
    protected DcMotor front_left;
    protected DcMotor front_right;
    protected Map<Integer, Integer> patterns;
    protected DcMotor intake;
    protected DcMotorEx intake2;
    protected DcMotorEx shooter;

    protected DcMotorEx shooter2;
    protected boolean LLD;

    protected boolean shoot2Done = false;
    protected boolean assistedaimDone = false;
    protected boolean limelightDone = false;

    protected Servo intakeHold;

    protected Servo ShooterSize;
    protected Limelight3A limelight;

    ArrayList<Integer> aprilTags = new ArrayList<>();


    @Override
    public void runOpMode() throws InterruptedException {
        //setPattern();

        patterns = new HashMap<>();
        patterns.put(21, 2);
        patterns.put(22, 0);
        patterns.put(23, 1);

        aprilTags.add(30);
        aprilTags.add(31);
        aprilTags.add(32);
        aprilTags.add(33);
        aprilTags.add(34);
        aprilTags.add(35);
        aprilTags.add(36);
        aprilTags.add(37);

        telemetry.setDisplayFormat(Telemetry.DisplayFormat.MONOSPACE);
        limelight = hardwareMap.get(Limelight3A.class, "limeLight");
        limelight.pipelineSwitch(0);
        limelight.start();
        back_left = hardwareMap.get(DcMotor.class, "back_left_motor") ;
        back_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        back_right = hardwareMap.get(DcMotor.class, "back_right_motor") ;
        back_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        front_left = hardwareMap.get(DcMotor.class, "front_left_motor") ;
        front_left.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        front_left.setDirection(DcMotorSimple.Direction.REVERSE);

        front_right = hardwareMap.get(DcMotor.class, "front_right_motor") ;
        front_right.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        front_right.setDirection(DcMotor.Direction.REVERSE);

        intake = hardwareMap.get(DcMotor.class, "intake") ;
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake2 = hardwareMap.get(DcMotorEx.class, "intake2");
        intake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        shooter = hardwareMap.get(DcMotorEx.class, "shooter") ;
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        shooter2 = hardwareMap.get(DcMotorEx.class, "shooter2") ;
        shooter2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        intakeHold = hardwareMap.get(Servo.class, "intakeHold");
        ShooterSize = hardwareMap.get(Servo.class, "ShooterSize");
    }
    public int getId(){
        LLResult result = limelight.getLatestResult();
        List<LLResultTypes.FiducialResult> AprilTag = result.getFiducialResults();


        if (!AprilTag.isEmpty()) {

            return AprilTag.get(0).getFiducialId();

        }

        return 0;
    }

    protected void drive(float back_left_power, float back_right_power, float front_left_power, float front_right_power) {
        back_left.setPower(back_left_power);
        back_right.setPower(back_right_power);
        front_left.setPower(front_left_power);
        front_right.setPower(front_right_power);
    }
    protected void startIntake() {
        intake.setPower(-1);


    }

    protected void stopIntake() {
        intake.setPower(0);

    }

    protected void reverseIntake() {
        intake.setPower(-1);
        intake2.setPower(1);
    }
    protected void assistedShoot() throws InterruptedException {
        //kill();
       LLResult result = limelight.getLatestResult();
       if(result.getTx() == 0){
           return;
       }

       if(patterns.containsKey(getId())){
           return;
       }
        telemetry.addData("tx", result.getTx() );
        telemetry.update();
       while(Math.abs(result.getTx()) > 5  ) {



        if(result.getTx() > 0){
            drive(0.2f,-0.2f,0.2f,-0.2f);


       }
        else{
            drive(-0.2f,0.2f,-0.2f,0.2f);


        }
        result = limelight.getLatestResult();

       }
        drive(0,0,0,0);

    }

    protected void autoLimeLightWait() {

        LLResult result = limelight.getLatestResult();

        if (result.isValid()) {
            // Access fiducial results
            while (!LLD) {
                List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
                for (LLResultTypes.FiducialResult fr : fiducialResults) {
                    double x = result.getTx();
                    int fr_id = fr.getFiducialId();

                    if (fr_id > 38 && fr_id < 46) {
                        LLD = true;
                    }
                }
            }
        }

        limelightDone = true;
    }
    protected void autoLimeLightTestBlue() {
        //kill();
        LLResult result = limelight.getLatestResult();

        if (result.isValid()) {
            // Access fiducial results
            List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
            for (LLResultTypes.FiducialResult fr : fiducialResults) {
                double x = result.getTx();
                int fr_id = fr.getFiducialId();
                if (fr_id > 38 && fr_id < 46) {
                    LLD = true;
                }
            }
        }
        limelightDone = true;
    }
    protected void autoLimeLightTestRed() {
        //kill();
        LLResult result = limelight.getLatestResult();

        if (result.isValid()) {
            // Access fiducial results
            List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
            for (LLResultTypes.FiducialResult fr : fiducialResults) {
                double x = result.getTx();
                int fr_id = fr.getFiducialId();
                telemetry.addData("Tx", x);
                telemetry.addData("Tag", fr_id);
                if(fr_id > 30 && fr_id < 37){
                    LLD = true;
                }
            }
        }

        telemetry.addLine("ending limelight");
        telemetry.update();

        limelightDone = true;
    }

    protected void shoot2() {
        try {
            telemetry.addData("In Do Shoot", true);
            telemetry.update();
            front_left.setPower(0);
            front_right.setPower(0);
            back_left.setPower(0);
            back_right.setPower(0);
            shooter.setVelocity(1500);

            while (shooter.getVelocity() < 1450) {
                telemetry.addData("In Do Shoot", true);
                telemetry.update();
            }

            intake.setPower(1);
            intake2.setPower(-1);

            Thread.sleep(4000);
            shooter.setVelocity(0);
            intake.setPower(0);
            intake2.setPower(0);
            shoot2Done = true;
        }
        catch(Exception e) {
            telemetry.addLine("Exception");
            telemetry.update();
        }
    }
    protected void AssistedAim() {
        LLResult result = limelight.getLatestResult();
        if(result.getTy() == 0){
            return;
        }
    while(Math.abs(result.getTy()) > 3   ) {


        if (result.getTy() > 0) {
            drive(-0.2f, 0.2f, -0.2f, 0.2f);


        } else {
            drive(0.2f, -0.2f, 0.2f, -0.2f);


        }
        result = limelight.getLatestResult();
    }
    assistedaimDone = true;
    }}