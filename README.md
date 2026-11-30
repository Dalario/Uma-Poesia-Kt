# Uma Poesia para cada momento

App Android que mostra uma poesia de acordo com o que você está sentindo. Você toca em uma das quatro emoções e o trecho aparece na tela.

Feito em Kotlin com Jetpack Compose.

## Telas

| Início | Feliz | Triste |
|:---:|:---:|:---:|
| <img src="docs/screenshots/inicio.png" width="230" alt="Tela inicial, com os quatro botões de emoção"> | <img src="docs/screenshots/feliz.png" width="230" alt="Poesia exibida ao tocar em Feliz"> | <img src="docs/screenshots/triste.png" width="230" alt="Poesia exibida ao tocar em Triste"> |

| Depressão | Raiva |
|:---:|:---:|
| <img src="docs/screenshots/depressao.png" width="230" alt="Poesia exibida ao tocar em Depressão"> | <img src="docs/screenshots/raiva.png" width="230" alt="Poesia exibida ao tocar em Raiva"> |

## Como funciona

O app tem uma tela só. Cada botão troca o texto mostrado na caixa de baixo, usando o estado do Compose (`mutableStateOf`). As poesias ficam no próprio código, então o app funciona sem internet e não pede nenhuma permissão.

| Botão | Texto |
|---|---|
| Feliz | trecho do *Soneto de Fidelidade*, de Vinicius de Moraes |
| Triste | trecho de *Dialética*, de Vinicius de Moraes |
| Depressão | trecho de *O Guardador de Rebanhos*, de Alberto Caeiro (Fernando Pessoa) |
| Raiva | autoria não confirmada |

## Tecnologias

- Kotlin 2.0.21
- Jetpack Compose e Material 3
- Android Gradle Plugin 8.11.1 e Gradle 8.13
- Fonte [Dancing Script](https://fonts.google.com/specimen/Dancing+Script)
- Android 8.1 (API 27) ou superior

## Como rodar

```bash
git clone https://github.com/Dalario/Uma-Poesia-Kt.git
```

Abra a pasta no Android Studio, espere a sincronização do Gradle e execute em um emulador ou celular.

Pelo terminal, com o JDK 17 e o Android SDK 36 instalados:

```bash
sh ./gradlew installDebug
```

## Estrutura

```
app/src/main/
├── java/br/com/dalario/poesia001/
│   ├── MainActivity.kt      # tela, botões e poesias
│   └── ui/theme/            # cores, tema e tipografia
└── res/font/                # fonte Dancing Script
```

## Autor

Dalário ([@Dalario](https://github.com/Dalario))
