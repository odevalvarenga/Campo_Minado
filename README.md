🎮 Campo Minado Mobile

Projeto desenvolvido em Android Studio utilizando Kotlin, Retrofit, PHP e MySQL.

O aplicativo implementa o clássico jogo Campo Minado com tabuleiro dinâmico, sistema de pontuação, histórico de partidas e persistência de dados em banco de dados MySQL.

🚀 Tecnologias Utilizadas
Mobile
Kotlin
Android Studio
RecyclerView
GridLayout
Retrofit 2
Gson Converter
Backend
PHP
MySQL
XAMPP

📱 Funcionalidades

✅ Tela inicial com nome do jogador
✅ Campo minado dinâmico
✅ Pontuação em tempo real
✅ Game Over ao clicar na bomba
✅ Histórico de partidas
✅ RecyclerView com Adapter/ViewHolder
✅ Integração com API PHP
✅ Persistência MyS

🧠 Conceitos Aplicados
RecyclerView Adapter Pattern
ViewHolder Pattern
Retrofit HTTP Requests
REST API
JSON Serialization
GridLayout Android
Intent Extras
Dynamic Buttons
MySQL Persistence

🗂 Estrutura do Projeto
com.example.campominado
│
├── adapter
│   └── PartidaAdapter
│
├── model
│   └── Partida
│
├── network
│   ├── ApiService
│   └── RetrofitClient
│
├── MainActivity
├── GameActivity
└── HistoricoActivity

📂 Estrutura PHP
htdocs/
└── campo_minado/
    ├── conexao.php
    ├── salvar.php
    └── listar.php
