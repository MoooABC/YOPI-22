package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;
import swervelib.SwerveDrive;
import swervelib.imu.Pigeon2Swerve;
import swervelib.parser.*;
import swervelib.parser.json.modules.ConversionFactorsJson;

public class Swerve extends SubsystemBase {

    private final SwerveDrive drive;

    private static Swerve swerve;

    public static Swerve getInstance() {
        if (Swerve.swerve == null) {
            Swerve.swerve = new Swerve(
                    new SwerveDriveConfiguration(
                            new SwerveModuleConfiguration[] {
                                    ModulesHolder.FRONT_LEFT.getConfig(),
                                    ModulesHolder.FRONT_RIGHT.getConfig(),
                                    ModulesHolder.BACK_LEFT.getConfig(),
                                    ModulesHolder.BACK_RIGHT.getConfig()
                            },
                            new Pigeon2Swerve(RobotMap.CAN.SWERVE_GYRO_PIGEON_2_ID, "canivore"),
                            false, new SwerveModulePhysicalCharacteristics(
                                    new ConversionFactorsJson(), SwerveConstants.DRIVE_RAMP_RATE, SwerveConstants.TURN_RAMP_RATE
                            )
                    )
            );
        }
        return Swerve.swerve;
    }

    private Swerve(SwerveDriveConfiguration cfg) {
        this.drive = new SwerveDrive(cfg, null, 5.1, SwerveConstants.STARTING_POSE);
    }

    public SwerveDrive getDrive() {
        return drive;
    }
}
