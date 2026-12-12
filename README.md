# TP3 - Sugestão de Palavras com Árvore Trie (TST)

Este repositório contém a implementação em Java de um sistema interativo de sugestão de palavras (*autocomplete*) baseado em uma **Ternary Search Trie (TST)**, desenvolvido como terceiro trabalho prático da disciplina **Algoritmos e Classificação de Dados** (UNIPAMPA). O objetivo é aplicar a estrutura de dados Trie para sugerir palavras a partir de prefixos digitados pelo usuário durante a criação de um texto.

## Autores

- *Adrian do Couto Martins* - [GitHub](https://github.com/AdrianCouto)
- *Gabriel Torres Machado* - [GitHub](https://github.com/gabrieltm-sudo)

## Funcionalidades
- **Ternary Search Trie (`TST`)** – Inserção, busca exata e sugestão de até 10 palavras por prefixo em ordem lexicográfica.
- **Pré-processamento de Dicionário (`Parser`)** – Leitura de arquivos UTF-8, normalização (`pt-BR`), validação por expressão regular (incluindo acentos e hífen), remoção de duplicatas e embaralhamento determinístico (`Random(42)`) para evitar desbalanceamento na árvore.
- **Construção Interativa de Texto (`Main`)** – Seleção de sugestões pelo terminal com preservação de capitalização (inicial maiúscula ou caixa alta) e comandos especiais de edição.

## Estrutura do Projeto
```
.
├─ src/
│   ├─ Main.java                        # Interface interativa de construção de texto
│   ├─ Parser.java                      # Leitura, normalização e carregamento do dicionário
│   ├─ TST.java                         # Implementação da TST
│   └─ TSTNode.java                     # Estrutura dos nós da TST
├─ samples_palavras/
│   ├─ palavras.txt                     # Lista de palavras de exemplo (~320 mil linhas)
│   └─ palavras1.txt                    # Lista alternativa de palavras (~570 mil linhas)
├─ doc/                                 # Documentação e diagrama UML (Mermaid/SVG)
├─ Makefile                             # Comandos de compilação e execução
└─ README.md
```

## Funcionamento
1. **Carregamento do dicionário** – Ao iniciar, o programa solicita o caminho do arquivo de palavras (por exemplo, `samples_palavras/palavras.txt`). As palavras válidas são normalizadas, deduplicadas, embaralhadas e inseridas na TST, exibindo a quantidade carregada e o tempo de leitura.
2. **Sugestão por prefixo** – A cada prefixo digitado, a TST busca o nó correspondente e coleta até 10 palavras (podendo modificar na variável LIMITE_SUGESTOES) iniciadas por aquele prefixo. O usuário pode escolher uma das sugestões, manter o prefixo original (`0`) ou descartar a entrada (`-1`).
3. **Comandos especiais** – Durante a edição do texto, os seguintes comandos estão disponíveis:
   - `/d` – Remove a última palavra adicionada ao texto
   - `/l` – Limpa todo o texto atual
   - `/help` – Exibe a lista de comandos disponíveis
   - `/q` – Encerra o programa e exibe o texto final

## Execução
```bash
# Compilar (gera os bytecodes em bin/)
make compile

# Compilar e executar o programa
make run

# Remover bytecodes (.class e diretório bin/)
make rm
```

## Fonte dos Dados
Os arquivos de palavras em `samples_palavras/` foram obtidos do repositório [pythonprobr/palavras](https://github.com/pythonprobr/palavras).