# 📍 Nearby

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.0-purple.svg)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-24%2B-green.svg)](https://developer.android.com)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2024.12.01-blue.svg)](https://developer.android.com/jetpack/compose)

Aplicativo Android desenvolvido em Kotlin com Jetpack Compose que permite aos usuários descobrir estabelecimentos próximos, visualizar suas informações detalhadas em um mapa interativo e ativar cupons de desconto através da leitura de QR Codes.

## 📱 Funcionalidades

- 🗺️ **Mapa interativo** com visualização de estabelecimentos próximos
- 📍 **Geolocalização** para encontrar locais nas proximidades
- 🏪 **Detalhes dos estabelecimentos** com informações completas
- 🎟️ **Sistema de cupons** com leitura de QR Code
- 📷 **Scanner de QR Code** integrado
- 🎨 **Interface moderna** com Material Design 3

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura baseada em:

- **MVVM (Model-View-ViewModel)** para separação de responsabilidades
- **Clean Architecture** com camadas bem definidas
- **Kotlin Coroutines** para operações assíncronas
- **StateFlow** para gerenciamento de estado reativo
- **Jetpack Compose** para UI declarativa

## 🌐 Backend da Aplicação

Este aplicativo consome uma API REST desenvolvida especificamente para o projeto NLW Pocket Mobile.

### 📡 API - Nearby Backend

**Repositório:** [https://github.com/RRDMELO/nlw-pocket-mobile-api-main](https://github.com/RRDMELO/nlw-pocket-mobile-api-main)

A API fornece os seguintes endpoints:

- **GET** `/markets` - Lista todos os estabelecimentos
- **GET** `/markets/category/{categoryId}` - Lista estabelecimentos por categoria
- **GET** `/markets/{marketId}` - Detalhes de um estabelecimento específico
- **PATCH** `/coupons/{couponId}` - Ativa um cupom através do QR Code

### ⚙️ Como configurar o Backend

1. Clone o repositório da API:
   ```bash
   git clone https://github.com/RRDMELO/nlw-pocket-mobile-api-main.git
   ```

2. Siga as instruções do README da API para configurar e executar o servidor

3. Configure o endereço da API no aplicativo (se necessário ajustar para sua rede local)

**Nota:** Certifique-se de que o backend esteja rodando antes de executar o aplicativo mobile para garantir o funcionamento completo das funcionalidades.

## 🛠️ Tecnologias e Bibliotecas

### Core do Android
- **Kotlin 2.2.0** - Linguagem de programação principal
- **Android SDK 24+** (Android 7.0 Nougat ou superior)
- **Jetpack Compose BOM 2024.12.01** - Kit de ferramentas moderno para UI

### Interface do Usuário (UI)

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **Jetpack Compose UI** | BOM 2024.12.01 | Framework de UI declarativa |
| **Material 3** | BOM 2024.12.01 | Design system do Material Design 3 |
| **Compose Foundation** | 1.9.5 | Componentes básicos de layout |
| **Coil Compose** | 3.0.0-rc01 | Carregamento e cache de imagens |
| **Coil Network (OkHttp)** | 3.0.0-rc01 | Backend de rede para Coil |

### Mapa e Localização

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **MapLibre Android SDK** | 11.5.1 | Renderização de mapas open-source |
| **Accompanist Permissions** | 0.36.0 | Gerenciamento de permissões de localização |

### Navegação

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **Navigation Compose** | 2.8.3 | Navegação type-safe entre telas |
| **Kotlin Serialization** | 1.9.0 | Serialização de argumentos de navegação |

### Networking

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **Ktor BOM** | 3.3.2 | Cliente HTTP multiplataforma |
| **Ktor Client Android** | 3.3.2 | Engine Android para Ktor |
| **Ktor Content Negotiation** | 3.3.2 | Negociação de conteúdo (JSON) |
| **Ktor Client Logging** | 3.3.2 | Logging de requisições HTTP |
| **Ktor Serialization JSON** | 3.3.2 | Serialização/deserialização JSON |

### QR Code Scanner

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **ZXing Core** | 3.5.4 | Biblioteca core para leitura de códigos de barras |
| **ZXing Android Embedded** | 4.3.0 | Integração do ZXing para Android com UI pronta |

### Lifecycle e State Management

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **Lifecycle Runtime KTX** | 2.8.7 | Extensões do ciclo de vida com Kotlin |
| **Lifecycle Runtime Compose** | 2.8.7 | Integração do lifecycle com Compose |
| **Activity Compose** | 1.9.3 | Integração de Activity com Compose |

### Persistência Local

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **Room KTX** | 2.8.4 | Banco de dados SQLite com Kotlin extensions |

### Testing

| Biblioteca | Versão | Funcionalidade |
|-----------|--------|----------------|
| **JUnit** | 4.13.2 | Framework de testes unitários |
| **AndroidX JUnit** | 1.2.1 | Extensões JUnit para Android |
| **Espresso Core** | 3.6.1 | Testes de UI automatizados |
| **Compose UI Test** | BOM 2024.12.01 | Testes de componentes Compose |

## 📋 Pré-requisitos

- Android Studio Hedgehog (2023.1.1) ou superior
- JDK 17 ou superior
- Android SDK 24+
- Gradle 8.13.1+

## 🚀 Como executar

1. **Clone o repositório**
   ```bash
   git clone https://github.com/seu-usuario/nearby.git
   cd nearby
   ```

2. **Abra o projeto no Android Studio**
   - File → Open → Selecione a pasta do projeto

3. **Sincronize as dependências**
   - O Android Studio sincronizará automaticamente
   - Ou execute: `./gradlew build`

4. **Configure o arquivo local.properties** (se necessário)
   ```properties
   sdk.dir=C\:\\Users\\SeuUsuario\\AppData\\Local\\Android\\Sdk
   ```

5. **Execute o aplicativo**
   - Conecte um dispositivo Android ou inicie um emulador
   - Clique em "Run" (▶️) no Android Studio
   - Ou execute: `./gradlew installDebug`

## 🗂️ Estrutura do Projeto

```
app/src/main/java/com/rocketseat/nlw/nearby/
├── core/
│   └── network/         # Cliente HTTP e configurações de rede
├── data/
│   └── model/           # Modelos de dados
├── ui/
│   ├── component/       # Componentes reutilizáveis
│   │   ├── home/
│   │   ├── market_details/
│   │   └── welcome/
│   ├── screen/          # Telas do aplicativo
│   │   ├── home/
│   │   ├── market_details/
│   │   ├── qrcode_scanner/
│   │   └── welcome/
│   └── theme/           # Tema e estilos
└── MainActivity.kt      # Activity principal
```

## 🎨 Design System

O aplicativo utiliza Material Design 3 com:
- **Cores personalizadas**: Verde como cor primária
- **Typography**: Família de fontes customizada
- **Shapes**: Bordas arredondadas para componentes
- **Dark/Light mode**: Suporte a temas claro e escuro

## 🔐 Permissões

O aplicativo requer as seguintes permissões:

- `ACCESS_FINE_LOCATION` - Para localização precisa do usuário
- `ACCESS_COARSE_LOCATION` - Para localização aproximada
- `CAMERA` - Para scanner de QR Code

## 📄 Licença

Este projeto foi desenvolvido como parte do NLW (Next Level Week) da Rocketseat.

## 👨‍💻 Autor

Desenvolvido durante o **NLW Pocket Mobile** da [Rocketseat](https://www.rocketseat.com.br/)

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

