package frc.robot.subsystems;

import edu.wpi.first.math.system.plant.DCMotor;
import swervelib.encoders.CANCoderSwerve;
import swervelib.motors.SparkMaxSwerve;
import swervelib.motors.TalonFXSwerve;
import swervelib.parser.PIDFConfig;
import swervelib.parser.SwerveModuleConfiguration;
import swervelib.parser.SwerveModulePhysicalCharacteristics;
import swervelib.parser.json.modules.ConversionFactorsJson;

public class Module {

    private final SwerveModuleConfiguration config;

    public Module(int driveMotorID, int turnMotorID, int CANCoderID, double angleOffset, PIDFConfig anglePid, PIDFConfig velocityPid,
                   double driveRampRate, double turnRampRate, boolean CANInverted, boolean DriveInverted, boolean TurnInverted, double xMeters, double yMeters) {
        this.config = new SwerveModuleConfiguration(
                new TalonFXSwerve(driveMotorID, "canivore", true, DCMotor.getKrakenX60(1)),
                new SparkMaxSwerve(turnMotorID, false, DCMotor.getNEO(1)),
                new ConversionFactorsJson(), new CANCoderSwerve(CANCoderID, "canivore"), angleOffset,
                xMeters, yMeters, anglePid, velocityPid, new SwerveModulePhysicalCharacteristics(new ConversionFactorsJson(), driveRampRate, turnRampRate),
                CANInverted, DriveInverted, TurnInverted, "", true
        );
    }

    public SwerveModuleConfiguration getConfig() {
        return config;
    }
}
