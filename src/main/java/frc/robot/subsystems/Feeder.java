// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel;

public class Feeder extends SubsystemBase {
  private SparkMax feederMotor = new SparkMax(
    19,
    SparkLowLevel.MotorType.kBrushless
  );

  public void setVelocity(double velocity) {
    feederMotor.set(velocity);
  }
}