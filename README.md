# NEXORA

<p align="center">
  <img src="https://img.shields.io/badge/NEXORA-PERSONAL%20SYSTEM-FF2A86?style=for-the-badge&labelColor=000000" />
  <img src="https://img.shields.io/badge/CYBERBRUDER-DEVELOPED-999999?style=for-the-badge&labelColor=000000" />
</p>

<p align="center">
  <strong>Um ambiente pessoal. Uma única aplicação. Seus dados sob seu controle.</strong>
  <br>
  Aplicação Android local-first para organização pessoal, registros, finanças e mídia.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/PLATFORM-ANDROID-FF2A86?style=flat-square" />
  <img src="https://img.shields.io/badge/ARCHITECTURE-LOCAL--FIRST-999999?style=flat-square" />
  <img src="https://img.shields.io/badge/INTERFACE-WEBVIEW-FF2A86?style=flat-square" />
  <img src="https://img.shields.io/badge/STATUS-1.0.0-999999?style=flat-square" />
</p>

<div align="right">
  <a href="README.EN.md">🇺🇸 Read in English</a>
</div>

---

## 01. SOBRE O PROJETO

O **NEXORA** é uma aplicação pessoal desenvolvida para centralizar diferentes áreas da vida cotidiana em um único ambiente digital.

A proposta é reunir ferramentas de organização, registros pessoais, controle financeiro e gerenciamento de mídia em uma interface integrada, com foco em autonomia, armazenamento local e privacidade.

O projeto utiliza tecnologias web em conjunto com uma estrutura nativa Android, sendo distribuído como um APK independente.

**Desenvolvido por CyberBruder.**

## 02. FUNCIONALIDADES

| Módulo | Descrição |
|---|---|
| Diário | Registros pessoais, anotações e memórias. |
| Finanças | Organização e acompanhamento financeiro. |
| Registros | Centralização de informações pessoais. |
| Mídia | Armazenamento de arquivos de áudio e vídeo. |
| Música | Recursos relacionados a música e serviços externos. |
| Livros | Consultas e informações sobre livros. |
| Entretenimento | Recursos de organização e consulta. |
| Informações | Consultas a dados públicos, como feriados. |

## 03. STACK TECNOLÓGICA

<p align="center">
  <img src="https://img.shields.io/badge/KOTLIN-FF2A86?style=for-the-badge&logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/ANDROID-999999?style=for-the-badge&logo=android&logoColor=white" />
  <img src="https://img.shields.io/badge/JAVASCRIPT-FF2A86?style=for-the-badge&logo=javascript&logoColor=white" />
  <img src="https://img.shields.io/badge/HTML5-999999?style=for-the-badge&logo=html5&logoColor=white" />
  <img src="https://img.shields.io/badge/CSS3-FF2A86?style=for-the-badge&logo=css3&logoColor=white" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/LOCALSTORAGE-999999?style=flat-square" />
  <img src="https://img.shields.io/badge/INDEXEDDB-FF2A86?style=flat-square" />
  <img src="https://img.shields.io/badge/WEBVIEW-999999?style=flat-square" />
  <img src="https://img.shields.io/badge/GRADLE-FF2A86?style=flat-square&logo=gradle&logoColor=white" />
  <img src="https://img.shields.io/badge/GITHUB%20ACTIONS-999999?style=flat-square&logo=githubactions&logoColor=white" />
</p>

### Tecnologias e ferramentas

- **Kotlin:** implementação da camada nativa Android.
- **Android SDK:** estrutura de execução da aplicação.
- **WebView:** carregamento da interface web dentro do aplicativo.
- **HTML5, CSS3 e JavaScript:** desenvolvimento da interface e funcionalidades.
- **localStorage:** armazenamento dos dados principais da aplicação.
- **IndexedDB:** armazenamento de arquivos de mídia.
- **Gradle:** gerenciamento e compilação do projeto Android.
- **GitHub Actions:** automação da geração do APK.

### Dependências Android

| Dependência | Versão |
|---|---|
| Android Gradle Plugin | 8.7.3 |
| Kotlin | 2.0.21 |
| AndroidX WebKit | 1.12.1 |
| AndroidX AppCompat | 1.7.0 |
| Compile SDK | 35 |
| Minimum SDK | 23 |
| JDK | 17 |

## 04. ARQUITETURA

O NEXORA utiliza uma arquitetura híbrida, combinando uma aplicação web com uma camada nativa Android.

A interface é empacotada dentro do APK e carregada localmente por meio de uma WebView.

```text
NEXORA
│
├── FRONTEND
│   ├── HTML
│   ├── CSS
│   └── JavaScript
│
├── STORAGE
│   ├── localStorage
│   └── IndexedDB
│
└── ANDROID
    ├── Kotlin
    ├── Android SDK
    └── WebView
```

### Armazenamento

Os dados são divididos entre dois mecanismos:

- **localStorage:** responsável pelo armazenamento do estado e dos dados principais da aplicação.
- **IndexedDB:** utilizado para armazenar arquivos de mídia, incluindo áudio e vídeo.

O projeto não possui backend próprio nem sincronização automática com serviços de nuvem.

## 05. PRIVACIDADE E SEGURANÇA

A arquitetura local-first reduz a dependência de infraestrutura externa e mantém os registros pessoais no ambiente local da aplicação.

O NEXORA não envia os dados do diário ou das finanças para um servidor próprio.

Entretanto, algumas funcionalidades realizam consultas a serviços externos, como:

- Open Library
- Wikipedia
- IBGE
- YouTube
- Spotify

Essas integrações podem transmitir os dados específicos necessários para cada consulta.

### Medidas e limitações atuais

