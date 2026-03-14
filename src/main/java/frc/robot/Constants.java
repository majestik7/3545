// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.util.Units;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final double DEADBAND = 0.05;
  }

    public static final Debouncer                  flyWheelRecoveryDebouncer = new Debouncer(0.25,
                                                                                             DebounceType.kFalling);

public static final double MAX_SPEED = 4;
 public static final Translation2d BLUE_HUB_POSITION = new Translation2d(Inches.of(182.11).in(Meters),
                Inches.of(158.84).in(Meters));
        /** Red alliance hub/speaker position (x, y) in inches. */
        public static final Translation2d RED_HUB_POSITION = new Translation2d(Inches.of(469.11).in(Meters),
                Inches.of(158.84).in(Meters));


            public static final Pose2d Hub = new Pose2d((BLUE_HUB_POSITION), Rotation2d.kZero);
}
