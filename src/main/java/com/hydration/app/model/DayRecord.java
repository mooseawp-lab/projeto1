package com.hydration.app.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa o registro de consumo de água de um dia específico
 */
public class DayRecord {
    
    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    
    private int consumed; // ml consumidos no dia
    private int goal;     // meta do dia em ml
    private List<WaterEntry> entries; // registros de horários
    
    public DayRecord() {
        this.entries = new ArrayList<>();
    }
    
    public DayRecord(LocalDate date, int goal) {
        this.date = date;
        this.goal = goal;
        this.consumed = 0;
        this.entries = new ArrayList<>();
    }
    
    /**
     * Adiciona uma entrada de consumo de água
     */
    public void addWater(int amount) {
        this.consumed += amount;
        this.entries.add(new WaterEntry(LocalTime.now(), amount));
    }
    
    /**
     * Verifica se a meta foi atingida
     */
    @JsonIgnore
    public boolean isGoalReached() {
        return consumed >= goal;
    }
    
    /**
     * Retorna o percentual de progresso (0-100)
     */
    @JsonIgnore
    public double getProgressPercentage() {
        if (goal == 0) return 0.0;
        return Math.min(100.0, (double) consumed / goal * 100);
    }
    
    // Getters e Setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public int getConsumed() { return consumed; }
    public void setConsumed(int consumed) { this.consumed = consumed; }
    
    public int getGoal() { return goal; }
    public void setGoal(int goal) { this.goal = goal; }
    
    public List<WaterEntry> getEntries() { return entries; }
    public void setEntries(List<WaterEntry> entries) { this.entries = entries; }
    
    @Override
    public String toString() {
        return String.format("DayRecord{date=%s, consumed=%d, goal=%d, entries=%d}", 
                           date, consumed, goal, entries.size());
    }
}
