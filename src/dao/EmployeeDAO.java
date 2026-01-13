package dao;

import java.sql.*;
import model.Employee;
import util.DBConnecttion;

public class EmployeeDAO {

    
    public void addEmployee(Employee emp){
        try (Connection con = DBConnecttion.getConnection()){
            String sql = "insert into employee values (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,emp.getEmpId());
            ps.setString(2,emp.getName());
            ps.setString(3,emp.getDepartment());
            ps.setDouble(4,emp.getSalary());
            ps.executeUpdate();
            System.out.println("Employee added successfully");


        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void viewEmployee(){
        try(Connection con = DBConnecttion.getConnection()){
            String sql = "select * from employee";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(rs.getInt("emp_id")+" "+rs.getString("name")+" "+rs.getString("department")+" "+rs.getDouble("salary"));


            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void updateSalary(int empId,double salary){
        try(Connection con = DBConnecttion.getConnection()){
            String sql = "update employee set salary = ? where emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(2,empId);
            ps.setDouble(1,salary);
            ps.executeUpdate();
            System.out.println("Salary Updated");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    public void deleteEmployee(int empId){
        try(Connection con = DBConnecttion.getConnection()){
            String sql= "delete from employee where emp_id =?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,empId);
            ps.executeUpdate();
            System.out.println("Employee deleted");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }



    
}
