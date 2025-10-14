package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;

public class Shooter extends SubsystemBase {
  private final TalonFX shooterMotor;
  
  public Shooter() {
    shooterMotor = new TalonFX(20);
    shooterMotor.setNeutralMode(NeutralModeValue.Coast);
  }

  public void setVelocity(double rpm) {
    double rps = rpm / 60;
    VelocityVoltage velocityVoltage = new VelocityVoltage(rps);
    shooterMotor.setControl(velocityVoltage);
  }

  public void setVoltage(double voltage) {
    VoltageOut voltageOut = new VoltageOut(voltage);
    shooterMotor.setControl(voltageOut);
  }
}
