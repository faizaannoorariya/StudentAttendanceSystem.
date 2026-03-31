//************************************************************
//  AttendanceSystem.java
//  Author: Group 9
//  Date: March 2026
//
//  Main system class that handles all attendance operations
//************************************************************

import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceSystem
{
    // Constants - Declared as final (Chapter 2)
    private final int EXCELLENT_THRESHOLD = 80;
    private final int GOOD_THRESHOLD = 70;
    private final int DEFAULT_TOTAL_CLASSES = 20;
    private final int MAX_STUDENTS = 50;

    // Instance variables (Chapter 2)
    private ArrayList<Student> studentList;
    private ArrayList<AttendanceRecords> attendanceList;
    private Scanner input;

    //********************************************************
    //  Constructor: Initialize empty lists and scanner
    //********************************************************
    public AttendanceSystem()
    {
        studentList = new ArrayList<Student>();
        attendanceList = new ArrayList<AttendanceRecords>();
        input = new Scanner(System.in);
    }

    //********************************************************
    //  Method: displayMainMenu
    //  Purpose: Show menu options to user
    //  Return: void
    //********************************************************
    public void displayMainMenu()
    {
        System.out.println("\n============================================");
        System.out.println("   STUDENT ATTENDANCE MONITORING SYSTEM");
        System.out.println("============================================");
        System.out.println("1. Add New Student");
        System.out.println("2. Mark Attendance");
        System.out.println("3. View Attendance Records");
        System.out.println("4. Generate Attendance Report");
        System.out.println("5. Initialize Sample Data");
        System.out.println("6. Exit Program");
        System.out.println("--------------------------------------------");
        System.out.print("Enter your choice (1-6): ");
    }

    //********************************************************
//  METHOD 1: addStudent()
//  Return Type: boolean
//  Purpose: Add new student to system
//********************************************************
    public boolean addStudent()
    {
        // Display: "Enter Student ID:"
        System.out.print("\nEnter Student ID: ");

        // Input: StudentID
        String id = input.nextLine();

        // "ID already exists?"
        for (Student s : studentList)
        {
            if (s.getStudentID().equals(id))
            {
                // YES path - Display error message
                System.out.println(" ID Already Exists!");
                return false;
            }
        }

        // NO path - Continue
        // Display: "Enter Student Name:"
        System.out.print("Enter Student Name: ");

        // Input: StudentName
        String name = input.nextLine();

        // PROCESS: studentList.add(new Student(id, name))
        studentList.add(new Student(id, name));

        // Display success message
        System.out.println(" Student Added Successfully!");

        // Return to Main Menu
        return true;
    }


    //********************************************************
    //  METHOD 2: markAttendance()
    //  Return Type: void
    //  Purpose: Record attendance for all students
    //********************************************************
    public void markAttendance()
    {
        System.out.print("\nEnter Date (DD/MM/YYYY): ");
        String date = input.nextLine();

        // Check if student list is empty (Chapter 5 - if-else)
        if (studentList.isEmpty())
        {
            System.out.println(" No students available!");
            return;
        }

        // For each student in list (Chapter 6 - for loop)
        for (Student student : studentList)
        {
            System.out.println("\nMark attendance for: " + student.getName() +
                    " (" + student.getStudentID() + ")");
            System.out.print("Enter 1 = Present, 0 = Absent: ");

            int status = -1;
            boolean validInput = false;

            // Input validation loop (Chapter 6 - while loop)
            while (!validInput)
            {
                String statusInput = input.nextLine();

                if (statusInput.equals("1") || statusInput.equals("0"))
                {
                    status = Integer.parseInt(statusInput);
                    validInput = true;
                }
                else
                {
                    System.out.print(" Invalid! Please enter 1 or 0 only: ");
                }
            }

            // Save to attendance list
            attendanceList.add(new AttendanceRecords(student.getStudentID(), date, status));
        }

        System.out.println("\n Attendance recorded successfully!");
    }

    //********************************************************
    //  METHOD 3: viewRecords()
    //  Return Type: void
    //  Purpose: Display all student attendance
    //********************************************************
    public void viewRecords()
    {
        // Check if data exists (Chapter 5 - if statement)
        if (studentList.isEmpty())
        {
            System.out.println("\n No attendance data available!");
            return;
        }

        // Display table header
        System.out.println("\n================================================================");
        System.out.println("No.  ID          Name              Total  Present   %    Status");
        System.out.println("================================================================");

        int counter = 1;

        // For each student (Chapter 6 - for loop)
        for (Student student : studentList)
        {
            // Calculate total and present (Chapter 6 - for loop)
            int total = 0;
            int present = 0;

            for (AttendanceRecords record : attendanceList)
            {
                if (record.getStudentID().equals(student.getStudentID()))
                {
                    total++;
                    if (record.getStatus() == 1)
                    {
                        present++;
                    }
                }
            }

            // Calculate percentage
            double percentage = 0.0;
            if (total > 0)
            {
                percentage = (present * 100.0) / total;
            }

            // Determine status (Chapter 5 - nested if)
            String statusText;
            if (percentage >= EXCELLENT_THRESHOLD)
            {
                statusText = "EXCELLENT";
            }
            else if (percentage >= GOOD_THRESHOLD)
            {
                statusText = "GOOD";
            }
            else
            {
                statusText = "LOW";
            }

            // Display formatted row
            System.out.printf("%-4d %-10s %-16s %-6d %-7d %-6.1f %s\n",
                    counter, student.getStudentID(),
                    truncateName(student.getName(), 16),
                    total, present, percentage, statusText);
            counter++;
        }

        System.out.println("================================================================");
        System.out.println("Total Students: " + studentList.size());
    }

    // Helper method to truncate long names
    private String truncateName(String name, int length)
    {
        if (name.length() > length)
        {
            return name.substring(0, length - 3) + "...";
        }
        return name;
    }

    //********************************************************
    //  METHOD 4: generateReport()
    //  Return Type: void
    //  Purpose: Show individual student report
    //********************************************************
    public void generateReport()
    {
        System.out.print("\nEnter Student ID for summary: ");
        String searchID = input.nextLine();

        // Find student (Chapter 5 - if statement with flag)
        Student targetStudent = null;
        for (Student student : studentList)
        {
            if (student.getStudentID().equals(searchID))
            {
                targetStudent = student;
                break;
            }
        }

        // Check if student exists (Chapter 5 - if-else)
        if (targetStudent == null)
        {
            System.out.println(" Student not found!");
            return;
        }

        // Calculate attendance for this student
        int present = 0;
        int absent = 0;

        // For each record (Chapter 6 - for loop)
        for (AttendanceRecords record : attendanceList)
        {
            if (record.getStudentID().equals(searchID))
            {
                if (record.getStatus() == 1)
                {
                    present++;
                }
                else
                {
                    absent++;
                }
            }
        }

        int total = present + absent;
        double percentage = 0.0;

        if (total > 0)
        {
            percentage = (present * 100.0) / total;
        }

        // Determine status (Chapter 5 - nested if)
        String statusText;
        if (percentage >= EXCELLENT_THRESHOLD)
        {
            statusText = "OK";
        }
        else if (percentage >= GOOD_THRESHOLD)
        {
            statusText = "GOOD";
        }
        else
        {
            statusText = "LOW";
        }

        // Display report
        System.out.println("\n==== ATTENDANCE REPORT ====");
        System.out.println("Student ID: " + targetStudent.getStudentID());
        System.out.println("Student Name: " + targetStudent.getName());
        System.out.println("Present Days: " + present);
        System.out.println("Absent Days: " + absent);
        System.out.println("Total Classes: " + total);
        System.out.printf("Attendance Percentage: %.1f%%\n", percentage);
        System.out.println("Status: " + statusText);
        System.out.println("===========================");
    }

    //********************************************************
    //  METHOD 5: initSampleData()
    //  Return Type: void
    //  Purpose: Load sample students with data
    //********************************************************
    public void initSampleData()
    {
        // Clear existing data
        studentList.clear();
        attendanceList.clear();

        // Create 7 sample students
        Student s1 = new Student("202505010005", "Dey");
        Student s2 = new Student("202306010072", "Anggi");
        Student s3 = new Student("202505010137", "Mysha");
        Student s4 = new Student("202505010526", "Faiza");
        Student s5 = new Student("202505010458", "Ethar");
        Student s6 = new Student("202505010495", "Awlama");
        Student s7 = new Student("202410010119", "Tasneem");

        // Set attendance data
        s1.setAttendanceData(DEFAULT_TOTAL_CLASSES, 19);  // 95%
        s2.setAttendanceData(DEFAULT_TOTAL_CLASSES, 18);  // 90%
        s3.setAttendanceData(DEFAULT_TOTAL_CLASSES, 20);  // 100%
        s4.setAttendanceData(DEFAULT_TOTAL_CLASSES, 19);  // 95%
        s5.setAttendanceData(DEFAULT_TOTAL_CLASSES, 17);  // 85%
        s6.setAttendanceData(DEFAULT_TOTAL_CLASSES, 20);  // 100%
        s7.setAttendanceData(DEFAULT_TOTAL_CLASSES, 17);  // 85%

        // Add all students to list
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);
        studentList.add(s6);
        studentList.add(s7);

        // Create sample attendance records (20 days each)
        String[] sampleDates = {"01/03/2026", "02/03/2026", "03/03/2026", "04/03/2026",
                "05/03/2026", "06/03/2026", "07/03/2026", "08/03/2026",
                "09/03/2026", "10/03/2026", "11/03/2026", "12/03/2026",
                "13/03/2026", "14/03/2026", "15/03/2026", "16/03/2026",
                "17/03/2026", "18/03/2026", "19/03/2026", "20/03/2026"};

        // For each student, create attendance records based on their present count
        for (Student student : studentList)
        {
            int presentCount = student.getPresentCount();
            for (int i = 0; i < DEFAULT_TOTAL_CLASSES; i++)
            {
                int status = (i < presentCount) ? 1 : 0;
                attendanceList.add(new AttendanceRecords(student.getStudentID(),
                        sampleDates[i], status));
            }
        }

        System.out.println("\n Sample data initialized for 7 students!");
        System.out.println("   Includes students with good and poor attendance");
    }

    //********************************************************
    //  METHOD 6: exitProgram()
    //  Return Type: void
    //  Purpose: Terminate the program
    //********************************************************
    public void exitProgram()
    {
        System.out.println("\n============================================");
        System.out.println("   Program Has Been Terminated.");
        System.out.println("   Thank You for Using Our System!");
        System.out.println("============================================");
    }

    //********************************************************
    //  Method: run
    //  Purpose: Main program loop (Chapter 6 - do-while loop)
    //********************************************************
    public void run()
    {
        int choice;

        do
        {
            displayMainMenu();

            // Input validation for menu choice (Chapter 5 - if-else)
            while (!input.hasNextInt())
            {
                System.out.print(" Invalid! Please enter a number (1-6): ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();  // Consume newline

            // Switch statement for menu options (Chapter 5 - switch)
            switch (choice)
            {
                case 1:
                    addStudent();
                    break;

                case 2:
                    markAttendance();
                    break;

                case 3:
                    viewRecords();
                    break;

                case 4:
                    generateReport();
                    break;

                case 5:
                    initSampleData();
                    break;

                case 6:
                    exitProgram();
                    break;

                default:
                    System.out.println(" Invalid choice! Please enter 1-6.");
            }

        } while (choice != 6);  // Loop until user chooses exit
    }
}

