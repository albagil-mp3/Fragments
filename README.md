
- Android SDK 24 o superior (Android 7.0 Nougat)
- Target SDK: 36
- Java 11

## Cómo ejecutar

1. Abre el proyecto en Android Studio
2. Sincroniza el proyecto con los archivos Gradle
3. Ejecuta la aplicación en un emulador o dispositivo físico

## Notas técnicas

- La aplicación utiliza `FragmentTransaction.replace()` para cambiar entre fragmentos
- Se implementa verificación de nulos para prevenir errores cuando `getActivity()` retorna null
- Los fragmentos heredan de `androidx.fragment.app.Fragment`
# Aplicación de Fragmentos Android

Esta es una aplicación Android simple que demuestra el uso de Fragmentos con navegación entre ellos.

## Características

- **Dos Fragmentos**: La aplicación contiene dos fragmentos diferentes
- **Navegación**: Cada fragmento tiene dos botones para navegar entre Fragment1 y Fragment2
- **Indicador Visual**: Cada fragmento muestra un texto grande indicando en qué fragmento te encuentras
- **Diseño Diferenciado**: Cada fragmento tiene un color de fondo diferente para facilitar la identificación

## Estructura del Proyecto

### Archivos Java
- `MainActivity.java` - Actividad principal que contiene el contenedor de fragmentos
- `Fragment1.java` - Primer fragmento con fondo azul claro
- `Fragment2.java` - Segundo fragmento con fondo naranja claro

### Layouts XML
- `activity_main.xml` - Layout de la actividad principal (contenedor de fragmentos)
- `fragment1.xml` - Layout del Fragmento 1 (fondo azul claro #E3F2FD)
- `fragment2.xml` - Layout del Fragmento 2 (fondo naranja claro #FFF3E0)

### Recursos
- `strings.xml` - Contiene todos los textos utilizados en la aplicación

## Funcionalidad

1. Al iniciar la aplicación, se carga automáticamente el **Fragmento 1**
2. Cada fragmento muestra:
   - Un texto grande indicando "Fragmento 1" o "Fragmento 2"
   - Botón "Ir a Fragmento 1"
   - Botón "Ir a Fragmento 2"
3. Al presionar cualquier botón, la aplicación navega al fragmento correspondiente
4. Los fragmentos se reemplazan dinámicamente usando `FragmentTransaction`

## Requisitos

