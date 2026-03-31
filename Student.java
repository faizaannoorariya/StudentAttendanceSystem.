//************************************************************
//  Student.java
//  Author: Group 9
//  Date: March 2026
//
//  Represents a student with ID, name, and attendance records
//************************************************************

public class Student
{
    // Instance variables
    private String studentID;
    private String name;
    private int totalClasses;
    private int presentCount;

    //********************************************************
    //  Constructor: Sets up a new student with ID and name
    //********************************************************
    public Student(String studentID, String name)
    {
        this.studentID = studentID;
        this.name = name;
        this.totalClasses = 0;
        this.presentCount = 0;
    }

    //********************************************************
    //  Method: markAttendance
    //  Purpose: Record attendance for this student
    //  Parameters: isPresent (boolean) - true if present
    //  Return: void
    //********************************************************
    public void markAttendance(boolean isPresent)
    {
        totalClasses++;
        if (isPresent)
        {
            presentCount++;
        }
    }

    //********************************************************
    //  Method: setAttendanceData
    //  Purpose: Set attendance data manually (for sample data)
    //  Parameters: total, present
    //  Return: void
    //********************************************************
    public void setAttendanceData(int totalClasses, int presentCount)
    {
        this.totalClasses = totalClasses;
        this.presentCount = presentCount;
    }

    //********************************************************
    //  Method: getAttendancePercentage
    //  Purpose: Calculate attendance percentage
    //  Return: double - percentage value
    //********************************************************
    public double getAttendancePercentage()
    {
        if (totalClasses == 0)
        {
            return 0.0;
        }
        return (presentCount * 100.0) / totalClasses;
    }

    //********************************************************
    //  Method: getStatus
    //  Purpose: Determine status based on percentage
    //  Return: String - "Excellent", "Good", or "Low"
    //********************************************************
    public String getStatus()
    {
        double percentage = getAttendancePercentage();

        if (percentage >= 80)
        {
            return "Excellent";
        }
        else if (percentage >= 70)
        {
            return "Good";
        }
        else
        {
            return "Low";
        }
    }

    //********************************************************
    //  Getters - Accessor methods
    //********************************************************
    public String getStudentID()
    {
        return studentID;
    }

    public String getName()
    {
        return name;
    }

    public int getTotalClasses()
    {
        return totalClasses;
    }

    public int getPresentCount()
    {
        return presentCount;
    }

    //********************************************************
    //  Method: toString
    //  Purpose: Return student information as string
    //********************************************************
    public String toString()
    {
        return studentID + " | " + name + " | Total: " + totalClasses +
                " | Present: " + presentCount + " | " +
                String.format("%.1f", getAttendancePercentage()) + "%";
    }
}
