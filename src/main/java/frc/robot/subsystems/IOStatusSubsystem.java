// IOStatusSubsystem.java
package frc.robot.subsystems;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class IOStatusSubsystem extends SubsystemBase {

    // Create DigitalInput objects for DIO 0 and DIO 1
    // These allocate the channels exclusively for reading (no PWM/Servo conflict)
    public final DigitalInput dio0 = new DigitalInput(0);
    public final DigitalInput dio1 = new DigitalInput(1);

    // Call this once (e.g. in robotInit or RobotContainer constructor)
    public void setupDashboard() {
        SmartDashboard.putString("IO/Note", "roboRIO Power, Faults & DIO Status");
        // Optional labels for clarity
        SmartDashboard.putString("IO/DIO0 Info", "DIO 0 (high = true by default due to pull-up)");
        SmartDashboard.putString("IO/DIO1 Info", "DIO 1 (high = true by default due to pull-up)");
    }


    private int counter = 0;

    @Override
    public void periodic() {
        counter++;
        SmartDashboard.putNumber("IO/Periodic Counter", counter);  // ← add this line


        // Battery & Power Status (unchanged from before)
        SmartDashboard.putNumber("IO/Battery Voltage", RobotController.getBatteryVoltage());
        SmartDashboard.putNumber("IO/Input Voltage", RobotController.getInputVoltage());
        SmartDashboard.putBoolean("IO/Brownout Active", RobotController.isBrownedOut());
        SmartDashboard.putNumber("IO/Brownout Voltage Setting", RobotController.getBrownoutVoltage());


        // DIO 0 and DIO 1 States (true = high / 5V, false = low / 0V or grounded)
        SmartDashboard.putBoolean("IO/DIO 0 State", dio0.get());
        SmartDashboard.putBoolean("IO/DIO 1 State", dio1.get());

        // Optional: Inverted view if your sensor is active-low
        // SmartDashboard.putBoolean("IO/DIO 0 Active Low", !dio0.get());



    }
    // In IOStatusSubsystem.java
    public Trigger getDio0LowTrigger() {
        return new Trigger(() -> !dio0.get());
    }

    // Optional: one for high too
    public Trigger getDio0HighTrigger() {
        return new Trigger(dio0::get);   // method reference – nice and short
    }
    // In IOStatusSubsystem.java
    public Trigger getDio1LowTrigger() {
        return new Trigger(() -> !dio1.get());
    }

    // Optional: one for high too
    public Trigger getDio1HighTrigger() {
        return new Trigger(dio1::get);   // method reference – nice and short
    }
    public boolean getDio0() {
        return !dio0.get();   // or !dio0.get() if you want inverted logic
    }
    
    public boolean getDio1() {
        return !dio1.get();
    }
}