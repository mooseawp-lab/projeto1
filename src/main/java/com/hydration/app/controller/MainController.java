package com.hydration.app.controller;

import com.hydration.app.model.DayRecord;
import com.hydration.app.model.HydrationData;
import com.hydration.app.service.DataService;
import com.hydration.app.service.TimerService;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Controller principal da interface gráfica
 */
public class MainController implements Initializable {

    @FXML private Label dateLabel;
    @FXML private Label greetingLabel;
    @FXML private Label progressLabel;
    @FXML private Label percentageLabel;
    @FXML private Label todayStatsLabel;
    @FXML private Label weekStatsLabel;
    @FXML private Label goalLabel;
    @FXML private ProgressBar progressBar;
    @FXML private VBox waterGlass;
    @FXML private VBox waterLevel;
    @FXML private Button btn100, btn200, btn300, btn500;
    @FXML private Button historyButton, settingsButton;

    private DataService dataService;
    private TimerService timerService;
    private Timeline updateTimer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Inicializar serviços
        dataService = new DataService();
        timerService = new TimerService();
        
        // Configurar callbacks do timer
        timerService.setOnDailyReset(() -> {
            System.out.println("Reset diário executado!");
            updateInterface();
        });
        timerService.setOnPeriodicUpdate(this::updateInterface);
        
        // Iniciar serviço de timer
        timerService.start();
        
        // Configurar timer para atualizar interface periodicamente
        setupUpdateTimer();
        
        // Atualizar interface inicial
        updateInterface();
        updateButtonLabels();
        
        System.out.println("Interface inicializada");
    }

    /**
     * Configura timer para atualizar a interface periodicamente
     */
    private void setupUpdateTimer() {
        updateTimer = new Timeline(new KeyFrame(Duration.seconds(30), e -> updateInterface()));
        updateTimer.setCycleCount(Timeline.INDEFINITE);
        updateTimer.play();
    }

    /**
     * Atualiza toda a interface com dados atuais
     */
    private void updateInterface() {
        Platform.runLater(() -> {
            updateDateAndGreeting();
            updateProgress();
            updateStats();
            updateWaterGlass();
        });
    }

    /**
     * Atualiza data e saudação
     */
    private void updateDateAndGreeting() {
        LocalDate today = LocalDate.now();
        String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
        String formattedDate = dayOfWeek + ", " + 
                              today.format(DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy", new Locale("pt", "BR")));
        
        dateLabel.setText(formattedDate);
        
        // Saudação baseada na hora
        int hour = java.time.LocalTime.now().getHour();
        String greeting;
        if (hour < 12) {
            greeting = "Bom dia! Que tal começar hidratado? 💧";
        } else if (hour < 18) {
            greeting = "Boa tarde! Continue bebendo água! 💧";
        } else {
            greeting = "Boa noite! Não esqueça da hidratação! 💧";
        }
        greetingLabel.setText(greeting);
    }

    /**
     * Atualiza informações de progresso
     */
    private void updateProgress() {
        HydrationData hydrationData = dataService.getHydrationData();
        DayRecord today = hydrationData.getTodayRecord();
        
        // Atualizar labels de progresso
        progressLabel.setText(String.format("%d ml / %d ml", today.getConsumed(), today.getGoal()));
        percentageLabel.setText(String.format("%.0f%%", today.getProgressPercentage()));
        goalLabel.setText(String.format("%d ml", today.getGoal()));
        
        // Atualizar barra de progresso
        progressBar.setProgress(today.getProgressPercentage() / 100.0);
        
        // Atualizar estatísticas de hoje
        todayStatsLabel.setText(String.format("%.0f%%", today.getProgressPercentage()));
    }

    /**
     * Atualiza estatísticas da semana
     */
    private void updateStats() {
        HydrationData hydrationData = dataService.getHydrationData();
        List<DayRecord> lastWeek = hydrationData.getLastDaysRecords(7);
        
        // Calcular quantos dias atingiram a meta
        long daysWithGoal = lastWeek.stream()
                                   .mapToLong(record -> record.isGoalReached() ? 1 : 0)
                                   .sum();
        
        weekStatsLabel.setText(String.format("%d/7 dias", daysWithGoal));
    }

    /**
     * Atualiza visualização do copo d'água
     */
    private void updateWaterGlass() {
        HydrationData hydrationData = dataService.getHydrationData();
        DayRecord today = hydrationData.getTodayRecord();
        
        // Calcular altura da água baseada na porcentagem
        double percentage = Math.min(today.getProgressPercentage(), 100.0);
        double waterHeight = (percentage / 100.0) * 150; // 150 é a altura máxima do copo
        
        waterLevel.setPrefHeight(waterHeight);
        waterLevel.setMaxHeight(waterHeight);
    }

    /**
     * Atualiza os labels dos botões com os valores das configurações
     */
    private void updateButtonLabels() {
        HydrationData hydrationData = dataService.getHydrationData();
        List<Integer> buttonValues = hydrationData.getSettings().getQuickButtons();
        
        if (buttonValues.size() >= 4) {
            btn100.setText("+" + buttonValues.get(0) + "ml");
            btn200.setText("+" + buttonValues.get(1) + "ml");
            btn300.setText("+" + buttonValues.get(2) + "ml");
            btn500.setText("+" + buttonValues.get(3) + "ml");
        }
    }

    // Métodos de ação dos botões
    @FXML
    private void add100ml() {
        addWaterFromButton(0); // Primeiro botão
    }

    @FXML
    private void add200ml() {
        addWaterFromButton(1); // Segundo botão
    }

    @FXML
    private void add300ml() {
        addWaterFromButton(2); // Terceiro botão
    }

    @FXML
    private void add500ml() {
        addWaterFromButton(3); // Quarto botão
    }

    /**
     * Adiciona água baseado no índice do botão configurado
     */
    private void addWaterFromButton(int buttonIndex) {
        HydrationData hydrationData = dataService.getHydrationData();
        List<Integer> buttonValues = hydrationData.getSettings().getQuickButtons();
        
        if (buttonIndex < buttonValues.size()) {
            int amount = buttonValues.get(buttonIndex);
            addWater(amount);
        }
    }

    /**
     * Adiciona água e atualiza interface
     */
    private void addWater(int amount) {
        dataService.addWater(amount);
        updateInterface();
        
        // Feedback visual (animação ou som poderia ser adicionado aqui)
        System.out.println("Adicionados " + amount + "ml de água");
    }

    @FXML
    private void showHistory() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/history.fxml"));
            Parent root = loader.load();
            
            Stage stage = new Stage();
            stage.setTitle("Histórico de Hidratação");
            stage.setScene(new Scene(root, 600, 600));
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(progressBar.getScene().getWindow());
            stage.show();
        } catch (Exception e) {
            System.err.println("Erro ao abrir histórico: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void showSettings() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/settings.fxml"));
            Parent root = loader.load();
            
            Stage stage = new Stage();
            stage.setTitle("Configurações - Hydration Tracker");
            stage.setScene(new Scene(root, 500, 650));
            stage.getScene().getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(progressBar.getScene().getWindow());
            stage.setOnHidden(e -> updateInterface()); // Atualizar quando fechar
            stage.show();
        } catch (Exception e) {
            System.err.println("Erro ao abrir configurações: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Limpa recursos quando a aplicação é fechada
     */
    public void cleanup() {
        if (updateTimer != null) {
            updateTimer.stop();
        }
        if (timerService != null) {
            timerService.stop();
        }
    }
}
