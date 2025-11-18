import java.sql.*;
import java.util.*;

public class Main {
    public static final String URL="jdbc:mysql://localhost:3306/Salary";
    public static final String username="root";
    public static final String pass="Ruhi@2004";

    public static void main(String[] args){
        try(Connection conn=DriverManager.getConnection(URL, username, pass);
        Statement st=conn.createStatement())
        {
            create(st,"Ruhi",0);
            System.out.println();
            update(st,9,"Ruby",0);
            System.out.println();
            delete(st,9);
            
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
    public static void create(Statement st,String name,int s) throws SQLException
    {
        String q="INSERT INTO employees (name,salary) VALUES ('"+name+"',"+s+")";
        st.executeUpdate(q);
        read(st);
        System.out.println("Created record");
    }
    public static void read(Statement st)throws SQLException
    {
        String q="SELECT * FROM employees";
        ResultSet rs=st.executeQuery(q);
        System.out.println("id\tName\t\tSalary");
        while(rs.next())
        {
            System.out.println(rs.getInt("id")+"\t"+
                                rs.getString("name")+"\t"+
                                rs.getInt("salary"));
        }
    }
    public static void update(Statement st,int id,String name,int s)throws SQLException
    {
        String q="UPDATE employees SET name='"+name+"' ,salary="+s+" WHERE id ="+id;
        st.executeUpdate(q);
        read(st);
        System.out.println("Updated record");
    }
    public static void delete(Statement st,int id)throws SQLException
    {
        String q="DELETE FROM employees WHERE id ="+id;
        st.executeUpdate(q);
        read(st);
        System.out.println("Deleted record");
    }
}


// CREATE DATABASE Salary;
// USE Salary;

// CREATE TABLE employees (
//     id INT AUTO_INCREMENT PRIMARY KEY,
//     name VARCHAR(100),
//     salary INT
// );

// javac -cp ".:mysql-connector-j-x.x.x.jar" Main.java
// java -cp ".;mysql-connector-j-x.x.x.jar" Main
