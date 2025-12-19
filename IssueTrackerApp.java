package com.company.issuetracker.main;

import java.util.Scanner;

import com.company.issuetracker.model.Bug;
import com.company.issuetracker.model.BugStatus;
import com.company.issuetracker.service.BugService;

public class IssueTrackerApp {

    public static void main(String[] args) {

        BugService service = new BugService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ISSUE TRACKING SYSTEM ---");
            System.out.println("1. Create Bug");
            System.out.println("2. View Bugs");
            System.out.println("3. Update Bug Status");
            System.out.println("4. Assign Bug");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Bug ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    service.addBug(new Bug(id, title, desc));
                    break;

                case 2:
                    service.viewAllBugs();
                    break;

                case 3:
                    System.out.print("Bug ID: ");
                    int bid = sc.nextInt();
                    System.out.println("1.OPEN  2.IN_PROGRESS  3.CLOSED");
                    int s = sc.nextInt();
                    service.updateBugStatus(bid, BugStatus.values()[s - 1]);
                    break;

                case 4:
                    System.out.print("Bug ID: ");
                    int assignId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Assign To: ");
                    String name = sc.nextLine();
                    service.assignBug(assignId, name);
                    break;

                case 5:
                    System.out.print("Bug ID: ");
                    service.deleteBug(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
