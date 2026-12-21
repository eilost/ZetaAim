# ZETA AIM

Aplicativo Android independente para treino de precisão por toque. Não lê memória,
não injeta código e não interage com o Free Fire.

## Gerar APK automaticamente pelo GitHub

1. Crie uma conta em https://github.com/ (se ainda não tiver).
2. Crie um repositório novo, por exemplo `ZetaAim`.
3. Extraia este ZIP no computador.
4. Envie **todos os arquivos e pastas de dentro de `ZetaAim`** para o repositório.
   A pasta `.github/workflows` também precisa ser enviada.
5. No GitHub, abra a aba **Actions** e selecione **Build ZETA AIM APK**.
6. Clique em **Run workflow** e aguarde o processo terminar.
7. Abra a execução concluída. Em **Artifacts**, baixe `ZETA-AIM-debug-apk`.
8. Extraia o ZIP baixado: dentro estará `app-debug.apk`.

O workflow usa Java 17, Gradle 8.9 e Android SDK 35 e compila a variante debug.

## Gerar localmente pelo Android Studio

Abra a pasta no Android Studio e selecione **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

Pacote: `com.zeta.aim`  
Versão: `1.0`  
SDK mínimo: Android 6.0 (API 23)

O APK não foi compilado neste ambiente. O workflow precisa ser executado no GitHub
para produzir o instalador.
