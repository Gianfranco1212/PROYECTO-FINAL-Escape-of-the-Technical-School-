## Changelog ##

Todos los cambios importantes realizados en este proyecto serán documentados en este archivo. 

## [0.1.0] - 2026-07-02

### Added (Añadido)
- Incorporacion del archivo README.md

## [0.1.1] - 2026-07-12
### Added (Añadido)
- Creación y configuración inicial del proyecto utilizando LibGDX 1.14.2.
- Configuración del entorno de desarrollo con Java 21.0.6.
- Incorporación de la estructura base del proyecto generada por LibGDX Liftoff.
- Inclusión del archivo .gitignore para excluir archivos temporales y de compilación del repositorio.
- Publicación de la Wiki del repositorio con la Propuesta Formal del Proyecto Final.
- Incorporación de la documentación inicial del proyecto.

## [0.1.2] - 2026-07-13
### Fixed (Corregido)
- Correccion del archivo README.md, agregandole las tecnologías usadas, plataforma objetivo e instrucciones de ejecución paso a paso comprobables.
- Corrección de la Wiki del proyecto, estableciendo la propuesta formal como página principal, eliminando la página predeterminada de GitHub y organizando la documentación para mantenerla actualizada durante el desarrollo del proyecto.

## [0.2.0] - 2026-08-27
### Added (Añadido)
- Incorporación del mapa del primer nivel del juego, correspondiente a la Cantina de la escuela, creado mediante Tiled e integrado al proyecto con TmxMapLoader.

- Incorporación del personaje principal al mapa mediante un sprite sheet.

- Implementación de las animaciones del personaje para los estados quieto, caminando y saltando.

- Implementación del movimiento horizontal del personaje mediante las teclas A y D.

- Implementación del salto del personaje mediante la tecla W.

- Incorporación de gravedad básica y detección provisoria del suelo para controlar el salto y la caída del personaje.

- Incorporación de un menú de inicio simple con el título del juego y acceso mediante la tecla ENTER.

- Incorporación de la clase Entrada para centralizar el manejo de las entradas del jugador.

- Incorporación de la clase Mapa para administrar la carga y renderizado del mapa de Tiled.
  
- Incorporación de la clase Personaje para administrar el movimiento, salto, gravedad y animaciones del personaje.

- Incorporación de la clase MenuInicio para administrar y mostrar el menú inicial.

## [0.3.0] - 2026-08-28

### Added (Añadido)
- Incorporación de colisiones del mapa mediante objetos definidos en Tiled, permitiendo que los personajes se apoyen sobre el suelo y las plataformas.

- Implementación de límites de pantalla para evitar que los personajes puedan salir del área visible del nivel.

- Incorporación del segundo personaje jugable `Gian`.

- Implementación de dos personajes jugables simultáneamente dentro del mismo nivel.

- Incorporación de posiciones iniciales diferentes para AZN y Gian sobre las mesas del nivel.

- Implementación de colisiones entre los dos personajes para evitar que puedan atravesarse entre sí.

## [0.4.0] - 2026-09-14

### Added (Añadido)
- Incorporación del sistema de ascensores y plataformas móviles dentro del primer nivel.
  
- Incorporación de un botón que permite activar el movimiento de los ascensores.
  
- Implementación del movimiento de los personajes junto con los ascensores cuando se encuentran sobre ellos.
  
- Incorporación de puertas azul y roja que pueden abrirse mediante sus respectivos botones.
  
- Incorporación de una puerta final para completar el nivel.
  
- Incorporación de una llave que debe ser recolectada para abrir la puerta final.
  
- Incorporación de monedas coleccionables distribuidas por el nivel.
  
- Incorporación de un HUD para mostrar el tiempo transcurrido, las monedas recolectadas y el estado de la llave.
  
- Incorporación de música y efectos de sonido para el nivel, los saltos y el movimiento de los personajes.
  
- Incorporación de un menú de pausa con opciones para reanudar, reiniciar, acceder a ajustes o volver al menú principal.
  
