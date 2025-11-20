import Service.BillingService;
import entity.Customer;
import entity.Vehicle;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();
        while (true) {
            try {
                System.out.println("1.Add Customer with vehicle \n2.Generate Invoice \n3.Show Invoice \n4.Exit");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        sc.nextLine();
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Phone Number: ");
                        String phone = sc.nextLine();
                        service.customerService.addCustomer(new Customer(0, name, phone));

                        Customer customerBasedOnNumber =service.customerService.getCustomerBasedOnNumber(phone);
                        System.out.println("Enter Vehicle Number: ");
                        String vehicleNum=sc.nextLine();
                        System.out.println("Enter Vehicle Model: ");
                        String model=sc.nextLine();
                        service.vehicleService.addVehicle(new Vehicle(0, customerBasedOnNumber.getId(), vehicleNum, model));

                        System.out.println("Customer and Vehicle Added Successfully!");
                        break;

                    case 2:
                        System.out.println("Enter Customer ID:");
                        int cid = sc.nextInt();

                        System.out.println("Enter Vehicle ID:");
                        int vid = sc.nextInt();

                        System.out.println("Enter number of services:");
                        int n = sc.nextInt();

                        List<Integer> sids = new ArrayList<>();
                        for (int i = 0; i < n; i++) {
                            System.out.println("Enter service ID:");
                            sids.add(sc.nextInt());
                        }

                        service.createInvoice(cid, vid, sids);
                        break;

                    case 3:
                        service.showAllInvoices();
                        break;

                    case 4:
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Not a Valid Choice");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); // CLEAR INVALID INPUT
            }
        }
    }
}