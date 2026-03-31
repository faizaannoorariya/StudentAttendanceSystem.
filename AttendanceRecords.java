//************************************************************
//  AttendanceRecord.java
//  Author: Group 9
//  Date: March 2026
//
//  Represents a single attendance record for a student
//************************************************************

public class AttendanceRecords
{
    // Instance variables
    private String studentID;
    private String date;
    private int status;  // 1 = Present, 0 = Absent

    //********************************************************
    //  Constructor: Sets up a new attendance record
    //********************************************************
    public AttendanceRecords(String studentID, String date, int status)
    {
        this.studentID = studentID;
        this.date = date;
        this.status = status;
    }

    //********************************************************
    //  Getters - Accessor methods
    //********************************************************
    public String getStudentID()
    {
        return studentID;
    }

    public String getDate()
    {
        return date;
    }

    public int getStatus()
    {
        return status;
    }

    //********************************************************
    //  Method: getStatusText
    //  Purpose: Return status as text for display
    //********************************************************
    public String getStatusText()
    {
        if (status == 1)
        {
            return "Present";
        }
        else
        {
            return "Absent";
        }
    }

    //********************************************************
    //  Method: toString
    //  Purpose: Return record information as string
    //********************************************************
    public String toString()
    {
        return date + ": " + getStatusText();
    }
}