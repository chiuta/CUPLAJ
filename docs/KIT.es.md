# CUPLAJ — Kit de teatro: lista de comprobación de Wi‑Fi y batería

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Una lista de comprobación imprimible para usar CUPLAJ en un espectáculo. Solo repite lo que documentan la app y su guía. CUPLAJ **aún no se ha probado en dispositivos físicos** (véase el README): ensaya con tus propios teléfonos antes del público.

## Semanas antes

- [ ] Ensaya con teléfonos reales. La revisión recomienda una primera prueba con 10–20 teléfonos en un punto de acceso, luego en un router, anotando latencia, llamadas caídas y batería (`docs/REVIEW.md`).
- [ ] Decide los roles: un teléfono **Control** (número 100), **actores** (201 en adelante, necesitan el PIN) y **espectadores** (números de seis cifras).
- [ ] Prepara el guion (lista de cues) y expórtalo como JSON como copia de seguridad.
- [ ] Elige el pequeño conjunto de cues que realmente usarás.

## Wi‑Fi y enlaces

- [ ] Usa una sola red Wi‑Fi para todos los teléfonos, o el punto de acceso del teléfono de control.
- [ ] En un router, desactiva el *aislamiento de clientes*, o los teléfonos no se verán.
- [ ] Enlace Bluetooth: corto alcance y unos 7 teléfonos por hub. Para más, usa Wi‑Fi o punto de acceso.
- [ ] Pon un PIN (y, si quieres, un código de sala) en el hub. Frenan a los extraños honestos; no son criptografía.
- [ ] iPhone como control: activa *Punto de acceso personal*; Bluetooth, Wi‑Fi Direct y la pasarela silenciosa de SMS/llamadas no existen en iOS.

## Teléfonos y batería

- [ ] Carga todos los teléfonos. El control muestra los niveles de batería y avisa por debajo del 20 %; mantén enchufado el teléfono de control.
- [ ] Android: instala el APK, concede permisos de micrófono y notificaciones y en el menú **Aa** elige *Mantener la app activa* (optimización de batería).
- [ ] Android puede avisar de apps instaladas fuera de Google Play (Play Protect): *Más detalles* y luego *Instalar de todos modos*.
- [ ] iPhone/iPad: permite Red local, Micrófono y Notificaciones; mantén la app abierta con la pantalla encendida (*Bloqueo automático: Nunca*); en iOS 16+ activa el Modo desarrollador.

## Antes de abrir las puertas

- [ ] En el teléfono de control elige **Control** y luego *Iniciar el hub*; anota el PIN.
- [ ] Conecta cada teléfono (*Buscar y unirse automáticamente* o un enlace de invitación) y comprueba que aparece en el control con número y nivel de batería.
- [ ] Envía una llamada de prueba y un cue de prueba a cada grupo (por ejemplo *balcón*, *sótano*).
- [ ] Prueba una vez el cue PANIC y el cue de seguridad de luces de sala, para que el equipo sepa qué hacen.

## Después del espectáculo

- [ ] *Herramientas del espectáculo → Informe* guarda un archivo Markdown con totales, llamadas, mensajes, entradas en zonas y batería por teléfono, más la cronología.
- [ ] Para el siguiente espectáculo, usa *Restablecer la memoria del hub* en el menú **Aa** si números y acoplamientos deben empezar limpios.

Documentado en la [guía de uso](GUIDE.es.md); los límites de las pruebas se indican en el README.
