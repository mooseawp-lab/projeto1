package com.hydration.app.service;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

/**
 * Serviço responsável pelo controle de tempo e reset diário
 */
public class TimerService {
    
    private Timeline dailyResetTimer;
    private LocalDate lastKnownDate;
    private Runnable onDailyResetCallback;
    private Runnable onPeriodicUpdateCallback;
    
    public TimerService() {
        this.lastKnownDate = LocalDate.now();
    }
    
    /**
     * Inicia o serviço de timer
     */
    public void start() {
        setupDailyResetTimer();
        setupPeriodicUpdateTimer();
    }
    
    /**
     * Para o serviço de timer
     */
    public void stop() {
        if (dailyResetTimer != null) {
            dailyResetTimer.stop();
        }
    }
    
    /**
     * Configura callback para reset diário
     */
    public void setOnDailyReset(Runnable callback) {
        this.onDailyResetCallback = callback;
    }
    
    /**
     * Configura callback para atualizações periódicas
     */
    public void setOnPeriodicUpdate(Runnable callback) {
        this.onPeriodicUpdateCallback = callback;
    }
    
    /**
     * Configura timer para reset diário à meia-noite
     */
    private void setupDailyResetTimer() {
        // Calcular tempo até próxima meia-noite
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextMidnight = now.toLocalDate().plusDays(1).atStartOfDay();
        long secondsUntilMidnight = now.until(nextMidnight, ChronoUnit.SECONDS);
        
        System.out.println("Próximo reset em " + secondsUntilMidnight + " segundos");
        
        // Timer que executa à meia-noite e depois a cada 24 horas
        dailyResetTimer = new Timeline(
            new KeyFrame(Duration.seconds(secondsUntilMidnight), e -> {
                performDailyReset();
                // Reconfigurar para executar a cada 24 horas
                dailyResetTimer.stop();
                setupDailyResetTimer();
            })
        );
        dailyResetTimer.play();
    }
    
    /**
     * Configura timer para atualizações periódicas (a cada 1 minuto)
     */
    private void setupPeriodicUpdateTimer() {
        Timeline periodicTimer = new Timeline(
            new KeyFrame(Duration.minutes(1), e -> {
                checkForDateChange();
                if (onPeriodicUpdateCallback != null) {
                    onPeriodicUpdateCallback.run();
                }
            })
        );
        periodicTimer.setCycleCount(Timeline.INDEFINITE);
        periodicTimer.play();
    }
    
    /**
     * Verifica se houve mudança de data
     */
    private void checkForDateChange() {
        LocalDate currentDate = LocalDate.now();
        if (!currentDate.equals(lastKnownDate)) {
            System.out.println("Detectada mudança de data: " + lastKnownDate + " -> " + currentDate);
            lastKnownDate = currentDate;
            performDailyReset();
        }
    }
    
    /**
     * Executa o reset diário
     */
    private void performDailyReset() {
        System.out.println("Executando reset diário às " + LocalTime.now());
        
        if (onDailyResetCallback != null) {
            onDailyResetCallback.run();
        }
        
        // Atualizar data conhecida
        lastKnownDate = LocalDate.now();
    }
    
    /**
     * Verifica se é um novo dia desde a última verificação
     */
    public boolean isNewDay() {
        LocalDate currentDate = LocalDate.now();
        return !currentDate.equals(lastKnownDate);
    }
    
    /**
     * Calcula tempo restante até próxima meia-noite
     */
    public String getTimeUntilMidnight() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextMidnight = now.toLocalDate().plusDays(1).atStartOfDay();
        long secondsUntilMidnight = now.until(nextMidnight, ChronoUnit.SECONDS);
        
        long hours = secondsUntilMidnight / 3600;
        long minutes = (secondsUntilMidnight % 3600) / 60;
        
        return String.format("%02d:%02d", hours, minutes);
    }
}
