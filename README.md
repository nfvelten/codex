# Codex

App de busca e leitura de livros. Cliente para fontes como Anna's Archive e Libgen — sem hospedar conteúdo.

Inspirado no modelo do [Mihon](https://mihon.app). Distribuído fora das lojas.

## Stack

- Kotlin Multiplatform
- Compose Multiplatform (Desktop → Android → iOS)
- Ktor (HTTP client)

## Rodar localmente

```bash
./gradlew run
```

## Build

```bash
./gradlew packageDistributionForCurrentOS
```

## Filosofia

- Sem anúncios, sem rastreamento
- Sem hospedar conteúdo — fontes via extensões instaláveis
- Design minimalista, tema por horário (claro 6h–18h, escuro 18h–6h)
- Monetização por doação
