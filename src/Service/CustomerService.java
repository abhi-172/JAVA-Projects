package Service;

import config.DbConfig;
import entity.Customer;

import java.sql.*;

public class CustomerService {
       public void addCustomer(Customer customer) throws SQLException
       {    //connection ka obj
           Connection con = DbConfig.getConnection();

           PreparedStatement ps = con.prepareStatement("INSERT INTO customers(name,phone) VALUES(?,?)");
           ps.setString(1, customer.getName());
           ps.setString(2,customer.getPhone());
           ps.executeUpdate();
           ps.close();
           con.close();
       }

       public Customer getCustomerBasedOnNumber(String number) throws SQLException
       {
           Customer customer = new Customer();
           Connection con= DbConfig.getConnection();
           Statement st = con.createStatement();
           ResultSet rs= st.executeQuery("Select * from customers where phone ="+number);
           while(rs.next())
           {
               customer=new  Customer(rs.getInt("id") ,
                       rs.getString("name"),
                       rs.getString("phone"));
           }
           return customer;
       }
}
