# O que colocar nas pastas

## Pasta de jogos (obrigatória)

Caminho no aparelho:

    Android/data/com.drake360.emu/files/games/

Coloque aqui os jogos de Xbox 360 em um destes formatos:

- `.iso`: imagem de disco completa (a mais comum).
- `.xex`: executável extraído do jogo.

Nomes sem acentos e sem caracteres especiais evitam problemas em alguns gerenciadores de arquivos.

## Pastas criadas automaticamente

O app cria estas pastas na primeira abertura. Você não precisa criá-las:

- `saves/`: saves dos jogos (ainda não usado pelo núcleo).
- `cache/`: shaders e arquivos temporários da GPU (ainda não usado).
- `config/`: configurações do emulador (ainda não usado).

## Limitações conhecidas

- No Android 11, alguns gerenciadores de arquivos não conseguem abrir a pasta `Android/data`. Se isso acontecer, copie os jogos pelo computador usando um cabo USB com acesso a essa pasta, ou aguarde a versão que usa seletor de pastas do sistema.
- Formatos de pasta GOD ainda não são reconhecidos.
