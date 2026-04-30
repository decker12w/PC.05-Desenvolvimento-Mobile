# Pokémon App

Este é um projeto Android que demonstra o uso de **Retrofit** para consumo de APIs e **Room** para persistência de dados local (cache), seguindo os princípios de arquitetura recomendados pela Google.

## 🚀 Sobre o Projeto
O aplicativo consome a [PokeAPI](https://pokeapi.co/) para listar Pokémons, exibindo seus nomes, imagens e tipos. Ele implementa uma estratégia de "Offline-first", onde os dados são baixados da rede, salvos no banco de dados local e então exibidos na interface.

## 🛠️ Tecnologias Utilizadas
- **Kotlin** & **Jetpack Compose**: Para a interface do usuário moderna e reativa.
- **Retrofit**: Para realizar requisições HTTP.
- **Room**: Para persistência de dados local (SQLite).
- **Coroutines & Flow**: Para chamadas assíncronas e fluxo de dados em tempo real.
- **Coil**: Para carregamento de imagens.

---

## 🌐 Como o Retrofit foi usado
O Retrofit é utilizado para mapear os endpoints da PokeAPI em interfaces Kotlin.

1.  **Interface da API (`PokemonApiService.kt`)**: Define as funções `getPokemonList` e `getPokemonById` com anotações `@GET`, facilitando a comunicação com o servidor.
2.  **Cliente Retrofit**: Configuramos o `Retrofit.Builder` com uma URL base e um conversor JSON (Gson) para transformar as respostas da API em objetos de dados (Data Classes).
3.  **Consumo Assíncrono**: Utilizamos `suspend functions` para garantir que as chamadas de rede não bloqueiem a thread principal do aplicativo.

## 📦 Como o Android Room foi usado
O Room atua como uma camada de abstração sobre o SQLite, permitindo um acesso fluente ao banco de dados.

1.  **Entidade (`PokemonEntity`)**: Uma classe de dados que representa a tabela `pokemons` no banco de dados.
2.  **DAO (`PokemonDao`)**: Uma interface que define os métodos de acesso aos dados, como `getAllPokemons()`, `upsertAll()` e `clearAll()`. O método de busca retorna um `Flow`, permitindo que a UI seja atualizada automaticamente sempre que o banco de dados mudar.
3.  **Banco de Dados (`AppDatabase`)**: A classe principal que estende `RoomDatabase` e serve como o ponto de acesso principal para a conexão persistente.

---

## 🔄 Fluxo de Dados (Repository Pattern)
O `PokemonRepository` é o coração da lógica de dados:
1.  Ele solicita a lista de Pokémons via **Retrofit**.
2.  Para cada Pokémon, busca detalhes adicionais (como tipos).
3.  Salva todos os dados processados no **Room** usando `upsertAll`.
4.  A interface do usuário observa o banco de dados através de um `Flow`, garantindo que o usuário veja os dados mesmo sem conexão com a internet.

---

## ⚙️ Como executar
1. Clone o repositório.
2. Abra no Android Studio (Koala ou superior).
3. Sincronize o Gradle.
4. Execute em um emulador ou dispositivo físico com Android 7.0+.
