# \# RegistroIncidencias

# 

# Aplicación Android desarrollada como parte de la asignatura Técnicas de Producción Industrial de Software I de la Universidad Tecnológica de El Salvador.

# 

# \## Propósito

# 

# La aplicación permite registrar incidencias relacionadas con equipos, infraestructura o servicios, almacenando información como título, descripción y prioridad.

# 

# \## Funcionalidades

# 

# \- Registro del título de una incidencia.

# \- Registro de una descripción breve.

# \- Selección de prioridad alta.

# \- Validación de título obligatorio.

# \- Retroalimentación visible al usuario.

# \- Lectura del acelerómetro del dispositivo.

# \- Visualización de valores X, Y y Z.

# \- Interpretación del movimiento del dispositivo.

# \- Manejo de estado mediante ViewModel.

# \- Persistencia local mediante Room sobre SQLite.

# \- Consulta de incidencias guardadas.

# \- Conservación de registros después de cerrar y volver a abrir la aplicación.

# \- Registro del ciclo de vida de MainActivity mediante Logcat.

# 

# \## Tecnologías utilizadas

# 

# \- Android Studio

# \- Kotlin

# \- Jetpack Compose

# \- ViewModel

# \- Room

# \- SQLite

# \- SensorManager

# \- Git

# \- GitHub

# 

# \## Arquitectura básica

# 

# La aplicación utiliza el siguiente flujo:

# 

# UI → ViewModel → DAO → Room/SQLite → ViewModel → UI

# 

# La interfaz captura los datos del usuario, el ViewModel administra el estado y la lógica, el DAO realiza las operaciones de acceso y Room almacena la información localmente.

# 

# \## Persistencia

# 

# Las incidencias se guardan localmente mediante Room sobre SQLite.

# 

# Cada incidencia almacena:

# 

# \- ID

# \- Título

# \- Descripción

# \- Prioridad

# 

# Los registros permanecen disponibles después de detener y volver a abrir la aplicación.

# 

# \## Validación

# 

# El campo Título es obligatorio.

# 

# Si el usuario intenta guardar una incidencia sin ingresar un título, la aplicación muestra el mensaje:

# 

# "El título es obligatorio"

# 

# y evita guardar un registro incompleto.

# 

# \## Sensor

# 

# La aplicación utiliza el acelerómetro para mostrar los valores de los ejes X, Y y Z.

# 

# También interpreta las lecturas y puede indicar:

# 

# \- Dispositivo estable

# \- Movimiento detectado

# 

# El sensor se administra mediante SensorManager y SensorEventListener, y el listener se libera utilizando DisposableEffect.

# 

# \## Ciclo de vida

# 

# MainActivity registra los principales callbacks del ciclo de vida mediante Logcat:

# 

# \- onCreate

# \- onStart

# \- onResume

# \- onPause

# \- onStop

# \- onDestroy

# 

# Esto permite observar el comportamiento de la aplicación durante apertura, salida, regreso y recreación de la Activity.

# 

# \## Cómo ejecutar el proyecto

# 

# 1\. Clonar o descargar el repositorio.

# 2\. Abrir Android Studio.

# 3\. Seleccionar Open.

# 4\. Elegir la carpeta del proyecto.

# 5\. Esperar a que Gradle termine la sincronización.

# 6\. Seleccionar un emulador o dispositivo Android.

# 7\. Ejecutar la aplicación con Run.

# 8\. Registrar una incidencia y presionar "Guardar incidencia".

# 9\. Detener y volver a abrir la aplicación para comprobar la persistencia.

# 

# \## Proyecto final

# 

# Este proyecto integra los contenidos desarrollados durante el ciclo:

# 

# \- Interfaces con Jetpack Compose.

# \- Manejo de estado.

# \- Teclado e interacción táctil.

# \- Sensores.

# \- Ciclo de vida de Activity.

# \- remember y rememberSaveable.

# \- ViewModel.

# \- Persistencia con Room y SQLite.

# \- Git y GitHub.

# 

# \## Autor

# 

# Josué Penutt  

# Universidad Tecnológica de El Salvador  

# Técnicas de Producción Industrial de Software I

