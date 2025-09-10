package com.hydration.app.controller;

import com.hydration.app.model.DayRecord;
import com.hydration.app.model.HydrationData;
import com.hydration.app.service.DataService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.ResourceBundle;

/**
 * Controller para a janela de histórico com gráficos
 */
public class HistoryController implements Initializable {

    @FXML private BarChart<String, Number> hydrationChart;
    @FXML private CategoryAxis xAxis;
    @FXML private NumberAxis yAxis;
    @FXML private Label avgDailyLabel;
    @FXML private Label bestDayLabel;
    @FXML private Label goalsReachedLabel;

    private DataService dataService;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dataService = new DataService();
        setupChart();
        loadChartData();
        updateStatistics();
    }

    /**
     * Configura o gráfico
     */
    private void setupChart() {
        hydrationChart.setTitle("Consumo de Água dos Últimos 7 Dias");
        xAxis.setLabel("Data");
        yAxis.setLabel("Consumo (ml)");
        
        // Configurar estilo do gráfico
        hydrationChart.setLegendVisible(false);
        hydrationChart.setAnimated(true);
    }

    /**
     * Carrega dados no gráfico
     */
    private void loadChartData() {
        HydrationData hydrationData = dataService.getHydrationData();
        List<DayRecord> lastSevenDays = hydrationData.getLastDaysRecords(7);

        // Criar série de dados
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Consumo Diário");

        // Formatter para data
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM", new Locale("pt", "BR"));

        for (DayRecord record : lastSevenDays) {
            String dateStr = record.getDate().format(dateFormatter);
            series.getData().add(new XYChart.Data<>(dateStr, record.getConsumed()));
        }

        // Limpar dados existentes e adicionar nova série
        hydrationChart.getData().clear();
        hydrationChart.getData().add(series);

        // Colorir barras baseado no atingimento da meta
        hydrationChart.lookupAll(".default-color0.chart-bar").forEach(node -> {
            // Lógica para colorir barras seria implementada aqui
        });
    }

    /**
     * Atualiza estatísticas exibidas
     */
    private void updateStatistics() {
        HydrationData hydrationData = dataService.getHydrationData();
        List<DayRecord> lastSevenDays = hydrationData.getLastDaysRecords(7);

        if (lastSevenDays.isEmpty()) {
            avgDailyLabel.setText("0 ml");
            bestDayLabel.setText("0 ml");
            goalsReachedLabel.setText("0/0 dias");
            return;
        }

        // Calcular média diária
        OptionalDouble average = lastSevenDays.stream()
                .mapToInt(DayRecord::getConsumed)
                .average();
        if (average.isPresent()) {
            avgDailyLabel.setText(String.format("%.0f ml", average.getAsDouble()));
        } else {
            avgDailyLabel.setText("0 ml");
        }

        // Encontrar melhor dia
        int maxConsumption = lastSevenDays.stream()
                .mapToInt(DayRecord::getConsumed)
                .max()
                .orElse(0);
        bestDayLabel.setText(maxConsumption + " ml");

        // Contar metas atingidas
        long goalsReached = lastSevenDays.stream()
                .mapToLong(record -> record.isGoalReached() ? 1 : 0)
                .sum();
        goalsReachedLabel.setText(String.format("%d/%d dias", goalsReached, lastSevenDays.size()));
    }

    /**
     * Atualiza dados do gráfico
     */
    @FXML
    private void refreshData() {
        loadChartData();
        updateStatistics();
        System.out.println("Dados do histórico atualizados");
    }

    /**
     * Fecha a janela de histórico
     */
    @FXML
    private void closeWindow() {
        Stage stage = (Stage) hydrationChart.getScene().getWindow();
        stage.close();
    }
}