- Incorporación de un menú de ajustes para modificar el volumen de la música y de los efectos de sonido.
  
- Incorporación de una pantalla de victoria que muestra el tiempo y la cantidad de monedas obtenidas.
  
- Implementación de la condición de victoria cuando ambos jugadores llegan juntos a la zona de salida luego de obtener la llave.
  
- Incorporación del reinicio completo del nivel.

### Changed (Modificado)
- Reorganización de la clase Personaje para separar sus responsabilidades de movimiento y animación.
  
- Incorporación de MovimientoPersonaje para administrar el movimiento, gravedad, salto y colisiones de los personajes.
  
- Incorporación de AnimacionPersonaje para administrar las animaciones de los personajes.
  
- Reorganización de la clase Mapa para evitar concentrar toda la lógica del nivel en una única clase.
  
- Incorporación de ColisionesMapa para administrar las colisiones estáticas definidas en Tiled.
  
- Incorporación de RecolectablesMapa para administrar las monedas y la llave.
  
- Incorporación de MecanismosMapa para centralizar el acceso a los diferentes mecanismos del nivel.
  
- División de la lógica de MecanismosMapa en MecanismoAscensores, MecanismoPuertas y MecanismoPuertaFinal.
  
- Actualización de la clase Entrada para permitir el manejo de las teclas de los jugadores mediante LibGDX.
  
- Mejora de la organización general del código, separando las responsabilidades en clases más pequeñas y específicas.

### Fixed (Corregido)
- Corrección de las colisiones para evitar que los personajes atraviesen los bloques del mapa.
  
- Corrección del comportamiento de gravedad para evitar que los personajes permanezcan flotando.
  
- Corrección de los límites del nivel para evitar que los personajes salgan del área jugable.
  
- Corrección de las colisiones entre los dos personajes.

- Corrección de la animación del personaje para mostrar correctamente los estados quieto, caminando y saltando.

## [0.5.0] - 2026-12-05

### Added (Añadido)
- Reestructuración de la arquitectura del código fuente en `core/src/main/java/`, dividiendo las clases monolíticas de `com.AiznerYGian.ScapeTechnical` en paquetes especializados (`mapa`, `mecanismos`, `menus`, `objetos`, `personaje` y `principal`).
- Incorporación de las nuevas interfaces de usuario `MenuSeleccionNivel`, `MenuControles`, `MenuCreditos` y `MenuDerrota`, junto con sus pantallas gráficas (`menu_niveles.png`, `menu_controles.png`, `menu_creditos.jpeg`, `menu_derrota.png`) en `assets/menus/`.
- Incorporación de nuevos activos de audio en `assets/Audios/`: pistas musicales por estado y nivel (`musica_menu.mp3`, `musica_nivel2.mp3`, `musica_nivel3.mp3`), efectos de pasos diferenciados por personaje (`pasos1.mp3`, `pasos2.mp3`) y sonido de salto (`sonido_salto.mp3`).

### Changed (Cambiado)
- Actualización de `MenuInicio` reemplazando el recurso `menuInicio.png` por `menuInicio.jpeg` y añadiendo el botón y acción `CREDITOS` junto con la navegación hacia `MenuSeleccionNivel` y `MenuAjustes`.
- Actualización de `Audio` para reproducir pistas de música independientes según el menú o el nivel activo (`reproducirMusicaMenu`, `reproducirMusicaNivel`, `detenerMusicaNivel`) y controlar de forma separada los pasos de Azn y Gian (`detenerTodosLosPasos`).

### Removed (Eliminado)
- Eliminación del archivo de sonido genérico `pasos.mp3`, reemplazado por `pasos1.mp3` y `pasos2.mp3`.
- Eliminación de carpetas temporales duplicadas de mapas (`assets/mapas/PROYECTO FINAL/` y `assets/mapas/sprites/`) presentes en la segunda preentrega.

## [0.5.1] - 2026-12-06

