# Kairo Client

Cliente PvP para Minecraft Java **1.21.1** (Fabric), pensado para Android (Battly) e desktop. **Sem cheats.**

- Fabric Loader 0.20.1 (compila contra 0.16.10) · Fabric API 0.110.0+1.21.1 · Java 21

## Novidades da 1.2.0

- **Mira redonda de verdade**: desenhada em pixels reais da tela, com bordas suaves e pontas arredondadas (círculo, cruz, ponto, T, quadrado, círculo + ponto).
- **Destaque de jogadores**: pinta o modelo de quem está visível (vermelho, cor escolhida ou arco-íris). Só colore o que o jogo já desenha: nada aparece através de parede (não é ESP/wallhack).
- **Alvo** (vida, armadura e distância de quem você mira), **Combo e estatísticas** (acertos, combo, melhor combo, pico de CPS, sessão), **Contador de itens PvP**, **Recargas** (pérola, escudo...), **Alerta de armadura**, **Alerta de vida baixa** (bordas pulsando) e **Gráfico de FPS**.
- **Kairo-Installer.jar** (instalador de duplo clique no PC, como o do Fabric/Forge): cria a instalação "Kairo Client" no Launcher oficial. No celular use o `.mrpack`.

## Novidades da 1.1.0 (reconstrução da interface)

- **Menu principal próprio** (substitui a tela inicial via mixin): Um jogador, Multijogador, Opções, Kairo, Editor de HUD, Sair. Botões chamam as telas reais do jogo. Dá para desligar em *Utilidades → Interface*.
- **Central do Kairo** (tecla Right Shift): trilho lateral, busca, cartões de módulos, detalhe com **prévia em tempo real** + controles (interruptor, slider, opções, cor).
- **Editor de HUD** (Layout Editor): toque e arraste; canto para redimensionar; guias de centro/bordas; Frente/Trás; Restaurar; Ocultar. Posições em fração da tela (não saem da tela).
- **Biblioteca de elementos** (tela separada): prévias, Adicionar/Remover.
- **Keystrokes** novo: WASD, espaço, LMB/RMB com CPS; formato, tamanho, espaçamento, cores, opacidade, borda, fonte, escala. Na prévia as teclas respondem ao toque (entrada simulada, separada da real).
- **Mira**: agora *substitui* a mira original (mixin cancela a vanilla). Nunca desenha duas.
- Novos elementos: Direção, Bioma, Relógio. Novo módulo de desempenho: Modo leve (partículas, sombras, nuvens).
- Perfis: recuperação de arquivo inválido (`.corrupt`), backup, exportar/importar, migração das posições antigas.

## Status honesto

| Item | Estado |
|---|---|
| Compilação no GitHub Actions | verificar a cada push |
| Testes automatizados (unitários) | CPS e Setting |
| Validação estática dos pacotes (mod, mixins, mrpack) | no workflow |
| Teste real no Battly / Android | **PENDENTE** (nunca foi feito pelo autor do código) |
| Dependência do Dawn Loader | nenhuma |

Limitações conhecidas: o destaque de jogadores pinta só o modelo base (armadura e itens na mão mantêm a cor original); sem editor visual de mira com arrasto (a prévia é em tempo real, os controles são os padrões); o Modo leve altera opções do jogo e as restaura ao desligar/fechar.

## Instalação

**PC (Launcher oficial):** abra `Kairo-Installer.jar` (duplo clique), toque em *Instalar* e escolha "Kairo Client" no launcher.

**Celular (Battly):**

1. Baixe `Kairo-Battly.mrpack` em *Actions → Artifacts* (ou em *Releases*).
2. No Battly, importe o `.mrpack` como instância (Fabric 1.21.1). Ele traz o Kairo e a Fabric API.
3. Alternativa: coloque `Kairo-Fabric.jar` + Fabric API em `mods/`.

## Fair play

Sem KillAura, AimAssist, AutoClicker, Reach, Velocity, ESP, X-Ray, Scaffold, macros ou manipulação de pacotes.
