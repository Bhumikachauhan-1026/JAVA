// Abstract base class ShapeAngle (demonstrates abstraction)
abstract class ClockAngle {
    // Abstract method to calculate angle
    public abstract double calculateAngle(int hour, int minutes);
}

// Concrete class implementing the abstract method
class AnalogClock extends ClockAngle {
    // Encapsulation: private helper methods

    // Method to calculate angle between hour and minute hands
    @Override
    public double calculateAngle(int hour, int minutes) {
        // Normalize hour to 12-hour format
        hour = hour % 12;

        // Hour hand angle: 30° per hour + 0.5° per minute
        double hourAngle = (30 * hour) + (0.5 * minutes);

        // Minute hand angle: 6° per minute
        double minuteAngle = 6 * minutes;

        // Difference between two angles
        double angle = Math.abs(hourAngle - minuteAngle);

        // Return smaller angle
        return Math.min(angle, 360 - angle);
    }
}

// Main class to test
public class A2{
    public static void main(String[] args) {
        // Polymorphism: reference of abstract class pointing to subclass
        ClockAngle clock = new AnalogClock();

        // Example: 3:30
        int hour = 3;
        int minutes = 30;

        double angle = clock.calculateAngle(hour, minutes);

        System.out.println("Time: " + hour + ":" + minutes);
        System.out.println("Angle between hour and minute hands: " + angle + " degrees");
    }
}