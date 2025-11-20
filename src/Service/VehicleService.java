package Service;

import config.DbConfig;
import entity.Customer;

import entity.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VehicleService {
    public void addVehicle(Vehicle vehicle) throws SQLException {

        String sql = "INSERT INTO vehicles(customer_id, number_plate, model) VALUES (?, ?, ?)";

        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicle.getCustomerId());
            ps.setString(2, vehicle.getNumberPlate());
            ps.setString(3, vehicle.getModel());

            ps.executeUpdate();
        }
    }
}
