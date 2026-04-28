# Navegación entre Pantallas

Aplicación Android desarrollada con **Jetpack Compose** para practicar la navegación entre múltiples pantallas.

## Pantallas incluidas
- **Pantalla de Inicio**
- **Pantalla de agregar perfiles/ Registro de perfil**
- **Pantalla de ver Perfil / Resumen de todos los perfiles en memoria**

## Características
- Navegación funcional con `NavHost` y `NavController`
- Flujo continuo entre las 3 pantallas
- Formulario validado para guardar perfiles con foto, nombre y descripción
- Lista compartida de perfiles agregados en memoria con `ViewModel`
- Fondo visual suave y relajado en todas las pantallas
- Implementación sencilla en una sola Activity

## Tecnologías utilizadas
- Kotlin
- Jetpack Compose
- Navigation Compose
- Material 3

## Estructura principal
- `MainActivity.kt`: punto de entrada de la app
- `navigation/Routes.kt`: rutas de navegación
- `navigation/AppNavHost.kt`: controlador principal de navegación
- `ui/model/Perfil.kt`: modelo de datos del perfil
- `ui/viewmodel/ProfilesViewModel.kt`: lista compartida de perfiles
- `ui/screens/`: pantallas de la aplicación
- `ui/components/UriImagePreview.kt`: componente para previsualizar la foto seleccionada

## Requisitos
- Android Studio actualizado
- JDK compatible con el proyecto
- Emulador o dispositivo Android

## Cómo ejecutar el proyecto
1. Abre el proyecto en Android Studio.
2. Espera a que Gradle sincronice las dependencias.
3. Ejecuta la aplicación en un emulador o dispositivo físico.

## Cómo se usa la app
1. Abre la app y en **Inicio** toca **Agregar perfil**.
2. En **Detalle**, selecciona una foto (opcional), escribe **nombre** y **descripción**.
3. Pulsa **Guardar perfil** para guardar y ver el listado.
4. En **Perfiles**, escribe en **Buscar** para filtrar por nombre.
5. Para **editar**, toca un perfil en la lista, modifica los datos y pulsa **Guardar cambios**.
6. Usa **Ver perfiles** o **Volver al Inicio** para navegar.

## Notas de uso
- La foto es opcional; si no seleccionas una, se guarda solo el nombre y la descripción.
- Los perfiles se guardan en memoria mientras la app está abierta.

## Flujo de navegación
- **Inicio** → Detalle o Perfil
- **Agregar perfil** → guarda el perfil y navega a Perfil
- **Ver perfil** → Inicio o Detalle para seguir agregando perfiles

## Qué hace la app ahora
- En **Inicio** ves un resumen y dos botones interactivos.
- En **Agregar perfiles** eliges una foto, escribes nombre y descripción, validas los campos y guardas el perfil.
- En **Ver perfiles** ves la lista de perfiles guardados con foto y descripción.

