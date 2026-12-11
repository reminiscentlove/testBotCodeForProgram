package org.firstinspires.ftc.teamcode.robotCode.teleOp;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.robotCode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.robotCode.subsystems.FlyWheel;
import org.firstinspires.ftc.teamcode.robotCode.subsystems.AprilTags;


import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.repeat;

@TeleOp
public class BLUE extends OpMode{
    //Variables
    private double polSpeed = 0.7;
    private double necSpeed = 0.7;
    private boolean autoAlign = false;

    //Create follower
    private Follower follower;

    //Motors
    public AprilTags aprilTag;

    @Override
    public void loop() {
        telemetry.update();

        //Auto-alignment
        if (gamepad1.a){
            autoAlign = true;
        } else if (gamepad1.b){
            autoAlign = false;
        }

        //Resets heading when pressed
        if (gamepad1.left_bumper){
            follower.setPose(new Pose(follower.pose().x(), follower.pose().y(), 0));
        }

        //Increments speed of pollen flywheel
        if (gamepad2.dpadUpWasPressed() && !(polSpeed >= 1.0)) {
            polSpeed += 0.1;
        } else if(gamepad2.dpadDownWasPressed() && !(polSpeed <= 0.1)){
            polSpeed -= 0.1;
        }

        //Increments speed of nectar flywheel
        if (gamepad2.dpadRightWasPressed() && !(necSpeed >= 1.0)) {
            necSpeed -= 0.1;
        } else if(gamepad2.dpadLeftWasPressed() && !(necSpeed <= 0)){
            necSpeed += 0.1;
        }

        //resets necSpeed
        if (gamepad2.y){
            necSpeed = 0.7;
        } else if (gamepad2.a){ //resets polSpeed
            polSpeed = 0.7;
        }

        if (!autoAlign || !aprilTag.targetFound) {
//            //PedroPathing drive
//            DrivePowers powers = ManualDrive.fieldCentric( //working now
//                    Math.abs(gamepad1.left_stick_x) > 0.05 ? gamepad1.left_stick_x : 0.0, //made non-negative, then negative again swapped x and y for first two, made non neg again
//                    Math.abs(gamepad1.left_stick_y) > 0.05 ? -gamepad1.left_stick_y : 0.0,
//                    Math.abs(gamepad1.right_stick_x) > 0.05 ? gamepad1.right_stick_x : 0.0,
//                    follower.pose().heading()
//            );
//            ManualDrive.driveOrHold(follower, powers);
        } else {
            aprilTag.calcVals("RED SCORING");
        }

        aprilTag.calcVals("RED SCORING");
        follower.update();

        telemetry.addData("found target", aprilTag.targetFound);
        telemetry.update();

    }

    @Override
    public void init() {
        //Ivy commands reset
        Scheduler.reset();

        //Motor initialization

        //Follower initialization
        follower = Constants.create(hardwareMap);
        PoseFactory p = PoseFactory.degrees();
        Pose startPose = p.of(0, 0, 0);
        follower.setPose(startPose);

        //AprilTags initialization
        aprilTag = new AprilTags(hardwareMap);
        aprilTag.initAprilTag();


        //Runs commands; commented out for now
//        Scheduler.execute();
    }

}
