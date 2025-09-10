package com.hydration.app.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.hydration.app.model.HydrationData;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Serviço responsável pela persistência local dos dados de hidratação
 */
public class DataService {
    
    private static final String DATA_FOLDER = System.getProperty("user.home") + File.separator + ".hydration-tracker";
    private static final String DATA_FILE = DATA_FOLDER + File.separator + "hydration-data.json";
    
    private final ObjectMapper objectMapper;
    private HydrationData hydrationData;
    
    public DataService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        
        // Criar pasta de dados se não existir
        createDataFolder();
        
        // Carregar dados existentes ou criar novos
        this.hydrationData = loadData();
    }
    
    /**
     * Cria a pasta de dados se não existir
     */
    private void createDataFolder() {
        try {
            Path dataPath = Paths.get(DATA_FOLDER);
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
                System.out.println("Pasta de dados criada: " + DATA_FOLDER);
            }
        } catch (IOException e) {
            System.err.println("Erro ao criar pasta de dados: " + e.getMessage());
        }
    }
    
    /**
     * Carrega dados do arquivo JSON
     */
    private HydrationData loadData() {
        try {
            File file = new File(DATA_FILE);
            if (file.exists()) {
                HydrationData data = objectMapper.readValue(file, HydrationData.class);
                System.out.println("Dados carregados de: " + DATA_FILE);
                return data;
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar dados: " + e.getMessage());
        }
        
        // Se não conseguiu carregar, criar dados novos
        System.out.println("Criando novos dados de hidratação");
        return new HydrationData();
    }
    
    /**
     * Salva dados no arquivo JSON
     */
    public void saveData() {
        try {
            objectMapper.writeValue(new File(DATA_FILE), hydrationData);
            System.out.println("Dados salvos em: " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    /**
     * Salva dados automaticamente após modificações
     */
    public void autoSave() {
        // Limpar registros antigos antes de salvar (manter 90 dias)
        hydrationData.cleanOldRecords(90);
        saveData();
    }
    
    /**
     * Obtém os dados de hidratação
     */
    public HydrationData getHydrationData() {
        return hydrationData;
    }
    
    /**
     * Adiciona água e salva automaticamente
     */
    public void addWater(int amount) {
        hydrationData.addWaterToday(amount);
        autoSave();
    }
    
    /**
     * Obtém o caminho do arquivo de dados
     */
    public String getDataFilePath() {
        return DATA_FILE;
    }
    
    /**
     * Verifica se existe backup dos dados
     */
    public boolean hasBackup() {
        return new File(DATA_FILE).exists();
    }
    
    /**
     * Cria backup dos dados atuais
     */
    public void createBackup() {
        try {
            String backupFile = DATA_FOLDER + File.separator + "hydration-data-backup.json";
            Files.copy(Paths.get(DATA_FILE), Paths.get(backupFile));
            System.out.println("Backup criado: " + backupFile);
        } catch (IOException e) {
            System.err.println("Erro ao criar backup: " + e.getMessage());
        }
    }
}
