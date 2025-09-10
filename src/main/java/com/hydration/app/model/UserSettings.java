package com.hydration.app.model;

import java.util.Arrays;
import java.util.List;

/**
 * Configurações do usuário para o aplicativo de hidratação
 */
public class UserSettings {
    
    private int dailyGoal;          // Meta diária padrão em ml
    private List<Integer> quickButtons; // Valores dos botões de atalho
    private boolean soundEnabled;    // Som habilitado
    private boolean notificationsEnabled; // Notificações habilitadas
    
    public UserSettings() {
        // Valores padrão
        this.dailyGoal = 2000;
        this.quickButtons = Arrays.asList(100, 200, 300, 500);
        this.soundEnabled = true;
        this.notificationsEnabled = true;
    }
    
    public UserSettings(int dailyGoal, List<Integer> quickButtons) {
        this.dailyGoal = dailyGoal;
        this.quickButtons = quickButtons;
        this.soundEnabled = true;
        this.notificationsEnabled = true;
    }
    
    // Getters e Setters
    public int getDailyGoal() { return dailyGoal; }
    public void setDailyGoal(int dailyGoal) { this.dailyGoal = dailyGoal; }
    
    public List<Integer> getQuickButtons() { return quickButtons; }
    public void setQuickButtons(List<Integer> quickButtons) { this.quickButtons = quickButtons; }
    
    public boolean isSoundEnabled() { return soundEnabled; }
    public void setSoundEnabled(boolean soundEnabled) { this.soundEnabled = soundEnabled; }
    
    public boolean isNotificationsEnabled() { return notificationsEnabled; }
    public void setNotificationsEnabled(boolean notificationsEnabled) { this.notificationsEnabled = notificationsEnabled; }
    
    @Override
    public String toString() {
        return String.format("UserSettings{dailyGoal=%d, quickButtons=%s, sound=%b, notifications=%b}", 
                           dailyGoal, quickButtons, soundEnabled, notificationsEnabled);
    }
}