### Added (Añadido)
- Incorporación del Nivel 2 (`NIVEL2_LAB_A.tmx`) y todos sus tilesets y recursos gráficos asociados dentro de `assets/mapas/MAPA NIVEL 2/`.
- Incorporación de las mecánicas ambientales del laboratorio en `MecanismosMapa`: sistema de corriente ascendente del ventilador (`boton_ventilador`, `ventilador`, `ventilador_final`, `zonaVentilador` con impulso regulado y sostenimiento en tope) y sistema de barreras láser mortales (`boton_laser`, `laser rojo 1`, `laser rojo 2` y visibilidad de la capa `laseres`).

### Changed (Cambiado)
- Actualización de `ScapeTechnicalPrincipal` para gestionar el estado `enSeleccionNivel`, cargar dinámicamente el nivel elegido mediante `crearNivel()` y evaluar `tocoLaser(azn, gian)` para desplegar `MenuDerrota`.

## [0.5.2] - 2026-12-07

### Added (Añadido)
- Incorporación de cinco nuevas combinaciones de botones y puertas de colores en `MecanismoPuertas`: `puerta_negra_rosa`, `puerta_azul_amarilla`, `puerta_azul_azul`, `puerta_azul_verde` y `puerta_roja_amarilla`.
- Incorporación de apertura temporal automática en `Puerta` (`DURACION_ABIERTA = 11.0f` segundos) con estados diferenciados (cerrada, abriendo, abierta en espera y cerrando).

### Changed (Cambiado)
- Modificación del constructor y desplazamiento de `Puerta` para soportar apertura bidireccional en el eje vertical (`direccionY = 1` hacia arriba y `direccionY = -1` hacia abajo), actualizando tanto `capa.setOffsetY(...)` como el `hitbox`.
- Mejora de la detección de pisado de botones (`estaPisando`) en `MecanismoPuertas` y `MecanismosMapa`, validando solapamiento horizontal y proximidad vertical (`<= 12f` píxeles) sobre la superficie superior del botón.

## [0.5.3] - 2026-12-08

### Added (Añadido)
- Incorporación de `MecanismoPuertaFinal` para controlar la salida de cada nivel mediante las capas de mapa `puerta_final_cerrada` y `puerta_final_abierta`, desbloqueándose automáticamente cuando el jugador obtiene la llave (`hud.tieneLlave()`).

### Changed (Cambiado)
- Actualización de `HUD` para mostrar en pantalla el nombre del nivel activo (`CANTINA`, `LABORATORIO A`, `ESCENARIO`), el contador de monedas (`X/6`), el estado de posesión de la llave y el cronómetro de partida en formato `MM:SS`.
- Actualización de `RecolectablesMapa` para optimizar la recolección de monedas calculando únicamente las celdas de tiles que intersectan con el hitbox de cada jugador.

### Deprecated (Obsoleto)
- Desuso de `PuertaFinal` (clase basada en textura estática `puerta abierta.png` del Nivel 1) en favor de `MecanismoPuertaFinal` basado en capas de `TiledMap`.

## [0.5.4] - 2026-12-09

### Added (Añadido)
- Incorporación del mapa del Nivel 3 (`NIVEL3_ESCENARIO.tmx`) y sus tilesets temáticos (`aniversario.tsx`, `fondo escenario.tsx`, `bloques.tsx`, `puertas colores.tsx`, `botones colores.tsx`, `boton elevadores.tsx`, `plataforma elevatoria.tsx`) en `assets/mapas/MAPA NIVEL 3/`.
- Incorporación de soportes visuales de recorrido para los elevadores mediante la capa `cinta elevador`.

### Changed (Cambiado)
- Actualización de `ColisionesMapa` para admitir tanto la capa `colisiones` como `colisones`, filtrar rectángulos degenerados (`width <= 1f` o `height <= 1f`) e ignorar los objetos auxiliares `Cpuerta_`.

## [0.5.5] - 2026-12-10

