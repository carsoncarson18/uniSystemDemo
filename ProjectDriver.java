
/*
 * Carson Davie
 * Final Project 
 * Dr. Boustique
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

enum LectureType {
    GRAD, UNDERGRAD;
}

enum LectureMode {
    F2F, MIXED, ONLINE;
}

class Lab {
    private String crn;
    private String classroom;

    public String getCrn() {
        return crn;
    }

    public void setCrn(String crn) {
        this.crn = crn;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    @Override
    public String toString() {
        return crn + "," + classroom;
    }

    public Lab(String crn, String classroom) {
        this.crn = crn;
        this.classroom = classroom;
    }

}

class Lecture {

    private String crn;
    private String prefix;
    private String lectureName;

    private LectureType lectureType; // grad or undergrad
    private LectureMode lectureMode; // F2F, mixed or online
    private String classroom;
    private boolean hasLabs;
    private int creditHours;

    ArrayList<Lab> labs;

    // helper method-used in constructors to set up the common fields
    private void LectureCommonInfoSetUp(String crn, String prefix, String lectureName, LectureType lectureType,
            LectureMode lectureMode) {
        this.crn = crn;
        this.prefix = prefix;
        this.lectureName = lectureName;
        this.lectureType = lectureType;
        this.lectureMode = lectureMode;
    }

    // Non-online with Labs
    public Lecture(String crn,
            String prefix,
            String lectureName,
            LectureType lectureType,
            LectureMode lectureMode,
            String classroom,
            boolean hasLabs,
            int creditHours,
            ArrayList<Lab> labs) {

        LectureCommonInfoSetUp(crn, prefix, lectureName, lectureType, lectureMode);
        this.classroom = classroom;
        this.hasLabs = hasLabs;
        this.creditHours = creditHours;
        this.labs = labs;
    }

    // Constructor for Non-online without Labs
    public Lecture(String crn, String prefix, String lectureName, LectureType lectureType, LectureMode lectureMode,
            String classroom,
            boolean hasLabs, int creditHours) {

        LectureCommonInfoSetUp(crn, prefix, lectureName, lectureType, lectureMode);
        this.classroom = classroom;
        this.hasLabs = hasLabs;
        this.creditHours = creditHours;

    }

    // Constructor for Online Lectures
    public Lecture(String crn, String prefix, String lectureName, LectureType lectureType, LectureMode lectureMode,
            int creditHours) {
        LectureCommonInfoSetUp(crn, prefix, lectureName, lectureType, lectureMode);
        this.classroom = classroom;
        this.hasLabs = hasLabs;
        this.creditHours = creditHours;

    }

    public String getCrn() {
        return crn;
    }

    public void setCrn(String crn) {
        this.crn = crn;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getLectureName() {
        return lectureName;
    }

    public void setLectureName(String lectureName) {
        this.lectureName = lectureName;
    }

    public LectureType getLectureType() {
        return lectureType;
    }

    public void setLectureType(LectureType lectureType) {
        this.lectureType = lectureType;
    }

    public LectureMode getLectureMode() {
        return lectureMode;
    }

    public void setLectureMode(LectureMode lectureMode) {
        this.lectureMode = lectureMode;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public boolean isHasLabs() {
        return hasLabs;
    }

    public void setHasLabs(boolean hasLabs) {
        this.hasLabs = hasLabs;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        this.creditHours = creditHours;
    }

    public ArrayList<Lab> getLabs() {
        return labs;
    }

    @Override
    public String toString() {
        String lectureAndLabs = crn + "," + prefix + "," + lectureName + "," + lectureType + ","
                + lectureMode + "," + hasLabs + "," + creditHours + "\n";

        if (labs != null) { // printing corresponding labs
            for (Lab lab : labs) {
                lectureAndLabs += lab + "\n";
            }
        }
        return lectureAndLabs;

    }

}

abstract class Student {

    private String name;
    private String id;
    public static ArrayList<Lecture> lectures;

    public Student(String name, String id) {

        this.name = name;
        this.id = id;
    }

    abstract public void printInvoice();

    // getters and setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public static void copyLectures(ArrayList<Lecture> listOfLectures) {
        lectures = listOfLectures;
    }

}

class UndergraduateStudent extends Student {

    int[] undergradCrnsTaken;
    double gpa;
    boolean resident;

    public UndergraduateStudent(String name, String id, int[] undergradCrnsTaken, double gpa, boolean resident) {
        super(name, id);
        this.undergradCrnsTaken = undergradCrnsTaken;
        this.gpa = gpa;
        this.resident = resident;
    }

    @Override
    public void printInvoice() {
        // print table
        System.out.println(
                "\n\nVALENCE COLLEGE\nORLANDO FL 10101\n----------------------\n\nFee Invoice Prepared for Student:");

        System.out.println(getId() + "-" + getName());
        if (resident) {
            System.out.println("\n1 Credit Hour = $120.25");
        } else {
            System.out.println("\n1 Credit Hour = $240.50 (Non-Resident)");
        }
        System.out.println("\nCRN\tCR_PREFIX\tCR_HOURS");

        for (int course : undergradCrnsTaken) {
            for (Lecture lecture : lectures) {
                if (lecture.getCrn().equals(String.valueOf(course))) {
                    // non-residents pay double
                    if (resident) {
                        System.out.println(
                                course + "\t" + lecture.getPrefix() + "\t\t" + lecture.getCreditHours() + "\t$ "
                                        + String.format("%.2f", lecture.getCreditHours() * 120.25));
                    } else {
                        System.out.println(
                                course + "\t" + lecture.getPrefix() + "\t\t" + lecture.getCreditHours() + "\t$ "
                                        + String.format("%.2f", lecture.getCreditHours() * 240.50));
                    }
                }
            }

        }

        System.out.println("\n\t\tHealth & id fees $ 35.00");
        System.out.println("\n----------------------------------------");

        if (discount()) {
            System.out.println("\t\t\t        $ " + calculateTotalPayment());
            System.out.println("\t\t\t       -$ " + String.format("%.2f", calculateTotalPayment() / 100 * 25));
            System.out.println("\t\t\t      ----------");
            System.out.println(
                    "\t\t Total Payments $ " + String.format("%.2f", calculateTotalPayment() / 100 * 75) + "\n");
        } else {
            System.out.println("\t\tTotal Payments $ " + String.format("%.2f", calculateTotalPayment()) + "\n");
        }
    }

    private double calculateTotalPayment() {

        // $120.25 per credit for undergrad classes
        double total = 0;
        for (int course : undergradCrnsTaken) {
            for (Lecture lecture : lectures) {
                if (lecture.getCrn().equals(String.valueOf(course))) {
                    total += lecture.getCreditHours() * 120.25;
                }
            }
        }

        if (!resident) {
            total = total * 2;
        }

        total += 35;
        return total;
    }

    public boolean discount() {
        double totalCost = calculateTotalPayment();
        return totalCost > 500 && gpa >= 3.5;
    }
}

abstract class GraduateStudent extends Student {

    public GraduateStudent(String name, String id) {
        super(name, id);
    }

}

class PhdStudent extends GraduateStudent {

    private String advisor;
    private String researchSubject;
    int[] crnsSupervised;

    public PhdStudent(String name, String id, String advisor, String researchSubject, int[] crnsSupervised) {
        super(name, id);
        this.advisor = advisor;
        this.researchSubject = researchSubject;
        this.crnsSupervised = crnsSupervised;

    }

    public String getAdvisor() {
        return advisor;
    }

    public void setAdvisor(String advisor) {
        this.advisor = advisor;
    }

    public String getResearchSubject() {
        return researchSubject;
    }

    public void setResearchSubject(String researchSubject) {
        this.researchSubject = researchSubject;
    }

    @Override
    public void printInvoice() {
        // print table
        System.out.println(
                "\n\nVALENCE COLLEGE\nORLANDO FL 10101\n----------------------\n\nFee Invoice Prepared for Student:");

        System.out.println(getId() + "-" + getName() + "\n");

        // check for discount based of number of classes they are supervising
        if (crnsSupervised.length == 2) {
            System.out.println("\nRESEARCH\n" + researchSubject + "     \t\t$ 350.00");
            System.out.println("\n\t\tHealth & id fees $ 35.00");
            System.out.println("\n----------------------------------------");

            System.out.println("\t\t Total Payments $ 385.00");
        } else if (crnsSupervised.length >= 3) {
            System.out.println("\nRESEARCH\n" + researchSubject + "     \t\t$ -700.00");

            System.out.println("\n\t\tHealth & id fees $ 35.00");
            System.out.println("\n----------------------------------------");

            System.out.println("\t\t Total Payments $ 35.00");
        } else {
            System.out.println("\nRESEARCH\n" + researchSubject + "     \t\t$ 700.00");

            System.out.println("\n\t\tHealth & id fees $ 35.00");
            System.out.println("\n----------------------------------------");

            System.out.println("\t\t Total Payments $ 735.00");
        }
    }
}

class MsStudent extends GraduateStudent {

    int[] gradCrnsTaken;

    public MsStudent(String name, String id, int[] gradCrnsTaken) {
        super(name, id);
        this.gradCrnsTaken = gradCrnsTaken;
    }

    public int[] getGradCrnsTaken() {
        return gradCrnsTaken;
    }

    public void setGradCrnsTaken(int[] gradCrnsTaken) {
        this.gradCrnsTaken = gradCrnsTaken;
    }

    @Override
    public void printInvoice() {
        // print table
        System.out.println(
                "\n\nVALENCE COLLEGE\nORLANDO FL 10101\n----------------------\n\nFee Invoice Prepared for Student:");

        System.out.println(getId() + "-" + getName());
        System.out.println("\n1 Credit Hour = $300.00");
        System.out.println("\nCRN\tCR_PREFIX\tCR_HOURS");

        for (int course : gradCrnsTaken) {
            for (Lecture lecture : lectures) {
                if (lecture.getCrn().equals(String.valueOf(course))) {
                    System.out.println(
                            course + "\t" + lecture.getPrefix() + "\t\t" + lecture.getCreditHours() + "\t$ "
                                    + String.format("%.2f", lecture.getCreditHours() * 300.00));
                }
            }
        }

        System.out.println("\n\t\tHealth & id fees $ 35.00");
        System.out.println("\n----------------------------------------");

        System.out.println("\t\tTotal Payments $ " + String.format("%.2f", calculateTotalPayment()) + "\n");

    }

    private double calculateTotalPayment() {

        // $300.00 per credit for graduate classes
        double total = 0;
        for (int course : gradCrnsTaken) {
            for (Lecture lecture : lectures) {
                if (lecture.getCrn().equals(String.valueOf(course))) {
                    total += lecture.getCreditHours() * 300.00;
                }
            }
        }

        total += 35;
        return total;
    }
}

class College {
    public ArrayList<Student> students = new ArrayList<>();
    public ArrayList<Lecture> listOfLectures;

    public College(ArrayList<Lecture> listOfLectures) {
        this.listOfLectures = new ArrayList<>(listOfLectures);
    }

    public ArrayList<Lecture> getLectures() {
        return listOfLectures;
    }

    public void enrollStudent(Scanner studentScanner) {

        // scan student id to be added
        System.out.print("\nEnter Student’s ID: ");
        String id = studentScanner.nextLine();

        try {

            // check if id is valid or already exists
            if (!isValidId(id) || searchById(id)) {
                throw new IdException();
            }

            // scan student type
            System.out.print("Student Type (PhD, MS, or Undergrad): ");
            String studentType = studentScanner.nextLine();

            switch (studentType.toUpperCase()) {
                case "PHD":
                    System.out
                            .println("Enter Remaining information (Name|Advisor|Research Subject|Classes Supervising)");
                    String[] phdInfo = studentScanner.nextLine().split("\\|");
                    if (phdInfo.length == 4) {

                        // add PhD student
                        students.add(
                                new PhdStudent(phdInfo[0], id, phdInfo[1], phdInfo[2], parseCourseNumbers(phdInfo[3])));
                        System.out.println("[ " + phdInfo[0] + " ] added!");
                    } else {
                        System.out.println("Invalid input format.");
                    }
                    break;
                case "MS":
                    System.out.println("Enter Remaining information (Name|Graduate courses taken)");
                    String[] msInfo = studentScanner.nextLine().split("\\|");
                    if (msInfo.length == 2) {

                        // check if classes are valid
                        for (int crn : parseCourseNumbers(msInfo[1])) {
                            for (Lecture lecture : listOfLectures) {
                                if (String.valueOf(crn).equals(lecture.getCrn())) {
                                    if (lecture.getLectureType() != LectureType.GRAD) {
                                        System.out.println(
                                                "\nOne or more of the courses you added cannot be taken by a graduate student");
                                        return;
                                    }
                                }
                            }
                        }

                        // add MS student
                        students.add(new MsStudent(msInfo[0], id, parseCourseNumbers(msInfo[1])));
                        System.out.println("[ " + msInfo[0] + " ] added!");
                    } else {
                        System.out.println("Invalid input format.");
                    }
                    break;
                case "UNDERGRAD":
                    System.out.println(
                            "Enter Remaining information (Name|Courses taken|GPA|residency: [true/false])");
                    String[] undergradInfo = studentScanner.nextLine().split("\\|");
                    if (undergradInfo.length == 4) {

                        // check if classes are valid
                        for (int crn : parseCourseNumbers(undergradInfo[1])) {
                            for (Lecture lecture : listOfLectures) {
                                if (String.valueOf(crn).equals(lecture.getCrn())) {
                                    if (lecture.getLectureType() != LectureType.UNDERGRAD) {
                                        System.out.println(
                                                "\nOne or more of the courses you added cannot be taken by a undergradate student");
                                        return;
                                    }
                                }
                            }
                        }

                        // add Undergrad student
                        students.add(new UndergraduateStudent(undergradInfo[0], id,
                                parseCourseNumbers(undergradInfo[1]), Double.parseDouble(undergradInfo[2]),
                                Boolean.parseBoolean(undergradInfo[3])));
                        System.out.println("[ " + undergradInfo[0] + " ] added!");
                    } else {
                        System.out.println("Invalid input format.");
                    }
                    break;
                default:
                    System.out.println("Invalid student type.");
                    break;
            }
        } catch (IdException e) {
            System.out.println(e.getMessage());
        }

    }

    private int[] parseCourseNumbers(String courses) {

        // extract crns from input type crn1,crn2,crn3
        String[] courseStrs = courses.split(",");
        int[] courseNumbers = new int[courseStrs.length];
        for (int i = 0; i < courseStrs.length; i++) {
            courseNumbers[i] = Integer.parseInt(courseStrs[i]);
        }
        return courseNumbers;
    }

    public boolean searchById(String studentId) {

        boolean present = false;

        // traverse through students and check if a matching id is present
        for (Student s : students) {
            if (s.getId().equals(studentId)) {
                present = true;
            }
        }

        return present;
    }

    private boolean isValidId(String id) {

        // ID must be LetterLetterDigitDigitDigitDigit
        if (id.length() != 6) {
            return false;
        }
        if (!Character.isLetter(id.charAt(0)) || !Character.isLetter(id.charAt(1))) {
            return false;
        }
        for (int i = 2; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public void deleteStudent(Scanner studentScanner) {

        System.out.print("\nEnter Student’s ID to delete: ");
        String id = studentScanner.nextLine();

        try {
            boolean deleted = false;

            // check if student exists
            for (Student student : students) {
                if (student.getId().equals(id)) {
                    students.remove(student);
                    deleted = true;
                    System.out.println("Student with ID " + id + " deleted successfully.");
                    break;
                }
            }
            if (!deleted) {
                throw new IdException();
            }
        } catch (IdException e) {
            System.out.println(e.getMessage());
        }
    }

    public void printInvoice(Scanner studentScanner) {
        System.out.print("\nEnter Student’s ID: ");
        String id = studentScanner.nextLine();

        try {

            // check id restrictions
            if (isValidId(id) != true) {
                throw new IdException();
            }

            if (!searchById(id)) {
                System.out.println("\nThe ID you entered does not match any student");
                return;
            }

            // search students & print invoice
            for (Student s : students) {
                if (s.getId().equals(id)) {
                    s.printInvoice();
                }
            }

        } catch (IdException e) {
            System.out.println(e.getMessage());
        }
    }

    public void printListOfStudents() {
        ArrayList<String> phdStudents = new ArrayList<>();
        ArrayList<String> msStudents = new ArrayList<>();
        ArrayList<String> undergradStudents = new ArrayList<>();

        // separate students by type (phd, ms, undergrad)
        for (Student student : students) {
            if (student instanceof PhdStudent) {
                phdStudents.add(student.getName());
            } else if (student instanceof MsStudent) {
                msStudents.add(student.getName());
            } else if (student instanceof UndergraduateStudent) {
                undergradStudents.add(student.getName());
            }
        }

        // print out students by group

        System.out.println("PhD Students\n------------");
        for (String name : phdStudents) {
            System.out.println("- " + name);
        }

        System.out.println("\nMS Students\n------------");
        for (String name : msStudents) {
            System.out.println("- " + name);
        }

        System.out.println("\nUndergraduate Students\n------------");
        for (String name : undergradStudents) {
            System.out.println("- " + name);
        }
    }

    public void searchClassOrLab(Scanner scanner) {

        System.out.print("\nEnter the Class/Lab Number: ");
        String classOrLabNumber = scanner.nextLine();

        boolean found = false;

        // Search for the class/lab number among lectures and labs
        for (Lecture lecture : listOfLectures) {

            if (lecture.getCrn().equals(classOrLabNumber)) {

                System.out.println("[" + lecture.getCrn() + "," + lecture.getPrefix() + ","
                        + lecture.getLectureName() + "]");
                found = true;
                break;

            } else if (lecture.isHasLabs()) {
                // check the labs
                for (Lab lab : lecture.getLabs()) {
                    if (lab.getCrn().equals(classOrLabNumber)) {
                        System.out.println("Lab for [" + lecture.getCrn() + "," + lecture.getPrefix() + ","
                                + lecture.getLectureName() + "]");
                        System.out.println("Lab Room: " + lab.getClassroom());
                        found = true;
                        break;
                    }
                }
            }
        }

        // if no corresponding class was found
        if (!found) {
            System.out.println("[ ]");
        }
    }

    public void deleteClassAndLabs(Scanner scanner) {

        boolean found = false;

        System.out.print("\nEnter the Class/Lab Number: ");
        String crn = scanner.nextLine();

        // iterate through lectures to find the class to delete
        Iterator<Lecture> lectureIterator = listOfLectures.iterator();
        while (lectureIterator.hasNext()) {
            Lecture lecture = lectureIterator.next();
            if (lecture.getCrn().equals(crn)) {

                // check if any student is taking the class
                for (Student student : students) {
                    if (student instanceof UndergraduateStudent) {
                        UndergraduateStudent undergradStudent = (UndergraduateStudent) student;
                        for (int course : undergradStudent.undergradCrnsTaken) {
                            if (course == Integer.parseInt(crn)) {
                                System.out.println("\nStudent(s) are enrolled in this course, it cannot be deleted!");
                                return;
                            }
                        }
                    } else if (student instanceof MsStudent) {
                        MsStudent msStudent = (MsStudent) student;
                        for (int course : msStudent.gradCrnsTaken) {
                            if (course == Integer.parseInt(crn)) {
                                System.out.println("\nStudent(s) are enrolled in this course, it cannot be deleted!");
                                return;
                            }
                        }
                    }
                }
                // If the lecture has labs, remove them too
                if (lecture.isHasLabs()) {
                    lecture.getLabs().clear();
                }

                // Remove the lecture
                System.out.println("\n[" + lecture.getCrn() + "," + lecture.getPrefix() + ","
                        + lecture.getLectureName() + "]");
                lectureIterator.remove();
                found = true;
                break;
            } else {
                // iterate through labs
                if (lecture.isHasLabs()) {
                    ArrayList<Lab> labz = lecture.getLabs();
                    for (Lab lab : labz) {
                        if (lab.getCrn().equals(crn)) {
                            System.out.print("\n[" + lab.getCrn() + "] lab for [" + lecture.getCrn() + " "
                                    + lecture.getLectureName() + "] ");
                            labz.remove(lab);
                            found = true;
                            break;
                        }
                    }
                }
            }
        }

        if (found) {
            System.out.print("deleted successfully!\n");
        } else {
            System.out.print("Class not found.\n");
        }

    }

    public void addLab(Scanner scanner) {

        System.out.print("\nEnter the Lecture number to add a lab to: ");
        String lecNum = scanner.nextLine();

        // check if lecture exists
        boolean found = false;
        for (Lecture l : listOfLectures) {
            if (l.getCrn().equals(lecNum)) {
                found = true;
            }
        }

        if (!found) {
            System.out.print("\nNo such lecture exists!");
            return;
        }

        // scan lab info

        System.out.print("\nEnter the lab number:");
        String labNum = scanner.nextLine();

        System.out.print("\nEnter the classroom");
        String labClassroom = scanner.nextLine();

        Lab newLab = new Lab(labNum, labClassroom);

        // add new lab
        for (Lecture l : listOfLectures) {
            if (l.getCrn().equals(lecNum)) {
                l.labs.add(newLab);
            }
        }
    }

}

class IdException extends Exception {
    public IdException() {
        super("Invalid id format or ID already exists. Try again later!");
    }
}

public class ProjectDriver {

    private static void studentManagement(ArrayList<Lecture> listOfLectures, College college, Scanner scanner) {
        boolean exit = false;

        // submenu for student management
        while (!exit) {
            String choice;
            System.out.println("\nStudent Management Menu:\n");
            System.out.println("Choose one of:\n");
            System.out.println("A - Search add a student");
            System.out.println("B - Delete a Student");
            System.out.println("C - Print Fee Invoice");
            System.out.println("D - Print List of Students");
            System.out.println("X - Back to Main Menu\n");
            System.out.print("Enter your selection: ");

            // scan choice
            try {
                choice = scanner.nextLine().toUpperCase();
            } catch (NoSuchElementException e) {
                System.err.println("Error reading input: " + e.getMessage());
                break;
            }

            // get corresponding function
            switch (choice) {
                case "A":
                    college.enrollStudent(scanner);
                    break;
                case "B":
                    college.deleteStudent(scanner);
                    break;
                case "C":
                    college.printInvoice(scanner);
                    break;
                case "D":
                    college.printListOfStudents();
                    break;
                case "X":
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid selection, please try again");
            }
        }
    }

    private static void courseManagement(ArrayList<Lecture> listOfLectures, College college, Scanner scanner) {

        boolean exit = false;

        // submenu for course management
        while (!exit) {
            String choice;
            System.out.println("\nCourse Management Menu:\n");
            System.out.println("Choose one of:\n");
            System.out.println("A - Search for a class or lab using the class/lab number");
            System.out.println("B - Delete a class");
            System.out.println("C - Add a lab to a class");
            System.out.println("X - Back to Main Menu\n");
            System.out.print("Enter your selection: ");

            // scan choice
            try {
                choice = scanner.nextLine().toUpperCase();
            } catch (NoSuchElementException e) {
                System.err.println("Error reading input: " + e.getMessage());
                break;
            }

            // get corresponding function
            switch (choice) {
                case "A":
                    college.searchClassOrLab(scanner);
                    break;
                case "B":
                    // Implement delete a class functionality
                    college.deleteClassAndLabs(scanner);
                    break;
                case "C":
                    // Implement add a lab or a class functionality
                    college.addLab(scanner);
                    break;
                case "X":
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid selection, please try again");
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {

        // setting up and storing class / lab info
        ArrayList<Lecture> listOfLectures = new ArrayList<>();

        Scanner fileScanner = new Scanner(new File("lec.txt"));

        String line = "";
        String[] lectureItems;
        Lecture lecture = null;

        boolean skipLine = false;
        boolean oneMorePass = false;

        while (fileScanner.hasNextLine() || oneMorePass) {

            if (skipLine == false) {
                line = fileScanner.nextLine();
            }

            oneMorePass = false;

            lectureItems = line.split(",");

            if (lectureItems.length > 2) { // It must be F2F, Mixed or Online lecture

                LectureType type; // grad or undergrad
                LectureMode mode; // online, F2F or mixed
                ArrayList<Lab> labList = new ArrayList<>();

                type = LectureType.GRAD;
                if (lectureItems[3].compareToIgnoreCase("Graduate") != 0) {
                    type = LectureType.UNDERGRAD;
                }

                if (lectureItems[4].compareToIgnoreCase("ONLINE") == 0) {
                    skipLine = false;
                    lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, LectureMode.ONLINE,
                            Integer.parseInt(lectureItems[5]));
                } else {

                    mode = LectureMode.F2F;
                    if (lectureItems[4].compareToIgnoreCase("F2F") != 0) {
                        mode = LectureMode.MIXED;
                    }

                    boolean hasLabs = true;
                    if (lectureItems[6].compareToIgnoreCase("yes") != 0) {
                        hasLabs = false;
                    }

                    if (hasLabs) { // lecture has a lab

                        skipLine = true;

                        String[] labItems;
                        while (fileScanner.hasNextLine()) {
                            line = fileScanner.nextLine();
                            if (line.length() > 15) { // true if this is not a lab!

                                if (fileScanner.hasNextLine() == false) { // reading the last line if any
                                    oneMorePass = true;
                                }

                                break;
                            }
                            labItems = line.split(",");
                            Lab lab = new Lab(labItems[0], labItems[1]);
                            labList.add(lab);

                        }
                        lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, mode,
                                lectureItems[5], hasLabs,
                                Integer.parseInt(lectureItems[7]), labList);

                    } else { // lecture doesn't have a lab
                        skipLine = false;
                        lecture = new Lecture(lectureItems[0], lectureItems[1], lectureItems[2], type, mode,
                                lectureItems[5], hasLabs,
                                Integer.parseInt(lectureItems[7]));

                    }
                }

            }

            listOfLectures.add(lecture);
        }

        fileScanner.close();

        // the menus

        College valence = new College(listOfLectures);
        Student.copyLectures(listOfLectures);
        boolean exit = false;

        Scanner inputScanner = new Scanner(System.in);

        // main menu
        while (!exit) {

            System.out.println("Main Menu:\n");
            System.out.println("1 : Student Management");
            System.out.println("2 : Course Management");
            System.out.println("0 : Exit\n");
            System.out.print("\tEnter your selection: ");

            int choice;
            if (inputScanner.hasNextInt()) {
                choice = inputScanner.nextInt();
                inputScanner.nextLine(); // consume newline character
                System.out.println("\n-----------------");

                switch (choice) {
                    case 0:
                        exit = true;
                        break;
                    case 1:
                        studentManagement(listOfLectures, valence, inputScanner); // submenu
                        break;
                    case 2:
                        courseManagement(listOfLectures, valence, inputScanner); // submenu
                        break;
                    default:
                        System.out.println("Invalid selection, please try again");
                }
            } else {
                System.out.println("\nInvalid input, Please enter either: 0, 1, 2\n");
                inputScanner.next(); // consume the invalid input
            }
        }

        inputScanner.close();

        // writing lecture information to the file
        try {
            FileWriter writer = new FileWriter("lec.txt", false);
            for (Lecture lec : valence.listOfLectures) {
                writer.write(lec.toString());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
