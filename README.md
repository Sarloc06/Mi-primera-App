# Proyecto Android: Navegación y View Binding

Este proyecto es una aplicación Android desarrollada en Kotlin que demuestra el uso de múltiples Activities, navegación mediante Intents, paso de datos y el uso de View Binding para la gestión de la interfaz de usuario.

## Características

*   **Actividades completadas:**:
    *   **Login**: Pantalla de inicio de sesión simulada.
    *   **Inicio**: Pantalla principal con menú de navegación.
    *   **Contacto**: Formulario que devuelve datos a la pantalla de Inicio.
    *   **Sobre Nosotros**: Pantalla informativa.
    *   **Localización**: Pantalla con un texto estático con la localización.
*   **View Binding**: Se utiliza `ViewBinding` en lugar de `findViewById` para un acceso más seguro y eficiente a las vistas.
*   **Intents Explícitos**: Para la navegación entre pantallas.
*   **Paso de Parámetros**:
    *   Envío de datos desde Login a Inicio (Nombre de usuario).
    *   Devolución de datos desde Contacto a Inicio (Resultado de formulario) usando `registerForActivityResult`.
*   **Botón Volver**: Implementación manual de navegación hacia atrás en sub-actividades.
*   **Comentarios**: El código fuente incluye comentarios explicativos.

## Estructura del Proyecto

*   `LoginActivity`: Activity principal (Launcher). Valida usuario/contraseña (cualquier valor no vacío es válido).
*   `InicioActivity`: Recibe el usuario y gestiona la navegación. Muestra resultados de Contacto.
*   `ContactoActivity`: Envía datos de vuelta a Inicio usando `setResult`.
*   `SobreNosotrosActivity` y `LocalizacionActivity`: Pantallas estáticas informativas.

## Cómo Ejecutar
1.  Clonar o descargar el proyecto.
2.  Abrir en Android Studio.
3.  Sincronizar el proyecto con Gradle.
4.  Ejecutar en un Emulador o Dispositivo Físico.

# Autor: Carlos Esquivias Ruiz