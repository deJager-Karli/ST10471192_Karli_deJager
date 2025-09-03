/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.streamingcompany;

/**
 *
 * @author lab_services_student
 */
import java.util.Scanner;
public class StreamingCompany {

   public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Series mySeries = new Series();  //declares a new series option

    while (true) {
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String Chosen = input.nextLine();

        if (Chosen.equals("1")) {
            System.out.println("Please select one of the following menu items:\n"
                    + "(1) Capture a new series.\n"
                    + "(2) Search for a series.\n"
                    + "(3) Update Series age restriction\n"
                    + "(4) Delete a series.\n"
                    + "(5) Print series report - 2025\n"
                    + "(6) Exit Application.");
            String Option = input.nextLine(); // takes the users answer as input

            if (Option.equals("1")) { // Capture a new series
                SeriesModel newSeries = new SeriesModel();

                System.out.println("CAPTURE A NEW SERIES"
                        + "\n*************************");
                System.out.print("Enter the Series ID: ");
                newSeries.setSeriesId(input.nextLine());

                System.out.print("Enter the Series Name: ");
                newSeries.setSeriesName(input.nextLine());

                int age = 0;
                boolean CorrectAge = false;
                boolean firstAttempt = true;

                while (!CorrectAge) {
                    if (firstAttempt) {
                        System.out.print("Enter the Series Age Restriction: ");
                        firstAttempt = false;
                    } else {
                        System.out.print("Please re-enter the series age: ");
                    }

                    newSeries.setSeriesAge(input.nextLine());

                    if (mySeries.isValidAgeRestriction(newSeries.getSeriesAge())) {
                        CorrectAge = true;
                        age = Integer.parseInt(newSeries.getSeriesAge());
                    } else {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                }

                newSeries.setSeriesAge(String.valueOf(age));

                System.out.print("Enter the Number of Episodes for " + newSeries.getSeriesName() + ": ");
                newSeries.setSeriesNumberOfEpisodes(input.nextLine());

                mySeries.CaptureSeries(newSeries); // pass object to Series method

            } else if (Option.equals("2")) { // Search
                System.out.print("Enter the Series ID to search: ");
                String searchId = input.nextLine();
                mySeries.SearchSeries(searchId);

            } else if (Option.equals("3")) { // Update
                System.out.print("Enter the Series ID to update: ");
                String updateId = input.nextLine();

                System.out.print("Enter the Series Name: ");
                String newName = input.nextLine();

                String newAge;
                boolean validAge = false;
                do {
                    System.out.print("Enter the Age Restriction: ");
                    newAge = input.nextLine();
                    if (mySeries.isValidAgeRestriction(newAge)) {
                        validAge = true;
                    } else {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                } while (!validAge);

                System.out.print("Enter new Number of Episodes: ");
                String newEpisodes = input.nextLine();

                mySeries.UpdateSeries(updateId, newName, newAge, newEpisodes);

            } else if (Option.equals("4")) { // Delete
                System.out.print("Enter the Series ID to delete: ");
                String deleteId = input.nextLine();
                System.out.print("Are you sure you want to delete series " + deleteId + "? Yes (y) to delete: ");
                String confirm = input.nextLine();
                mySeries.DeleteSeries(deleteId, confirm);

            } else if (Option.equals("5")) { // Report
                mySeries.SeriesReport();

            } else if (Option.equals("6")) { // Exit
                System.exit(0);
            }
        } else {
            System.exit(0);
        }
        System.out.println("-------------------------------");
    }
   }
}
