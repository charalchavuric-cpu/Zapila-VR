# Zapila VR (SAPILLA)

Juego de VR en caricatura 3D donde eres un caimán amigable. Hecho para Meta Quest 3S, con vista previa táctil en el celular.

## Instalar el APK

**[Descargar SAPILLA.apk](apk/SAPILLA.apk?raw=true)** (versión 1.2)

Si ya tenías la 1.1 o una anterior, desinstálala primero: la 1.2 usa otra llave de firma. Se pierde el progreso guardado en la app.

- **Celular Android (7 o más nuevo):** abre el archivo y permite instalar apps de origen desconocido. Se juega la vista previa táctil.
- **Meta Quest:** activa el modo desarrollador e instálalo con SideQuest, o con `adb install SAPILLA.apk`. Está en Biblioteca, Orígenes desconocidos. Toca **Jugar en VR** y, en el navegador del visor, el botón amarillo.

El juego va completo dentro del APK y no necesita internet.

## Límites

- En el APK no está la conversación por voz con Claude, que solo funciona dentro de claude.ai.
- Los ajustes y el progreso guardados en claude.ai no se pasan solos a la app.

## Carpetas

- `web/`: el juego (`index.html`) y sus letras.
- `android/`: la app que lo envuelve.
- `apk/`: la app lista para instalar.
- `compilar.sh`: vuelve a crear el APK en Ubuntu (dentro están las herramientas que pide). La llave de firma se guarda aparte, en `~/.sapilla`, y nunca debe subirse.

Las letras Lilita One y Barlow Semi Condensed usan la licencia SIL Open Font License 1.1.
