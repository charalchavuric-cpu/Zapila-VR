# Zapila VR (SAPILLA)

Juego de VR en caricatura 3D donde eres un caimán amigable. Hecho para Meta Quest 3S, con vista previa táctil en el celular.

## Instalar el APK

El APK no se guarda en el repositorio. Para crearlo, ejecuta `./compilar.sh` en Ubuntu (dentro del archivo están las herramientas que pide); queda en `apk/SAPILLA.apk`. La llave de firma se guarda aparte, en `~/.sapilla`, y nunca debe subirse.

- **Celular Android (7 o más nuevo):** abre el archivo y permite instalar apps de origen desconocido. Se juega la vista previa táctil.
- **Meta Quest:** activa el modo desarrollador e instálalo con SideQuest, o con `adb install SAPILLA.apk`. Está en Biblioteca, Orígenes desconocidos. Toca **Jugar en VR** y, en el navegador del visor, el botón amarillo.

El juego va completo dentro del APK y no necesita internet.

## Límites

- En el APK no está la conversación por voz con Claude, que solo funciona dentro de claude.ai.
- Los ajustes y el progreso guardados en claude.ai no se pasan solos a la app.

## Carpetas

- `web/`: el juego (`index.html`) y sus letras.
- `android/`: la app que lo envuelve.
- `compilar.sh`: vuelve a crear el APK.

Las letras Lilita One y Barlow Semi Condensed usan la licencia SIL Open Font License 1.1.
