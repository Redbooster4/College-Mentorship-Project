package com.college.mentorship;
import java.sql.*;

public class Search {
    public static void SearchCaller(int id)
    {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String pass = "password";
        try(Connection conn = DriverManager.getConnection(url, user,pass))
        {
            SearchStudent(conn, id);
        }
        catch(SQLException e)
        {
            System.out.println("Database Error - "+e.getMessage());
        }
    }
    public static void SearchStudent(Connection conn, int id)
    {
        String query = "SELECT*FROM student WHERE id="+id+";";
        try(Statement st = conn.createStatement();
            ResultSet r = st.executeQuery(query))
        {
            System.out.println("\nPrinting Mentoring Record :- \n");
            System.out.printf("%-7s %-20s %-15s %-10s %-10s %-30s%n",
                    "ID", "Name", "Branch", "Year", "Contact", "Email");
            System.out.println("--------------------------------------------------------------------------");
            while(r.next())
            {
                int Id = r.getInt("id");
                String name = r.getString("name");
                String branch = r.getString("branch");
                String year = r.getString("year_of_admission");
                String email = r.getString("email1");

                System.out.printf("%-5d %-20s %-15s %-10s %-30s%n",
                        Id, name, branch, year, email);
            }
        }
        catch(SQLException e)
        {
            System.out.println("Could'nt fetch data : "+e.getMessage());
        }
    }
    public void SearchStudent(String name)
    {

    }
}
