package com.hydration.app.controller;

import com.hydration.app.model.DayRecord;
import com.hydration.app.model.HydrationData;
import com.hydration.app.model.UserSettings;
import com.hydration.app.service.DataService;
import com.hydration.app.service.TimerService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * Controller para a tela de configurações
 */
public class SettingsController implements Initializable {

    @FXML private Spinner<Integer> goalSpinner;
    @FXML private Spinner<Integer> button1Spinner;
    @FXML private Spinner<Integer> button2Spinner;
    @FXML private Spinner<Integer> button3Spinner;
    @FXML private Spinner<Integer> button4Spinner;
    @FXML private CheckBox soundCheckBox;
    @FXML private CheckBox notificationsCheckBox;

    @FXML private javafx.scene.control.Label dataPathLabel;
    @FXML private javafx.scene.control.Label nextResetLabel;

    private DataService dataService;
    private TimerService timerService;

    public SettingsController() {
        this.dataService = new DataService();
        this.timerService = new TimerService();
        this.timerService.start();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Configurar spinners
        goalSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(500, 5000, 2000, 100));
        button1Spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(50, 1000, 100, 25));
        button2Spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(50, 1000, 200, 25));
        button3Spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(50, 1000, 300, 25));
        button4Spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(50, 1000, 500, 25));

        // Carregar configurações existentes
        loadSettings();

        // Informações do sistema
        dataPathLabel.setText("Dados salvos em: " + dataService.getDataFilePath());
        nextResetLabel.setText("Próximo reset: " + timerService.getTimeUntilMidnight());
    }

    private void loadSettings() {
        HydrationData data = dataService.getHydrationData();
        UserSettings settings = data.getSettings();

        goalSpinner.getValueFactory().setValue(settings.getDailyGoal());

        List<Integer> buttons = settings.getQuickButtons();
        if (buttons.size() >= 4) {
            button1Spinner.getValueFactory().setValue(buttons.get(0));
            button2Spinner.getValueFactory().setValue(buttons.get(1));
            button3Spinner.getValueFactory().setValue(buttons.get(2));
            button4Spinner.getValueFactory().setValue(buttons.get(3));
        }

        soundCheckBox.setSelected(settings.isSoundEnabled());
        notificationsCheckBox.setSelected(settings.isNotificationsEnabled());
    }

    @FXML
    private void saveSettings() {
        applySettings();
        closeWindow();
    }

    @FXML
    private void applySettings() {
        HydrationData data = dataService.getHydrationData();
        UserSettings settings = data.getSettings();

        settings.setDailyGoal(goalSpinner.getValue());
        settings.setQuickButtons(Arrays.asList(
                button1Spinner.getValue(),
                button2Spinner.getValue(),
                button3Spinner.getValue(),
                button4Spinner.getValue()
        ));
        settings.setSoundEnabled(soundCheckBox.isSelected());
        settings.setNotificationsEnabled(notificationsCheckBox.isSelected());

        // Atualizar o registro de hoje com a nova meta
        DayRecord today = data.getTodayRecord();
        today.setGoal(settings.getDailyGoal());

        dataService.autoSave();
    }

    @FXML
    private void resetTodayProgress() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar Reset");
        confirm.setHeaderText("Deseja zerar o progresso de hoje?");
        confirm.setContentText("Essa ação não pode ser desfeita.");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            HydrationData data = dataService.getHydrationData();
            DayRecord today = data.getTodayRecord();
            today.setConsumed(0);
            today.getEntries().clear();
            dataService.autoSave();
        }
    }

    @FXML
    private void resetAllData() {
        Alert confirm = new Alert(Alert.AlertType.WARNING);
        confirm.setTitle("Confirmar Reset Total");
        confirm.setHeaderText("Deseja apagar todo o histórico?");
        confirm.setContentText("Essa ação é irreversível.");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            // Criar novos dados do zero
            this.dataService = new DataService();
            // Substituir settings por padrão e limpar registros
            HydrationData data = dataService.getHydrationData();
            data.getDailyRecords().clear();
            data.setSettings(new UserSettings());
            dataService.autoSave();
            loadSettings();
        }
    }

    @FXML
    private void closeWindow() {
        Stage stage = (Stage) goalSpinner.getScene().getWindow();
        stage.close();
    }
}

