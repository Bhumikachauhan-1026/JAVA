import java.util.Scanner;
class Time {
    int hours;
    int minutes;
    int seconds;

    public Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }
    public static Time add(Time t1, Time t2 , Time t3) {
        int totalSeconds = t1.seconds + t2.seconds + t3.seconds;
        int totalMinutes = t1.minutes + t2.minutes + t3.minutes + (totalSeconds / 60);
        int totalHours = t1.hours + t2.hours + t3.hours + (totalMinutes / 60);

        totalSeconds = totalSeconds % 60;
        totalMinutes = totalMinutes % 60;
         return new Time(totalHours, totalMinutes, totalSeconds);
    }

    public void display() {
        System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
    }
}

public class A1i{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Time[] times = new Time[3];

        for (int i = 0; i < times.length; i++) {
            System.out.println("Enter Time " + (i + 1) + " (hours minutes seconds): ");
            int h = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();
            times[i] = new Time(h, m, s);
        }

        System.out.print("Time 1: ");
        times[0].display();
        System.out.print("Time 2: ");
        times[1].display();
        System.out.print("Time 3: ");
        times[2].display();

        Time result = Time.add(times[0], times[1] , times[2]);

        System.out.print("Resultant Time: ");
        result.display();

        sc.close();
    }
}