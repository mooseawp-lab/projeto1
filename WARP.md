# WARP.md

Este arquivo fornece orientações ao WARP (warp.dev) ao trabalhar com código neste repositório.

## Visão Geral do Projeto

Aplicativo de controle de hidratação diária que permite ao usuário registrar e acompanhar o consumo de água de forma visual e motivadora. O sistema não utiliza banco de dados, mantendo os dados localmente.

### Funcionalidades Principais
- Registro rápido de consumo com botões de atalho (100ml, 200ml, 300ml, 500ml)
- Barra de progresso visual em formato de copo ou barra horizontal
- Meta diária configurável (ex: 2000ml, 2500ml)
- Reset automático à meia-noite
- Histórico visual dos últimos dias com indicadores de progresso
- Gráfico de consumo dos últimos 7 dias

## Arquitetura do Sistema

### Armazenamento de Dados
- **LocalStorage/SessionStorage** - Para persistir dados do usuário sem banco de dados
- **Estrutura de dados JSON** - Histórico de consumo diário e configurações
- **Reset automático** - Sistema de timer para novo dia às 00:00

### Componentes Principais
- **Tela Principal** - Data atual, barra de progresso, botões de ação
- **Sistema de Progresso** - Cálculo e visualização do progresso diário
- **Histórico** - Calendário com indicadores visuais dos últimos dias
- **Gráficos** - Relatório visual dos últimos 7 dias

## Comandos de Desenvolvimento Comuns

### Inicialização
```bash
# Verificar status do repositório Git
git status

# Sincronizar com repositório remoto
git pull origin main
```

### Controle de Versão
```bash
# Adicionar alterações
git add .

# Commit das alterações
git commit -m "Sua mensagem de commit"

# Push para repositório remoto
git push origin main

# Visualizar histórico de commits
git log --oneline -10
```

### Desenvolvimento Web/Mobile
```bash
# Para desenvolvimento React/React Native
npm install          # Instalar dependências
npm start           # Executar em modo desenvolvimento
npm run build       # Build para produção
npm test            # Executar testes

# Para desenvolvimento Flutter
flutter pub get     # Instalar dependências
flutter run         # Executar em modo desenvolvimento
flutter build apk   # Build para Android
flutter test        # Executar testes

# Para desenvolvimento Android nativo
./gradlew build     # Build do projeto
./gradlew test      # Executar testes
./gradlew assembleDebug  # Build debug APK
```

## Notas de Desenvolvimento

- O projeto está configurado com Git apontando para: https://github.com/mooseawp-lab/projeto1.git
- Branch principal: main
- Ambiente de desenvolvimento: Windows com PowerShell
- IDE recomendada: IntelliJ IDEA (baseado na localização do projeto)

## Comandos de Git Úteis

```bash
# Verificar branches disponíveis
git branch -a

# Criar nova branch
git checkout -b nome-da-branch

# Alternar entre branches
git checkout nome-da-branch

# Merge de branch
git merge nome-da-branch

# Ver diferenças
git diff

# Ver status dos arquivos
git status

# Desfazer alterações não commitadas
git checkout -- nome-do-arquivo
```

## Estrutura de Dados

### Modelo de Dados (LocalStorage)
```javascript
// Configurações do usuário
{
  "dailyGoal": 2000,  // Meta diária em ml
  "quickButtons": [100, 200, 300, 500]  // Valores dos botões
}

// Histórico de consumo
{
  "2025-09-10": {
    "consumed": 1800,  // ml consumidos
    "goal": 2000,      // meta do dia
    "entries": [       // registro de horários
      {"time": "08:30", "amount": 200},
      {"time": "10:15", "amount": 300}
    ]
  }
}
```

## Regras de Desenvolvimento

### Interface do Usuário
- **Responsivo** - Funcionar bem em mobile e desktop
- **Acessibilidade** - Seguir padrões WCAG para botões e controles
- **Feedback visual** - Animações suaves na barra de progresso
- **Cores temáticas** - Azul/aqua para representar água

### Lógica de Negócio
- **Reset diário** - Verificar mudança de data a cada interação
- **Validação** - Não permitir valores negativos ou excessivamente altos
- **Persistência** - Salvar dados imediatamente após cada ação
- **Performance** - Manter histórico limitado (30-90 dias)

### Tecnologias Sugeridas
- **Web App**: React.js + LocalStorage
- **Mobile**: React Native ou Flutter
- **Gráficos**: Chart.js ou recharts
- **Estilização**: CSS3/Styled Components ou TailwindCSS

## Fluxo de Desenvolvimento

1. **Setup inicial** - Configurar ambiente de desenvolvimento
2. **Prototipação** - Criar layout básico e navegação
3. **Core features** - Implementar registro de consumo e barra de progresso
4. **Persistência** - Adicionar sistema de armazenamento local
5. **Histórico** - Desenvolver visualização de dados passados
6. **Gráficos** - Implementar relatórios visuais
7. **Polimento** - Melhorar UX e adicionar animações
8. **Testes** - Validar funcionalidades principais
