package com.mycompany.streamingcompany;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SeriesTest {

    private Series series;

    @BeforeEach
    public void setup() {
        series = new Series();

        //Add some test data to use while unit testing
        SeriesModel s1 = new SeriesModel();
        s1.setSeriesId("S001");
        s1.setSeriesName("Test Series 1");
        
        s1.setSeriesAge("12");
        s1.setSeriesNumberOfEpisodes("10");

        SeriesModel s2 = new SeriesModel();
        s2.setSeriesId("S002");
        s2.setSeriesName("Test Series 2");
        s2.setSeriesAge("15");
        
        s2.setSeriesNumberOfEpisodes("20");

        //Add series to the list using a public helper method
        series.addSeriesForTesting(s1);
        series.addSeriesForTesting(s2);
        
    }

    @Test
    public void TestSearchSeries() { //tests if searching for a series works correctly
        SeriesModel found = series.findSeriesById("S001");
        assertNotNull(found, "Series with ID S001 should be found");
        
        assertEquals("Test Series 1", found.getSeriesName());
            assertEquals("12", found.getSeriesAge());
        assertEquals("10", found.getSeriesNumberOfEpisodes());
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel found = series.findSeriesById("INVALID_ID");
        assertNull(found, "Series with invalid ID should not be found");
    }

    @Test
    public void TestUpdateSeries() {
        boolean updated = series.updateSeriesData("S001", "Updated Name", "14", "15");
        assertTrue(updated, "Series should be updated successfully");

        SeriesModel updatedSeries = series.findSeriesById("S001");
        assertNotNull(updatedSeries);
             assertEquals("Updated Name", updatedSeries.getSeriesName());
        assertEquals("14", updatedSeries.getSeriesAge());
         assertEquals("15", updatedSeries.getSeriesNumberOfEpisodes());
    }

    @Test
    public void TestDeleteSeries() {
        boolean deleted = series.deleteSeriesById("S002");
        assertTrue(deleted, "Series S002 should be deleted");

          SeriesModel found = series.findSeriesById("S002");
        assertNull(found, "Deleted series should not be found");
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = series.deleteSeriesById("INVALID_ID");
        assertFalse(deleted, "Deleting a non-existent series should return false");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(series.isValidAgeRestriction("2"));
           assertTrue(series.isValidAgeRestriction("10"));
        assertTrue(series.isValidAgeRestriction("18"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        assertFalse(series.isValidAgeRestriction("1"));   //Age is too low
         assertFalse(series.isValidAgeRestriction("19"));  //Age is too high
        assertFalse(series.isValidAgeRestriction("abc")); //Age is not a number
        assertFalse(series.isValidAgeRestriction(""));    //No age entered empty
         assertFalse(series.isValidAgeRestriction(null));  //Nothing entered
    }
}