| Recurso | Situação |
|---|---|
| Armazenamento local | Implementado |
| Backend próprio | Não utilizado |
| Sincronização em nuvem | Não implementada |
| Criptografia própria dos dados | Não implementada |
| Criptografia dos backups | Não implementada |
| Autenticação por PIN | Não implementada |
| Autenticação biométrica | Não implementada |
| Android Backup convencional | Desativado |

A configuração `android:allowBackup="false"` desativa o mecanismo convencional de backup do Android para a aplicação. Ela não substitui criptografia nem impede todas as formas possíveis de extração de dados.

## 06. BACKUP E MIGRAÇÃO

O NEXORA possui um mecanismo de exportação e restauração manual utilizando arquivos JSON.

Esse recurso permite transferir os dados pessoais para outro dispositivo.

### Exportação

1. Abra o NEXORA.
2. Acesse a funcionalidade de backup.
3. Gere o arquivo JSON.
4. Selecione a inclusão de mídia, caso essa opção esteja disponível.
5. Salve o arquivo em um local seguro.

### Transferência

1. Instale o NEXORA no novo dispositivo.
2. Transfira o arquivo JSON para o aparelho.
3. Abra a aplicação.
4. Acesse a funcionalidade de restauração.
5. Selecione o backup.
6. Aguarde a conclusão da importação.

### Atenção

Os arquivos de mídia são armazenados separadamente no IndexedDB. Portanto, é importante verificar se foram incluídos na exportação.

Os backups atuais não possuem criptografia.

O funcionamento da exportação e importação precisa ser validado no APK Android, especialmente quanto ao download de arquivos e à seleção de documentos pela WebView.

**Não apague os dados do dispositivo antigo antes de confirmar que a restauração foi concluída corretamente no novo aparelho.**

## 07. ESTRUTURA DO PROJETO

```text
NEXORA/
│
├── index.html
├── manifest.webmanifest
├── sw.js
│
├── nexora-icon-192.png
├── nexora-icon-512.png
├── nexora-cat-cutout.png
│
├── NEXORA-Android/
│   │
│   ├── build.gradle.kts
│   ├── settings.gradle.kts
│   ├── gradle.properties
│   │
│   └── app/
│       ├── build.gradle.kts
│       │
│       └── src/
│           └── main/
│               ├── AndroidManifest.xml
│               │
│               ├── java/
│               │   └── com/cyberbruder/nexora/
│               │       └── MainActivity.kt
│               │
│               ├── assets/
│               │   └── assets/
│               │       ├── index.html
│               │       ├── manifest.webmanifest
│               │       ├── sw.js
│               │       ├── nexora-icon-192.png
│               │       ├── nexora-icon-512.png
│               │       └── nexora-cat-cutout.png
│               │
│               └── res/
│                   ├── drawable/
│                   ├── mipmap/
│                   └── values/
│
└── .github/
    └── workflows/
        └── build-apk.yml
```

## 08. COMPILAÇÃO

O projeto Android utiliza Gradle para gerar o APK.

### Requisitos

- JDK 17
- Android SDK
- Gradle 8.9

### Comando

Execute a partir do diretório `NEXORA-Android`:

```bash
gradle assembleDebug
```
## O APK será gerado em:
app/build/outputs/apk/debug/app-debug.apk

### Automação

O repositório possui um workflow do GitHub Actions para automatizar a compilação.

O processo pode ser iniciado manualmente ou após alterações enviadas para a branch `main`.

Após a conclusão, o APK fica disponível nos artefatos da execução do workflow.

## 09. DESENVOLVIMENTOS FUTUROS

Possíveis evoluções do projeto:

- Criptografia dos backups.
- Aprimoramento da exportação e restauração no Android.
- Expansão das ferramentas de organização.
- Melhorias na gestão de arquivos locais.
- Refinamento contínuo da experiência nativa.

## 10. SOBRE

<p align="center">
  <img src="https://img.shields.io/badge/CYBERBRUDER-DEVELOPMENT-FF2A86?style=for-the-badge&labelColor=000000" />
</p>

**NEXORA** é um projeto desenvolvido por CyberBruder, explorando integração Android, tecnologias web, armazenamento local e desenvolvimento de aplicações pessoais.

<p align="center">
  <a href="https://github.com/CyberBruder">
    <img src="https://img.shields.io/badge/GITHUB-CYBERBRUDER-999999?style=for-the-badge&logo=github&logoColor=white" />
  </a>
  <a href="https://github.com/CyberBruder/NEXORA">
    <img src="https://img.shields.io/badge/REPOSITORY-NEXORA-FF2A86?style=for-the-badge&logo=github&logoColor=white" />
  </a>
</p>

### Contato / Let's Connect

<p align="center">
  <a href="https://www.linkedin.com/in/ingrid-bruder" target="_blank">
    <img src="https://img.shields.io/badge/LinkedIn-C71585?style=for-the-badge&logo=linkedin&logoColor=white" />
  </a>
  <a href="mailto:ibruder83@gmail.com">
    <img src="https://img.shields.io/badge/Email-C71585?style=for-the-badge&logo=gmail&logoColor=white" />
  </a>
  <a href="https://www.instagram.com/Cyber.Bruder" target="_blank">
    <img src="https://img.shields.io/badge/Instagram-C71585?style=for-the-badge&logo=instagram&logoColor=white" />
  </a>
  <a href="https://www.tiktok.com/@Cyber.Bruder" target="_blank">
    <img src="https://img.shields.io/badge/TikTok-C71585?style=for-the-badge&logo=tiktok&logoColor=white" />
  </a>
</p>

<p align="center">
  <sub>Desenvolvido por Bruder</sub>
  <br>
  <sub>CYBERBRUDER // NEXORA</sub>
  <br>
  <sub>Código limpo e MEOW</sub>
</p>
