/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streamingcompany;

/**
 *
 * @author lab_services_student
 */
public class SeriesModel { //declares the different attributes of the series
    
    private String SeriesId;
    private String SeriesName;
    private String SeriesAge;
    private String SeriesNumberOfEpisodes;

    //Constructor
    public SeriesModel() {}

    public SeriesModel(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    //Getters
    public String getSeriesId() {
        return SeriesId; 
    
    }
    
    public String getSeriesName() {
        
        return SeriesName;
    }
    
    
    public String getSeriesAge() { 
        return SeriesAge; 
    }
    
    
    public String getSeriesNumberOfEpisodes() {
        
        return SeriesNumberOfEpisodes; 
    }
    

    //Setters
    public void setSeriesId(String seriesId) {
        this.SeriesId = seriesId; }
    
    
    public void setSeriesName(String seriesName) { 
        this.SeriesName = seriesName;
    }
    
    
    public void setSeriesAge(String seriesAge) {
        
        this.SeriesAge = seriesAge;
    
    }
    
    
    public void setSeriesNumberOfEpisodes(String seriesNumberOfEpisodes) {
        
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
}
