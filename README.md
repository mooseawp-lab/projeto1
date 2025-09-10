# 💧 Hydration Tracker - Controle de Hidratação

Um aplicativo desktop moderno e intuitivo para acompanhar seu consumo diário de água, desenvolvido em Java com JavaFX.

## 🌟 Funcionalidades

### 📊 **Interface Principal**
- **Data e saudação dinâmica** baseada no horário
- **Barra de progresso visual** com animação
- **Copo d'água interativo** que se enche conforme o progresso
- **Botões de atalho personalizáveis** (+100ml, +200ml, +300ml, +500ml)
- **Estatísticas em tempo real** (hoje, semana, meta)

### ⚙️ **Configurações Avançadas**
- **Meta diária configurável** (500ml - 5000ml)
- **Valores dos botões personalizáveis** (50ml - 1000ml cada)
- **Preferências de som e notificações**
- **Reset do dia atual** ou **reset completo do histórico**
- **Informações do sistema** (caminho dos dados, próximo reset)

### 📈 **Histórico e Relatórios**
- **Gráfico de barras** dos últimos 7 dias
- **Estatísticas detalhadas** (média, melhor dia, metas atingidas)
- **Calendário visual** com indicadores de progresso
- **Persistência local** em arquivo JSON

### 🔄 **Sistema Automático**
- **Reset diário automático** à meia-noite
- **Salvamento automático** após cada interação
- **Limpeza automática** de registros antigos (90 dias)
- **Timer inteligente** para verificação de mudança de data

## 🚀 Como Executar

### Pré-requisitos
- **Java 11+** (recomendado Java 17+)
- **Maven 3.6+**

### Execução Rápida
```bash
# Clonar o repositório
git clone https://github.com/mooseawp-lab/projeto1.git
cd projeto1

# Executar em modo desenvolvimento
mvn javafx:run

# Ou compilar e executar
mvn clean compile
mvn javafx:run
```

### Compilar JAR
```bash
# Criar JAR executável
mvn clean package

# O JAR será criado em target/hydration-tracker-1.0.0.jar
```

## 💾 Armazenamento de Dados

Os dados são salvos localmente em:
- **Windows**: `%USERPROFILE%\.hydration-tracker\hydration-data.json`
- **macOS/Linux**: `~/.hydration-tracker/hydration-data.json`

### Estrutura dos Dados
```json
{
  "settings": {
    "dailyGoal": 2000,
    "quickButtons": [100, 200, 300, 500],
    "soundEnabled": true,
    "notificationsEnabled": true
  },
  "dailyRecords": {
    "2025-09-10": {
      "date": "2025-09-10",
      "consumed": 1800,
      "goal": 2000,
      "entries": [
        {"time": "08:30", "amount": 200},
        {"time": "10:15", "amount": 300}
      ]
    }
  }
}
```

## 🛠️ Tecnologias Utilizadas

- **Java 11+** - Linguagem principal
- **JavaFX 17** - Interface gráfica moderna
- **Jackson** - Serialização/deserialização JSON
- **Maven** - Gerenciamento de dependências e build
- **CSS3** - Estilização avançada da interface

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/hydration/app/
│   │   ├── HydrationApp.java          # Classe principal
│   │   ├── controller/                # Controllers JavaFX
│   │   │   ├── MainController.java    # Interface principal
│   │   │   ├── HistoryController.java # Histórico e gráficos
│   │   │   └── SettingsController.java# Configurações
│   │   ├── model/                     # Modelos de dados
│   │   │   ├── HydrationData.java     # Dados principais
│   │   │   ├── DayRecord.java         # Registro diário
│   │   │   ├── WaterEntry.java        # Entrada individual
│   │   │   └── UserSettings.java      # Configurações do usuário
│   │   └── service/                   # Serviços
│   │       ├── DataService.java       # Persistência JSON
│   │       └── TimerService.java      # Reset diário
│   └── resources/
│       ├── fxml/                      # Layouts FXML
│       │   ├── main.fxml             # Interface principal
│       │   ├── history.fxml          # Tela de histórico
│       │   └── settings.fxml         # Tela de configurações
│       └── css/
│           └── styles.css            # Estilos CSS
```

## 🎨 Screenshots

### Tela Principal
- Interface moderna com tema aquático
- Barra de progresso animada
- Copo d'água que se enche visualmente
- Botões de ação personalizáveis

### Tela de Configurações
- Meta diária ajustável
- Valores dos botões personalizáveis
- Opções de reset com confirmação
- Informações do sistema

### Histórico e Gráficos
- Gráfico de barras dos últimos 7 dias
- Estatísticas detalhadas
- Comparação com metas

## 🤝 Como Contribuir

1. Faça fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para detalhes.

## 🎯 Próximas Features

- [ ] Notificações de sistema
- [ ] Exportação de dados (CSV/PDF)
- [ ] Temas personalizáveis
- [ ] Lembretes programáveis
- [ ] Sincronização com dispositivos móveis
- [ ] Estatísticas semanais/mensais

---

**Desenvolvido com 💧 para promover hábitos saudáveis de hidratação**
