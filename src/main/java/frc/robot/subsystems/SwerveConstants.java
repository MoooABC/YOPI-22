package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import swervelib.parser.PIDFConfig;

public interface SwerveConstants {
    double TURN_RAMP_RATE = 0.0;
    double DRIVE_RAMP_RATE = 0.0;

    boolean DRIVE_MOTOR_INVERTED = false;
    boolean TURN_MOTOR_INVERTED = false;
    boolean CAN_CODER_INVERTED = false;

    double FRONT_LEFT_CAN_OFFSET = 0.0;
    double FRONT_RIGHT_CAN_OFFSET = 0.0;
    double BACK_LEFT_CAN_OFFSET = 0.0;
    double BACK_RIGHT_CAN_OFFSET = 0.0;

    PIDFConfig DRIVE_PID = new PIDFConfig(0, 0, 0, 0);
    PIDFConfig TURN_PID = new PIDFConfig(0, 0, 0, 0);

    Pose2d STARTING_POSE = new Pose2d(0, 0, Rotation2d.kZero);
}