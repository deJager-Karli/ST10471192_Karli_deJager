/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streamingcompany;

/**
 *
 * @author lab_services_student
 */

import java.util.ArrayList;

public class Series {
    ArrayList<SeriesModel> seriesList = new ArrayList<>();

    // Method to Capture a new Series
    public void CaptureSeries(SeriesModel newSeries) {
        seriesList.add(newSeries);
        System.out.println("Series processed successfully!!!");
    }

    // Search for a series by ID
    public void SearchSeries(String searchId) {
        SeriesModel found = findSeriesById(searchId);
        if (found != null) {
            System.out.println("\n---------------------------------------");
            System.out.println("SERIES ID: " + found.getSeriesId());
            System.out.println("SERIES Name: " + found.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + found.getSeriesAge());
            System.out.println("SERIES NUMBER OF EPISODES: " + found.getSeriesNumberOfEpisodes());
            System.out.println("---------------------------------------");
        } else {
            System.out.println("Series with Series ID: " + searchId + " was not found!");
        }
    }

    // Update an existing Series
    public void UpdateSeries(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel seriesToUpdate = findSeriesById(id);

        if (seriesToUpdate == null) {
            System.out.println("Series with ID: " + id + " was not found!");
            return;
        }

        seriesToUpdate.setSeriesName(newName);
        seriesToUpdate.setSeriesAge(newAge);
        seriesToUpdate.setSeriesNumberOfEpisodes(newEpisodes);

        System.out.println("Series updated successfully!");
    }

    // Delete a series
    public void DeleteSeries(String id, String confirm) {
        SeriesModel seriesToDelete = findSeriesById(id);

        if (seriesToDelete == null) {
            System.out.println("Series with ID: " + id + " was not found!");
            return;
        }

        if (confirm.equalsIgnoreCase("y")) {
            seriesList.remove(seriesToDelete);
            System.out.println("Series with Series Id: " + seriesToDelete.getSeriesId() + " WAS deleted!");
        } else {
            System.out.println("Series with Series Id: " + seriesToDelete.getSeriesId() + " WAS NOT deleted!");
        }
    }

    // Generate series report
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series has been added");
            return;
        }

        int count = 1;
        for (SeriesModel series : seriesList) {
            System.out.println("Series " + count);
            System.out.println("-------------------------------");
            System.out.println("SERIES ID: " + series.getSeriesId());
            System.out.println("SERIES NAME: " + series.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
            System.out.println("NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
            System.out.println("-------------------------------");
            count++;
        }
    }

    // Find a series by ID
    public SeriesModel findSeriesById(String seriesId) {
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equalsIgnoreCase(seriesId)) {
                return series;
            }
        }
        return null;
    }

    // Check if a valid age restriction was entered
    public boolean isValidAgeRestriction(String ageStr) {
        if (ageStr == null) return false;
        if (!ageStr.matches("\\d+")) return false;
        int age = Integer.parseInt(ageStr);
        return age >= 2 && age <= 18;
    }

    // Update series data directly (used for unit tests)
    public boolean updateSeriesData(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel series = findSeriesById(id);
        if (series == null) return false;
        if (newName == null || newName.trim().isEmpty()) return false;
        if (!isValidAgeRestriction(newAge)) return false;
        if (newEpisodes == null || newEpisodes.trim().isEmpty()) return false;

        series.setSeriesName(newName);
        series.setSeriesAge(newAge);
        series.setSeriesNumberOfEpisodes(newEpisodes);
        return true;
    }

    // Delete series by ID directly (used for unit tests)
    public boolean deleteSeriesById(String id) {
        SeriesModel series = findSeriesById(id);
        if (series == null) return false;
        seriesList.remove(series);
        return true;
    }
    // Helper method for unit testing that safely adds a SeriesModel to the list
public void addSeriesForTesting(SeriesModel model) {
    this.seriesList.add(model);
}

}
