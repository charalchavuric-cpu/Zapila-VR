# Zapila VR (SAPILLA)

Juego de VR en caricatura 3D donde eres un caimán amigable. Hecho para Meta Quest 3S, con vista previa táctil en el celular.

## Instalar el APK

**[Descargar Zapila-VR.apk](apk/Zapila-VR.apk?raw=true)** (versión 2.1)

El código ya está en la versión 2.2 (sala del equipo, administradores y baneos). Su APK falta publicarlo, firmado con la llave original. Las versiones 2.1 y 2.2 no se encuentran entre sí en el multijugador: todos deben tener la misma.

Si ya tenías la 1.1 o una anterior, desinstálala primero: desde la 1.2 se usa otra llave de firma. Se pierde el progreso guardado en la app. Sobre la 1.2 o más nueva se instala directo.

La app no abre otros sitios web: solo se conecta a PeerJS (`0.peerjs.com`), a los servidores de red que ayudan a unir jugadores (Google y PeerJS) y a los demás jugadores. No pide acceso a tus archivos, cámara, micrófono ni ubicación, y va firmada. Para comprobar que el archivo es el original, compara su SHA-256 con `apk/Zapila-VR.apk.sha256`.

- **Celular Android (7 o más nuevo):** abre el archivo y permite instalar apps de origen desconocido. Se juega la vista previa táctil.
- **Meta Quest:** activa el modo desarrollador e instálalo con SideQuest, o con `adb install Zapila-VR.apk`. Está en Biblioteca, Orígenes desconocidos. Toca **Jugar en VR** y, en el navegador del visor, el botón amarillo.

El juego va completo dentro del APK. Solo el multijugador necesita internet.

## Multijugador

Al empezar, el juego entra solo a un servidor público si hay internet. Para jugar con amigos, todos escriben el mismo código en la computadora del lobby y aprietan ENTER. Caben 20 por servidor. Los jugadores se conectan directo entre ellos, así que otros pueden ver tu dirección IP.

## Límites

- En el APK no está la conversación por voz con Claude, que solo funciona dentro de claude.ai.
- Los ajustes y el progreso guardados en claude.ai no se pasan solos a la app.

## Carpetas

- `web/`: el juego (`index.html`) y sus letras.
- `android/`: la app que lo envuelve.
- `apk/`: la app lista para instalar.
- `arreglos/`: corrección del multijugador, por si se vuelve a copiar el juego desde claude.ai.
- `compilar.sh`: vuelve a crear el APK en Ubuntu (dentro están las herramientas que pide). La llave de firma se guarda aparte, en `~/.sapilla`, y nunca debe subirse.

Las letras Lilita One y Barlow Semi Condensed usan la licencia SIL Open Font License 1.1.
