
# Treino Tracker

Aplicativo Android para registrar treinos de musculação manualmente, acompanhar o histórico e manter uma sequência de treinamento sem depender de uma agenda fixa.

## Funcionalidades

- Registro manual de treinos de Peito, Perna e Costas.
- Sugestão automática do próximo grupo muscular.
- Sequência rotativa: Peito → Perna → Costas.
- A sequência só avança quando um treino é registrado.
- Faltar dias ou semanas não altera a sequência.
- Histórico com data e horário dos treinos.
- Possibilidade de excluir registros.
- Contagem total de treinos por grupo muscular.
- Resumo mensal com a quantidade total de treinos de cada mês.
- Interface com tema escuro.
- Armazenamento local no dispositivo.

## Tecnologias utilizadas

- Java
- Android nativo
- Android SDK 35
- SharedPreferences
- JSON
- Gradle

## Estrutura do projeto

```text
TreinoTrackerAndroid/
├── app/
│   ├── build.gradle
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/
│           │   └── com/treinotracker/app/
│           │       └── MainActivity.java
│           └── res/
│               └── values/
│                   └── styles.xml
├── build.gradle
├── gradle.properties
├── settings.gradle
└── README.md
```

## Como executar o projeto

1. Instale o Android Studio.
2. Extraia o projeto.
3. Abra a pasta `TreinoTrackerAndroid` no Android Studio.
4. Aguarde a sincronização do Gradle.
5. Instale o Android SDK 35, caso solicitado.
6. Execute o aplicativo em um emulador ou dispositivo Android conectado.

## Como gerar o APK

No Android Studio:

1. Acesse **Build**.
2. Selecione **Build Bundle(s) / APK(s)**.
3. Clique em **Build APK(s)**.
4. Aguarde a compilação.

O APK será gerado em:

```text
app/build/outputs/apk/debug/app-debug.apk
```

### Gerar pelo terminal

Com JDK, Android SDK e Gradle instalados e configurados:

```bash
gradle assembleDebug
```

O projeto inicial não inclui o Gradle Wrapper (`gradlew`).

## Como utilizar

1. Abra o aplicativo.
2. Confira o próximo treino sugerido.
3. Após concluir o treino, selecione:
   - Treinei Peito
   - Treinei Perna
   - Treinei Costas
4. O aplicativo registra automaticamente a data e o horário.
5. Consulte o histórico para acompanhar sua evolução.
6. Consulte o resumo mensal para acompanhar a frequência por mês.
7. Se necessário, exclua um registro.

## Armazenamento

Os dados são armazenados localmente no dispositivo utilizando SharedPreferences.

- Não exige cadastro.
- Não exige conexão com a internet.
- Não utiliza servidor externo.
- Os registros não são sincronizados entre dispositivos.

**Importante:** desinstalar o aplicativo ou limpar seus dados pode apagar o histórico.

## Melhorias futuras

- Edição de registros.
- Gráficos de frequência semanal e mensal.
- Cadastro de novos grupos musculares.
- Registro de exercícios, séries e cargas.
- Backup e restauração dos dados.
- Exportação do histórico.

## Licença

Projeto desenvolvido para uso pessoal e aprendizado.
