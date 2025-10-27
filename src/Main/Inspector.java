package Main;

import config.config;
import java.util.Scanner;

public class Inspector {

    Scanner sc = new Scanner(System.in);
    config conf = new config();

    public static void viewviolation() {
        String violationQuery = "SELECT * FROM tbl_violation";
        String[] violationHeaders = {"c_id", "vr_id", "w_id", "v_violation", "v_date", "v_time", "v_punishment"};
        String[] violationColumns = {"cid", "vrid", "wid", "vn", "date", "tm", "psh"};
        config conf = new config();
        conf.viewRecords(violationQuery, violationHeaders, violationColumns);
    }

    public void Inspector() {

        System.out.println("WELCOME TO INSPECTOR DASHBOARD");
        System.out.println("1. Add Violation");
        System.out.println("2. View Violation ");
        System.out.println("3. Update Violation");
        System.out.println("4. Update Violation Report");
        System.out.println("Enter your choice: ");
        int sec = sc.nextInt();
        switch (sec) {

            case 1:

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

        }
    }
}
