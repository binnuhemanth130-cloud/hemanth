import java.util.*;

class Course {
    String courseName;
    int duration; // in hours per week

    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }
}

class Faculty {
    String name;

    public Faculty(String name) {
        this.name = name;
    }
}

class Classroom {
    String roomName;
    int capacity;

    public Classroom(String roomName, int capacity) {
        this.roomName = roomName;
        this.capacity = capacity;
    }
}

class TimeSlot {
    String day;
    String time;

    public TimeSlot(String day, String time) {
        this.day = day;
        this.time = time;
    }

    @Override
    public String toString() {
        return day + " " + time;
    }
}

public class TimeTableGenerator {

    static List<Course> courses = new ArrayList<>();
    static List<Faculty> faculties = new ArrayList<>();
    static List<Classroom> classrooms = new ArrayList<>();
    static List<TimeSlot> timeSlots = new ArrayList<>();
    static Map<Course, String> schedule = new HashMap<>();

    public static void main(String[] args) {
        // Sample data
        courses.add(new Course("Data Structures", 3));
        courses.add(new Course("Algorithms", 3));
        courses.add(new Course("Operating Systems", 2));

        faculties.add(new Faculty("Dr. Smith"));
        faculties.add(new Faculty("Dr. Johnson"));
        faculties.add(new Faculty("Dr. Williams"));

        classrooms.add(new Classroom("Room 101", 60));
        classrooms.add(new Classroom("Room 102", 50));

        timeSlots.add(new TimeSlot("Monday", "9:00-11:00"));
        timeSlots.add(new TimeSlot("Monday", "11:00-1:00"));
        timeSlots.add(new TimeSlot("Tuesday", "9:00-11:00"));
        timeSlots.add(new TimeSlot("Tuesday", "11:00-1:00"));

        generateTimeTable();
        displaySchedule();
    }

    static void generateTimeTable() {
        // Simple allocation algorithm: assign courses to time slots and classrooms sequentially
        int tsIndex = 0;
        int roomIndex = 0;
        Random rand = new Random();

        for (Course c : courses) {
            String assignment = "Course: " + c.courseName;
            assignment += ", Faculty: " + faculties.get(rand.nextInt(faculties.size())).name;
            assignment += ", Room: " + classrooms.get(roomIndex).roomName;
            assignment += ", Time: " + timeSlots.get(tsIndex).toString();

            schedule.put(c, assignment);

            tsIndex = (tsIndex + 1) % timeSlots.size();
            roomIndex = (roomIndex + 1) % classrooms.size();
        }
    }

    static void displaySchedule() {
        System.out.println("----- University Time Table -----");
        for (String s : schedule.values()) {
            System.out.println(s);
        }
    }
}