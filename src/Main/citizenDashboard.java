/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import config.config;
import java.util.Scanner;

/**
 *
 * @author PC 3
 */
public class citizenDashboard {
    
        config conf = new config();
        Scanner sc = new Scanner(System.in);

    
    public  void viewUsers() {
        String usersQuery = "SELECT * FROM tbl_users";
        String[] usersHeaders = {"id", "name", "age", "adrs", "contact", "email", "type"};
        String[] usersColumns = {"u_id", "u_name", "u_age", "u_address", "u_contact", "u_email", "u_type"};
        config conf = new config();
        conf.viewRecords(usersQuery, usersHeaders, usersColumns);
    }

    public  void viewtable() {
        String tableQuery = "SELECT * FROM tbl_event";
        String[] tableHeaders = {"ed", "uid", "name", "duration", "max", "price"};
        String[] tableColumns = {"e_id", "u_id", "e_name", "e_duration", "e_duration", "e_price"};
        config conf = new config();
        conf.viewRecords(tableQuery, tableHeaders, tableColumns);
    }

    public  void viewviolation() {
        String violationQuery = "SELECT * FROM tbl_violation";
        String[] violationHeaders = {"c_id", "vr_id", "w_id", "v_violation", "v_date", "v_time", "v_punishment"};
        String[] violationColumns = {"cid", "vrid", "wid", "vn", "date", "tm", "psh"};
        config conf = new config();
        conf.viewRecords(violationQuery, violationHeaders, violationColumns);
    }

    public void dashCitizen() {

        //int answer, option, choice, click, age, userid, edu, emax, eprice;
        //String nm, adrs, contact, email, pass, ename;
        //char cont;
        System.out.println("WELCOME TO CITIZEN DASHBOARD");

        System.out.println("1. Book the Court ");
        System.out.println("2. Update Booking ");
        System.out.println("3. View Bookings");
        System.out.println("4. Report a Violation");
        System.out.println("5. View Violation Report");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:

                viewUsers();

                System.out.println("Enter ID:");
                int userid = sc.nextInt();
                System.out.println("Enter Event Name:");
                String ename = sc.next();
                System.out.println("Enter Event Duration:");
                int edu = sc.nextInt();
                System.out.println("Enter Maximum Number of People:");
                int emax = sc.nextInt();
                System.out.println("Enter Price:");
                int eprice = sc.nextInt();

                System.out.println("Do you want to proceed(Y/N)?: ");
                String cont = sc.nextLine();

                while (cont == "y" || cont == "Y") {

                    String sql = "INSERT INTO tbl_event(u_id, e_name, e_duration, e_max, e_price) VALUES (?, ?, ?, ?, ?)";
                    conf.addRecord(sql, userid, ename, edu, emax, eprice);

                    System.out.println("Enter user ID: ");
                    int bid = sc.nextInt();
                    System.out.println("Enter event ID: ");
                    int eid = sc.nextInt();
                    System.out.println("Enter event date: ");
                    int date = sc.nextInt();
                    System.out.println("Enter the time of the event: ");
                    int tm = sc.nextInt();
                    System.out.println("Enter the amount: ");
                    int amt = sc.nextInt();
                    System.out.println("Enter mode of payment: ");
                    String mod = sc.next();
                    System.out.println("Enter transaction ID: ");
                    int tid = sc.nextInt();

                    sql = "INSERT INTO tbl_booking(u_id, e_id, b_date, b_time, b_amount, b_mod, b_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
                    conf.addRecord(sql, bid, eid, date, tm, amt, mod, tid, "PENDING");

                }

                break;

            case 2:
                viewtable();

                break;

            case 3:

                System.out.println("Enter COMPLAINANT ID: ");
                int cid = sc.nextInt();
                System.out.println("Enter VIOLATOR ID: ");
                int vrid = sc.nextInt();
                System.out.println("Enter WITNESS ID: ");
                int wid = sc.nextInt();
                System.out.println("Enter violation: ");
                String vn = sc.next();
                System.out.println("Enter date: ");
                int date = sc.nextInt();
                System.out.println("Enter time: ");
                int tm = sc.nextInt();
                System.out.println("Enter punishment: ");
                String psh = sc.next();

                String sql = "INSERT INTO tbl_violation(c_id, vr_id, w_id, v_violation, v_date, v_time, v_punishment, v_status) VALUES (?, ?, ?, ?, ?, ? ,? ,?)";
                conf.addRecord(sql, cid, vrid, wid, vn, date, tm, psh, "PENDING");

                break;

            case 4:
                viewviolation();

                break;
        }

    }
    
}
