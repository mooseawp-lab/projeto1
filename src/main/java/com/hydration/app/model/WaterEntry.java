package com.hydration.app.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;

import java.time.LocalTime;

/**
 * Representa uma entrada individual de consumo de água
 */
public class WaterEntry {
    
    @JsonSerialize(using = LocalTimeSerializer.class)
    @JsonDeserialize(using = LocalTimeDeserializer.class)
    @JsonFormat(pattern = "HH:mm")
    private LocalTime time;
    
    private int amount; // quantidade em ml
    
    public WaterEntry() {}
    
    public WaterEntry(LocalTime time, int amount) {
        this.time = time;
        this.amount = amount;
    }
    
    // Getters e Setters
    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
    
    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
    
    @Override
    public String toString() {
        return String.format("WaterEntry{time=%s, amount=%d ml}", time, amount);
    }
}
