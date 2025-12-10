// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.AnalogInput;

import com.revrobotics.spark.SparkLowLevel.MotorType;



public class PhotoMotor extends SubsystemBase {
  /** Create a motor */
  SparkMax motor = new SparkMax(Constants.kShooterMotorID);
  /** Use photo electric sensor 1 */
  }
    public boolean getPhotoElectricSensor() {
    /** detects if there is an object */
    AnalogInput sensor = new AnalogInput(Constants.firstIntakePhotoElectricSensorID);
    double voltage = sensor.getVoltage();
    if (voltage <= 2) {
      return true;
    }
    else {
      return false;
    }
  }
  public PhotoMotor() {}

  @Override
  public void periodic() {
    if (getPhotoElectricSensor()) {
      motor.spin(0.25);
      
    }
    /** make it spin at 25% if an object is detected */

  }

