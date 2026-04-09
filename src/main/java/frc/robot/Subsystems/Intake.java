// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

  SparkMax InOutIntake = new SparkMax(11, MotorType.kBrushless);
  SparkMax Roller = new SparkMax(12, MotorType.kBrushless);

  /** Creates a new Intake. */
  public Intake() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  double InOutTicks(){
    double IntakeTicks;
    IntakeTicks = InOutIntake.getEncoder().getPosition();
    return IntakeTicks;
  }

  void InOutPivot(double PivotVoltage){
    InOutIntake.setVoltage(PivotVoltage);
  }

  void IntakeRoller(double RollerVoltage){
    Roller.setVoltage(RollerVoltage);
  }

  public Command intakeCommand(){
    return this.startEnd(
      () -> {
        this.IntakeRoller(5);
        System.out.print("Roller Going. ");
        if(this.InOutTicks() <= 10){
          this.InOutPivot(5);
          System.out.print("Intake Out. ");
        } else{
          this.InOutPivot(0);
          System.out.print("Intake Done. ");
        }
      },
      () -> {
        this.IntakeRoller(0);
        System.out.print("Roller Stopped");
        if(this.InOutTicks() >= 1){
          this.InOutPivot(-5);
          System.out.print("Intake In. ");
        } else {
          this.InOutPivot(0);
          System.out.print("Intake Done");
        }
      }
    );
  }

}
