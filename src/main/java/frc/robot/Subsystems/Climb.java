// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climb extends SubsystemBase {
  /** Creates a new Climb. */

  SparkMax UpDown = new SparkMax(9, MotorType.kBrushless);
  SparkMax InOut = new SparkMax(10, MotorType.kBrushless);

  public Climb() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  double UpDownTicks(){
    double UpDownTicks;
    UpDownTicks = UpDown.getEncoder().getPosition();
    return UpDownTicks;
  }

  double InOutTicks(){
    double InOutTicks;
    InOutTicks = InOut.getEncoder().getPosition();
    return InOutTicks;
  }

  void UpDownMove(double setUDVoltage){
    UpDown.setVoltage(setUDVoltage);
  }

  void InOutMove(double setIOVoltage){
    InOut.setVoltage(setIOVoltage);
  }

  public Command UpCommand(){
    return this.startEnd(
      () -> {
        this.UpDownMove(5);
        System.out.print(UpDown.getBusVoltage());
      }, 
      () -> {
        this.UpDownMove(0);
        System.out.print(UpDown.getBusVoltage());
      }
      ).withName("Arms Up");
  }

  public Command downCommand(){
    return this.startEnd(
      () -> {
        this.UpDownMove(-5);
        System.out.print(UpDown.getBusVoltage());
      }, 
      () -> {
        this.UpDownMove(0);
        System.out.print(UpDown.getBusVoltage());
      }
      ).withName("Arms Down");
  }

  public Command InCommand(){
    return this.startEnd(
      () -> {
        this.InOutMove(5);
        System.out.print(InOut.getBusVoltage());
      },
      () -> {
        this.InOutMove(0);
        System.out.print(InOut.getBusVoltage());
      }
      );
  }

  public Command outCommand(){
    return this.startEnd(
      () -> {
        this.InOutMove(-5);
        System.out.print(InOut.getBusVoltage());
      },
      () -> {
        this.InOutMove(0);
        System.out.print(InOut.getBusVoltage());
      }
      );
  }
  
}
