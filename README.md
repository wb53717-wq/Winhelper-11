# WinHelper 11 Mobile

Protótipo Android inicial inspirado em uma área de trabalho estilo Windows 11.

## O que esta versão demonstra
- Área de trabalho com atalhos.
- Barra inferior com botão Iniciar.
- Menu Iniciar.
- Janelas internas com botão fechar.
- Telas iniciais para Explorador, Navegador, Loja e Configurações.

## Limitações importantes
Este projeto é um launcher/protótipo Android, não o sistema operacional Windows 11. Ele não substitui o Android no boot, não inclui os aplicativos proprietários da Microsoft e ainda não abre todos os apps Android em janelas livres.

## Gerar o APK pelo GitHub (sem PC)
1. Extraia este ZIP no telemóvel.
2. No GitHub, crie um repositório novo chamado `WinHelper11` e deixe-o **Public** para facilitar o uso do GitHub Actions.
3. Envie todos os ficheiros e pastas que estão dentro desta pasta para a raiz do repositório. Inclua também a pasta oculta `.github`.
4. Abra o separador **Actions** do repositório e permita executar workflows, se o GitHub pedir.
5. Aguarde o workflow **Build WinHelper 11 APK** terminar com sucesso.
6. Abra a execução concluída, desça até **Artifacts** e toque em `WinHelper11-debug-apk` para descarregar o ZIP com o APK.
7. Extraia esse ZIP e instale `app-debug.apk`. O Android poderá pedir autorização para instalar apps desta origem.

O workflow compila uma versão **debug** para testes. Não é uma versão publicada na Play Store.
