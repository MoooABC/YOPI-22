package frc.robot.subsystems;

import frc.robot.RobotMap;
import swervelib.parser.PIDFConfig;

public class ModulesHolder {
    public static final Module FRONT_LEFT = new Module(
            RobotMap.CAN.SWERVE_FRONT_LEFT_DRIVE_TALON_FX_ID,
            RobotMap.CAN.SWERVE_FRONT_LEFT_TURN_SPARK_MAX_ID,
            RobotMap.CAN.SWERVE_FRONT_LEFT_ABSOLUTE_ENCODER_ID,
            SwerveConstants.FRONT_LEFT_CAN_OFFSET, SwerveConstants.TURN_PID, SwerveConstants.DRIVE_PID,
            SwerveConstants.DRIVE_RAMP_RATE, SwerveConstants.TURN_RAMP_RATE, SwerveConstants.CAN_CODER_INVERTED,
            SwerveConstants.DRIVE_MOTOR_INVERTED, SwerveConstants.TURN_MOTOR_INVERTED, 10.825, 10.825
    );
    public static final Module FRONT_RIGHT = new Module(
            RobotMap.CAN.SWERVE_FRONT_RIGHT_DRIVE_TALON_FX_ID,
            RobotMap.CAN.SWERVE_FRONT_RIGHT_TURN_SPARK_MAX_ID,
            RobotMap.CAN.SWERVE_FRONT_RIGHT_ABSOLUTE_ENCODER_ID,
            SwerveConstants.FRONT_RIGHT_CAN_OFFSET, SwerveConstants.TURN_PID, SwerveConstants.DRIVE_PID,
            SwerveConstants.DRIVE_RAMP_RATE, SwerveConstants.TURN_RAMP_RATE, SwerveConstants.CAN_CODER_INVERTED,
            SwerveConstants.DRIVE_MOTOR_INVERTED, SwerveConstants.TURN_MOTOR_INVERTED, -10.825, 10.825
    );
    public static final Module BACK_LEFT = new Module(
            RobotMap.CAN.SWERVE_BACK_LEFT_DRIVE_TALON_FX_ID,
            RobotMap.CAN.SWERVE_BACK_LEFT_TURN_SPARK_MAX_ID,
            RobotMap.CAN.SWERVE_BACK_LEFT_ABSOLUTE_ENCODER_ID,
            SwerveConstants.BACK_LEFT_CAN_OFFSET, SwerveConstants.TURN_PID, SwerveConstants.DRIVE_PID,
            SwerveConstants.DRIVE_RAMP_RATE, SwerveConstants.TURN_RAMP_RATE, SwerveConstants.CAN_CODER_INVERTED,
            SwerveConstants.DRIVE_MOTOR_INVERTED, SwerveConstants.TURN_MOTOR_INVERTED, 10.825, -10.825
    );
    public static final Module BACK_RIGHT = new Module(
            RobotMap.CAN.SWERVE_BACK_RIGHT_DRIVE_TALON_FX_ID,
            RobotMap.CAN.SWERVE_BACK_RIGHT_TURN_SPARK_MAX_ID,
            RobotMap.CAN.SWERVE_BACK_RIGHT_ABSOLUTE_ENCODER_ID,
            SwerveConstants.BACK_RIGHT_CAN_OFFSET, SwerveConstants.TURN_PID, SwerveConstants.DRIVE_PID,
            SwerveConstants.DRIVE_RAMP_RATE, SwerveConstants.TURN_RAMP_RATE, SwerveConstants.CAN_CODER_INVERTED,
            SwerveConstants.DRIVE_MOTOR_INVERTED, SwerveConstants.TURN_MOTOR_INVERTED, -10.825, -10.825
    );
}