### Added (Añadido)
- Incorporación de la pareja de mecanismo `boton_verde_rosa` y `puerta_verde_rosa` en `MecanismoPuertas` para permitir la apertura de la celda inferior derecha en el Nivel 3.
- Incorporación de soporte para múltiples botones de elevador (`botonesElevador` con nombre `boton_elevador`) y marcadores de recorrido (`inicio_elevador` y `final_elevador`) en `MecanismoAscensores`.

### Changed (Cambiado)
- Adaptación de `MecanismoAscensores` para operar tanto con ascensores dobles sincronizados (`ascensor_izq` y `ascensor_der` en los Niveles 1 y 2) como con ascensor único (`ascensor_der` en el Nivel 3).

## [0.5.6] - 2026-12-11

### Added (Añadido)
- Incorporación del nuevo diseño gráfico de victoria `menu_victoria_2.png` con fondo transparente en `assets/menus/`.
- Incorporación de la acción `MENU_NIVELES` en `MenuVictoria` para regresar directamente a la pantalla de selección de niveles sin pasar por la portada.

### Changed (Cambiado)
- Actualización de `MenuVictoria` para renderizar la tarjeta con `batch.enableBlending()` sobre el nivel congelado, alineando las coordenadas del tiempo (`618, 381`), monedas (`632, 315`) y botones (`botonMenuNiveles` y `botonMenuPrincipal`).
- Actualización de `MenuPausa` para centrar la ventana `menu_pausa_nivel.png` en `174, 116` con dimensiones `612x408` y recalibrar los hitboxes de sus cuatro botones (`REANUDAR`, `REINICIAR`, `AJUSTES`, `MENU_PRINCIPAL`).

## [0.5.7] - 2026-12-12

### Fixed (Corregido)
- Corrección del parpadeo en negro de un fotograma al completar cualquier nivel en `ScapeTechnicalPrincipal`, invocando `dibujarJuego()` y `menuVictoria.dibujar(batch, camera)` inmediatamente antes del retorno en el frame en que se activa `victoria = true`.
- Corrección de las coordenadas de aparición de Azn (`335f, 92f`) y Gian (`510f, 92f`) en el Nivel 1 (`CANTINA`) dentro de `ScapeTechnicalPrincipal`, `Azn` y `Gian`, posicionándolos por encima de las mesas para evitar que queden atrapados en sus cajas de colisión al iniciar.

## [0.5.8] - 2026-12-13

### Fixed (Corregido)
- Corrección del error de teletransporte vertical en el Nivel 2 (`LABORATORIO A`) al arrastrar o redimensionar la ventana de escritorio, limitando el `deltaTime` físico a un máximo de `1f / 30f` en `Personaje.actualizar` y `ScapeTechnicalPrincipal.render`.
- Corrección de rutas externas rotas en `NIVEL3_ESCENARIO.tmx` y sus archivos `.tsx` asociados (`../MAPA NIVEL 2/puerta abierta.png`, `../MAPA NIVEL 2/puerta cerrada.png` y `../MAPA NIVEL 1/plataforma_elevatoria_64x32.tsx`) que ocasionaban excepciones `SerializationException` y `File not found`.
- Corrección de la capa de la llave en `NIVEL3_ESCENARIO.tmx`, trasladando el tile `137` desde la capa `bloques` hacia la capa `llave`.

### Removed (Eliminado)
- Eliminación del rectángulo de colisión estática `elevador` (`id="18"`) en la capa `colisiones` de `NIVEL3_ESCENARIO.tmx` para evitar colisiones fantasma cuando la plataforma móvil asciende.

## [0.5.9] - 2026-12-14

### Added (Añadido)
- Generación de los paquetes ejecutables finales mediante las tareas de Gradle `:lwjgl3:jarWin` (distribución autocontenida para Windows) y `:lwjgl3:jar` (distribución multiplataforma).

### Changed (Cambiado)
- Configuración de las posiciones iniciales de aparición en el Nivel 3 (`ESCENARIO`) en `ScapeTechnicalPrincipal`: Azn en la esquina inferior izquierda (`48f, 65f`) y Gian en la esquina inferior derecha (`880f, 65f`) encerrado detrás de `puerta_verde_rosa`.


