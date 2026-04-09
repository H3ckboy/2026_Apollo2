// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {

  SparkMax HoodFlap = new SparkMax(13, MotorType.kBrushless);
  SparkMax TowerMotor = new SparkMax(14, MotorType.kBrushless);
  SparkMax ConveyMotor = new SparkMax(15, MotorType.kBrushless);

  /** Creates a new Shooter. */
  public Shooter() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  double HoodTicks(){
    double kHoodTicks;
    kHoodTicks = HoodFlap.getEncoder().getPosition();
    return kHoodTicks;
  }

  void HoodPower(double Hoodpower){
    HoodFlap.setVoltage(Hoodpower);
  }

  void TowerPower(double Towerpower){
    TowerMotor.setVoltage(Towerpower);
  }

  void ConveyPower(double ConveyPower){
    ConveyMotor.setVoltage(ConveyPower);
  }

  public Command ShooterShoot(){
    return this.startEnd(
      () -> {
      //this.shootmotor(7)
      if(this.HoodTicks() <= 5){
        this.HoodPower(4);
        System.out.print("Hood Moving. ");
      } else{
        this.HoodPower(0);
        System.out.print("Hood Stopped. ");
      }
      
    }
    , () -> {
      if(this.HoodTicks() >= 1){
        this.HoodPower(-4);
        System.out.print("Hood Returning. ");
      } else{
        this.HoodPower(0);
        System.out.print("Hood Home. ");
      }
      //this.shootmotor(0)
    });
  
  }

  public Command towerCommand(){
    this.startEnd(
      () -> {
        this.TowerPower(4);
      }
    
    , null);
  }
}
