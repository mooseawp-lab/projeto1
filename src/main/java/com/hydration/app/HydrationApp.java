package com.hydration.app;

import com.hydration.app.controller.MainController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Classe principal da aplicação de hidratação
 */
public class HydrationApp extends Application {

    private MainController mainController;

    @Override
    public void start(Stage primaryStage) {
        try {
            // Carregar arquivo FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
            Parent root = loader.load();
            
            // Obter referência do controller
            mainController = loader.getController();
            
            // Configurar cena
            Scene scene = new Scene(root, 450, 700);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            // Configurar janela principal
            primaryStage.setTitle("Hydration Tracker - Controle de Hidratação");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false); // Janela com tamanho fixo
            primaryStage.centerOnScreen();
            
            // Configurar ação de fechar
            primaryStage.setOnCloseRequest(event -> {
                if (mainController != null) {
                    mainController.cleanup();
                }
                System.exit(0);
            });
            
            // Mostrar janela
            primaryStage.show();
            
            System.out.println("Aplicação iniciada com sucesso!");
            
        } catch (IOException e) {
            System.err.println("Erro ao carregar interface: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Ponto de entrada da aplicação
     */
    public static void main(String[] args) {
        System.out.println("Iniciando Hydration Tracker...");
        launch(args);
    }
}
