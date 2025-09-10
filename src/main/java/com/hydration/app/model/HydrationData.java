package com.hydration.app.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Classe principal que gerencia todos os dados de hidratação
 */
public class HydrationData {
    
    private UserSettings settings;
    private Map<LocalDate, DayRecord> dailyRecords;
    
    public HydrationData() {
        this.settings = new UserSettings();
        this.dailyRecords = new HashMap<>();
    }
    
    /**
     * Obtém o registro do dia atual, criando um novo se necessário
     */
    public DayRecord getTodayRecord() {
        LocalDate today = LocalDate.now();
        return dailyRecords.computeIfAbsent(today, 
            date -> new DayRecord(date, settings.getDailyGoal()));
    }
    
    /**
     * Obtém registro de uma data específica
     */
    public DayRecord getRecord(LocalDate date) {
        return dailyRecords.get(date);
    }
    
    /**
     * Adiciona água ao registro de hoje
     */
    public void addWaterToday(int amount) {
        getTodayRecord().addWater(amount);
    }
    
    /**
     * Obtém registros dos últimos N dias
     */
    public List<DayRecord> getLastDaysRecords(int days) {
        LocalDate today = LocalDate.now();
        return dailyRecords.entrySet().stream()
            .filter(entry -> entry.getKey().isAfter(today.minusDays(days)) || 
                           entry.getKey().equals(today))
            .map(Map.Entry::getValue)
            .sorted((a, b) -> a.getDate().compareTo(b.getDate()))
            .collect(Collectors.toList());
    }
    
    /**
     * Remove registros antigos (mais de X dias)
     */
    public void cleanOldRecords(int keepDays) {
        LocalDate cutoffDate = LocalDate.now().minusDays(keepDays);
        dailyRecords.entrySet().removeIf(entry -> entry.getKey().isBefore(cutoffDate));
    }
    
    /**
     * Verifica se precisa fazer reset diário (mudança de data)
     */
    public boolean needsDailyReset() {
        LocalDate today = LocalDate.now();
        // Se não tem registro de hoje, precisa de reset
        return !dailyRecords.containsKey(today);
    }
    
    // Getters e Setters
    public UserSettings getSettings() { return settings; }
    public void setSettings(UserSettings settings) { this.settings = settings; }
    
    public Map<LocalDate, DayRecord> getDailyRecords() { return dailyRecords; }
    public void setDailyRecords(Map<LocalDate, DayRecord> dailyRecords) { this.dailyRecords = dailyRecords; }
    
    @Override
    public String toString() {
        return String.format("HydrationData{settings=%s, records=%d days}", 
                           settings, dailyRecords.size());
    }
}
