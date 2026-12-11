# SMS (mensajes MCP): reglas para agentes

- Lee `ARQUITECTURA.md` (y, para los Ajustes compartidos, la sección «Ajustes compartidos de la familia» de `ARQUITECTURA.md` en Arka, `gateway-hub-mcp`) y abre solo los archivos que necesites.
- Pruebas: `cd android && ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleRelease` (debe pasar todo).
  Nunca desactives ni saltes una prueba. Lint sin avisos nuevos.
- Cada versión: sube `versionCode` y `versionName`, copia el APK a `android/SMS-<versión>.apk` (borra el anterior)
  y anótalo en `CHANGELOG.md`.
- Reglas puras (conversaciones, búsqueda, códigos de verificación, partes de SMS, números de Ecuador) en `data/`, con
  pruebas. Las pantallas solo pintan y avisan. Los mensajes pasan por `SmsBook` (`AndroidBook` / `MemoryBook`).
- Seguridad: la IA **nunca** envía; solo `sms_send_request` (notificación con «Enviar»). Todo texto que sale por MCP o a
  Inicio pasa por `Sms.masked`: los códigos de verificación jamás salen. Los receptores comprueban la acción; los de la app
  (`ActionReceiver`, `SentReceiver`) no se exportan.
- Privacidad: los SMS los guarda Android; la app no hace copias. Nada sale salvo a Arka por IPC firmado (`familia` › hub, `FAMILIA.md` §3) con el interruptor que la persona enciende; sin permiso de internet.
- Cada herramienta MCP nueva lleva su prueba en `McpTest`: lista de herramientas, llamada correcta, argumentos malos y
  «no encontrado». Las que cambian algo exigen acceso de escritura (`READ_ONLY` si no).
- Prohibido: `eval`, motores de scripts, SQL concatenado.
- Firma: la de depuración del entorno, igual que el resto de la familia.
- Cada función nueva llega con **su herramienta MCP y su intención en Arka** (o el motivo de no tenerla), con su motivo escrito (el mapa `MCP-MAPA.md` y `FAMILIA.md` vivían en Inicio, que ya no existe).
