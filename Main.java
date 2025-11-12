import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student student = null;
        Faculty faculty = null;
        Staff staff = null;

        String[] availableCourses = {"CS101", "MATH101", "PHYS101", "AI501", "ML502"};

        while (true) {
            System.out.println("\n--- Smart University Management System ---");
            System.out.println("Select user type:");
            System.out.println("1. Student");
            System.out.println("2. Faculty");
            System.out.println("3. Staff");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": // Student
                    System.out.print("Enter Name: ");
                    String sName = sc.nextLine();

                    System.out.print("Enter ID: ");
                    String sId = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String sEmail = sc.nextLine();
                    while (!sEmail.matches("^[\\w-.]+@[\\w-]+\\.[a-z]{2,}$")) {
                        System.out.print("Invalid email. Enter again: ");
                        sEmail = sc.nextLine();
                    }

                    System.out.print("Enter Phone (10 digits): ");
                    String sPhone = sc.nextLine();
                    while (!sPhone.matches("\\d{10}")) {
                        System.out.print("Invalid phone. Enter 10 digits: ");
                        sPhone = sc.nextLine();
                    }

                    System.out.println("Select Student Type: 1. Undergraduate 2. Graduate 3. PhD");
                    String type = sc.nextLine();
                    switch (type) {
                        case "1":
                            student = new UndergraduateStudent(sName, sId, sEmail, sPhone, 0);
                            break;
                        case "2":
                            System.out.print("Enter Advisor Name: ");
                            String advisorG = sc.nextLine();
                            student = new GraduateStudent(sName, sId, sEmail, sPhone, 0, advisorG);
                            break;
                        case "3":
                            System.out.print("Enter Advisor Name: ");
                            String advisorP = sc.nextLine();
                            System.out.print("Enter Dissertation Topic: ");
                            String topic = sc.nextLine();
                            student = new PhDStudent(sName, sId, sEmail, sPhone, 0, advisorP, topic);
                            break;
                        default:
                            System.out.println("Invalid choice, defaulting to Undergraduate.");
                            student = new UndergraduateStudent(sName, sId, sEmail, sPhone, 0);
                    }

                    student.register();
                    student.login();

                    boolean enrolling = true;
                    while (enrolling) {
                        System.out.println("\nAvailable courses:");
                        for (String c : availableCourses) System.out.print(c + " ");
                        System.out.println("\nEnter course to enroll:");
                        String course = sc.nextLine().toUpperCase();

                        boolean valid = false;
                        for (String c : availableCourses) if (c.equals(course)) valid = true;

                        if (valid) {
                            student.enrollCourse(course);
                            System.out.println("Enrolled in " + course);
                        } else {
                            System.out.println("Invalid course selection.");
                        }

                        System.out.print("Enroll in another course? (y/n): ");
                        String cont = sc.nextLine().toLowerCase();
                        if (!cont.equals("y")) enrolling = false;
                    }

                    student.displayDashboard();
                    break;

                case "2": // Faculty
                    System.out.print("Enter Name: ");
                    String fName = sc.nextLine();

                    System.out.print("Enter ID: ");
                    String fId = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String fEmail = sc.nextLine();
                    while (!fEmail.matches("^[\\w-.]+@[\\w-]+\\.[a-z]{2,}$")) {
                        System.out.print("Invalid email. Enter again: ");
                        fEmail = sc.nextLine();
                    }

                    System.out.print("Enter Phone (10 digits): ");
                    String fPhone = sc.nextLine();
                    while (!fPhone.matches("\\d{10}")) {
                        System.out.print("Invalid phone. Enter 10 digits: ");
                        fPhone = sc.nextLine();
                    }

                    System.out.print("Enter Salary: ");
                    double salary = 0;
                    while (true) {
                        try {
                            salary = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (Exception e) {
                            System.out.print("Invalid salary. Enter number: ");
                        }
                    }

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.println("Select Faculty Type: 1. Professor 2. Assistant 3. Lecturer");
                    String fType = sc.nextLine();
                    switch (fType) {
                        case "1":
                            faculty = new Professor(fName, fId, fEmail, fPhone, salary, dept);
                            break;
                        case "2":
                            faculty = new AssistantProfessor(fName, fId, fEmail, fPhone, salary, dept);
                            break;
                        case "3":
                            faculty = new Lecturer(fName, fId, fEmail, fPhone, salary, dept);
                            break;
                        default:
                            System.out.println("Invalid choice, defaulting to Professor.");
                            faculty = new Professor(fName, fId, fEmail, fPhone, salary, dept);
                    }

                    faculty.register();
                    faculty.login();

                    boolean assigning = true;
                    while (assigning) {
                        System.out.println("Available courses:");
                        for (String c : availableCourses) System.out.print(c + " ");
                        System.out.println("\nEnter course to assign:");
                        String course = sc.nextLine().toUpperCase();

                        boolean valid = false;
                        for (String c : availableCourses) if (c.equals(course)) valid = true;

                        if (valid) {
                            faculty.assignCourse(course);
                        } else {
                            System.out.println("Invalid course selection.");
                        }

                        System.out.print("Assign another course? (y/n): ");
                        if (!sc.nextLine().toLowerCase().equals("y")) assigning = false;
                    }

                    faculty.displayDashboard();
                    break;

                case "3": // Staff
                    System.out.print("Enter Name: ");
                    String stName = sc.nextLine();

                    System.out.print("Enter ID: ");
                    String stId = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String stEmail = sc.nextLine();
                    while (!stEmail.matches("^[\\w-.]+@[\\w-]+\\.[a-z]{2,}$")) {
                        System.out.print("Invalid email. Enter again: ");
                        stEmail = sc.nextLine();
                    }

                    System.out.print("Enter Phone (10 digits): ");
                    String stPhone = sc.nextLine();
                    while (!stPhone.matches("\\d{10}")) {
                        System.out.print("Invalid phone. Enter 10 digits: ");
                        stPhone = sc.nextLine();
                    }

                    System.out.print("Enter Salary: ");
                    double stSalary = 0;
                    while (true) {
                        try {
                            stSalary = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (Exception e) {
                            System.out.print("Invalid salary. Enter number: ");
                        }
                    }

                    System.out.println("Select Staff Type: 1. Administrator 2. Technical 3. Librarian");
                    String stType = sc.nextLine();
                    switch (stType) {
                        case "1":
                            staff = new Administrator(stName, stId, stEmail, stPhone, stSalary);
                            break;
                        case "2":
                            staff = new TechnicalStaff(stName, stId, stEmail, stPhone, stSalary);
                            break;
                        case "3":
                            staff = new Librarian(stName, stId, stEmail, stPhone, stSalary);
                            break;
                        default:
                            System.out.println("Invalid choice, defaulting to Administrator.");
                            staff = new Administrator(stName, stId, stEmail, stPhone, stSalary);
                    }

                    staff.register();
                    staff.login();
                    staff.displayDashboard();
                    break;

                case "4":
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
