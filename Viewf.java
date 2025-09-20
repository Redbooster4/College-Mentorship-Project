package com.college.mentorship;
import java.sql.*;

public class Viewf
{
    public static void view_caller()
    {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String pass = "password";
        try(Connection conn = DriverManager.getConnection(url, user,pass))
        {
            view_form(conn);
        }
        catch(SQLException e)
        {
            System.out.println("Database Error - "+e.getMessage());
        }
    }
    public static void view_form(Connection conn)
    {
        String query = "SELECT*FROM student";
        try(Statement st = conn.createStatement();
            ResultSet r = st.executeQuery(query))
        {
            System.out.println("\nPrinting Mentoring Record :- ");
            while(r.next())
            {
                int id = r.getInt("student_id");
                String yoa = r.getString("year_of_admission");
                String toa = r.getString("type_of_admission");
                String branch = r.getString("branch");
                String name = r.getString("name");
                String contact1 = r.getString("contact_no1");
                String contact2 = r.getString("contact_no2");
                String landline1 = r.getString("landline_no1");
                String landline2 = r.getString("landline_no2");
                String e1 = r.getString("email1");
                String e2 = r.getString("email2");
                String dob = r.getString("date_of_birth");
                String address = r.getString("current_address");
                String hostel_travel = r.getString("hostel_or_travel");
                String hobbies = r.getString("hobbies");
                String mentor = r.getString("mentor_name");
                String ach = r.getString("achievements");
                System.out.println("Student index = "+id);
                System.out.println("Year of Admission: "+yoa);
                System.out.println("Type of Admission: "+toa);
                System.out.println("Branch: "+branch);
                System.out.println("Name: "+name);
                System.out.println("Contact 1: "+contact1);
                System.out.println("Contact 2: "+contact2);
                System.out.println("Landline 1: "+landline1);
                System.out.println("Landline 2: "+landline2);
                System.out.println("Email 1: "+e1);
                System.out.println("Email 2: "+e2);
                System.out.println("Date of Birth: "+dob);
                System.out.println("Current Address: "+address);
                System.out.println("Current Stay: "+hostel_travel);
                System.out.println("Hobbies: "+hobbies);
                System.out.println("Mentor Name: "+mentor);
                System.out.println("Achievements: "+ach);
                System.out.println("\n");
            }
        }
        catch(SQLException e)
        {
            System.out.println("Could'nt fetch data : "+e.getMessage());
        }
    }
}
