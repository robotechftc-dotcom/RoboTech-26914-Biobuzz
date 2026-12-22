package org.firstinspires.ftc.teamcode.subsystems;


import org.firstinspires.ftc.teamcode.utils.Point;

public class Robot {

    public enum Alliance {
        RED,
        BLUE
    }

    public double distance;

   public static final Point Hive_1 = new Point(53, 49);
   public static final Point Hive_2 = new Point(53, 74);
   private static Point targetCell = Hive_1;

   public static void setAlliance(Alliance newAlliance) {

       targetCell = Hive_1;
   }

   public static Point getClosestCell(double robotX, double robotY) {
       double distanceToFirstCell = Math.hypot(robotX - Hive_1.x(), robotY - Hive_1.y());
       double distanceToSecondCell = Math.hypot(robotX - Hive_2.x(), robotY - Hive_2.y());

       if (distanceToFirstCell <= distanceToSecondCell) {
           targetCell = Hive_1;
       } else {
           targetCell = Hive_2;
       }
       return targetCell;
   }

   public static double distanceToCell(double robotX, double robotY) {
       Point cell = getClosestCell(robotX, robotY);
       return Math.hypot(robotX - cell.x(), robotY - cell.y());
   }
}
