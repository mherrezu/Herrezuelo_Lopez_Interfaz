# Tarea UT2 · Interfaz de usuario

Tarea del módulo **Programación Multimedia y Dispositivos Móviles (PMDM)**, 2.º DAM.
Aplicación Android en Kotlin con un menú principal que da acceso a tres ejercicios.

**Autora:** María Herrezuelo

## Entorno

| |                                      |
|---|--------------------------------------|
| IDE | Android Studio [versión]             |
| Lenguaje | Kotlin                               |
| Interfaz | Layouts XML + View Binding           |
| API mínima (minSdk) | 28 (Android 9)                       |
| Probado en | Emulador Pixel 6 y móvil real LG Q60 |

## Estructura del proyecto

```
com.example.herrezuelo_lopez_interfaz
├── MainActivity            → menú principal
├── Ejercicio1
│   └── ConversorActivity   → conversor de moneda
├── Ejercicio2
│   └── WebSitesActivity    → lista de webs (RecyclerView)   [pendiente]
└── Ejercicio3
    └── WebsFragmentsActivity → webs con fragments          [pendiente]
```

Cada ejercicio está en su propio paquete y tiene su layout en `res/layout/`.
Todos los textos están en `res/values/strings.xml` y los colores en `res/values/colors.xml`.

## Control de versiones

El desarrollo se ha hecho por fases, con un commit por cada parte funcional.
Las versiones importantes están marcadas con etiquetas (tags):

| Commit       | Contenido                                               |
|--------------|---------------------------------------------------------|
|              | Principal menu and viewBinding working throw Activities |
| `ej1-boton`  | Ejercicio 1 con botón «Convertir» y validación          |
| `ej1-mejora` | Ejercicio 1 con conversión automática [pendiente]       |
| `ej2` | Ejercicio 2  [pendiente]       |
| `ej3` | Ejercicio 3  [pendiente]       |
---

## Pantalla principal

- Layout con **ConstraintLayout**: una cabecera propia (icono + título) atada arriba y los tres botones encadenados uno debajo de otro, centrados horizontalmente.
- La cabecera sustituye a la ActionBar. Para ello se ha creado un tema sin barra (`Theme.Herrezuelo_Lopez_Interfaz.NoActionBar`) y se aplica **solo a esta actividad** en el `AndroidManifest.xml`.
- Cada botón abre su ejercicio con un **Intent explícito** (`startActivity`).
- Acceso a las vistas con **View Binding**.

<img src="capturas/menu_principal.png" alt="Menú principal" width="300">

---

## Ejercicio 1 · Conversor de moneda

### Versión 1: con botón «Convertir» (etiqueta `ej1-boton`)

<img src="capturas/conversor_funcionando.png" alt="Conversor funcionando" width="300">

**Interfaz (`activity_conversor.xml`)**
- **ConstraintLayout** con las vistas en columna: cada etiqueta encima de su campo, atadas con `layout_constraintTop_toBottomOf` a la vista anterior.
- Campos de dólares, euros y tipo de cambio con `inputType="numberDecimal"`, para que se muestre el teclado numérico.
- Un **RadioGroup** con dos opciones («Dólares a euros» / «Euros a dólares») para elegir el sentido de la conversión.
- El tipo de cambio se interpreta como **1 € = X $** y tiene un valor inicial por defecto.

**Funcionamiento (`ConversorActivity.kt`)**
- Al pulsar «Convertir» se llama a la función `convertir()`, que:
    1. Comprueba qué RadioButton está marcado para saber el campo de origen y el de destino.
    2. Lee los textos y sustituye la coma por un punto, para aceptar también «1,5».
    3. Convierte los textos a número con `toDoubleOrNull()`, que devuelve `null` en lugar de lanzar una excepción.
    4. Calcula: de dólares a euros divide entre el cambio; de euros a dólares multiplica.
    5. Muestra el resultado con 2 decimales en el otro campo, usando `Locale.US` para que el separador sea siempre un punto.

**Control de errores**
| Caso | Comportamiento |
|---|---|
| Cantidad vacía | Error en el campo: «Introduce una cantidad» |
| Texto que no es un número | Error en el campo: «No es un número válido» |
| Cambio vacío, 0 o negativo | Error en el campo del cambio |
| Datos corregidos | Los avisos de error desaparecen |

Los errores se muestran con la propiedad `error` del EditText, y el foco se mueve al campo con el problema (`requestFocus()`). La aplicación nunca se cierra por datos incorrectos.

### Pruebas realizadas

| Prueba | Resultado |
|---|---|
| 12 $ → € con cambio 1.08 | 11.11 € ✅ |
| 10 € → $ con cambio 2 | 20.00 $ ✅ |
| Número con coma («1,5») | Se convierte correctamente ✅ |
| Campo de cantidad vacío | Mensaje de error, la app no se cierra ✅ |
| Texto no numérico | Mensaje de error ✅ |
| Cambio vacío / 0 | Mensaje de error en el campo del cambio ✅ |


### Versión 2: con conversión automática (etiqueta `ej2-mejora`)
*[Pendiente]*


---

## Ejercicio 2 · Webs Android

*[Pendiente]*

## Ejercicio 3 · Webs con fragments

*[Pendiente]*