# 📱 Tarea UT2 · Interfaz de usuario

Tarea del módulo **Programación Multimedia y Dispositivos Móviles (PMDM)**, 2.º DAM.
Aplicación Android en Kotlin con un menú principal que da acceso a tres ejercicios.

**Autora:** María Herrezuelo

## 🛠️ Entorno

| | |
|---|---|
| IDE | Android Studio [versión] |
| Lenguaje | Kotlin |
| Interfaz | Layouts XML + View Binding |
| API mínima (minSdk) | 28 (Android 9) |
| Probado en | Emulador Pixel 6 y móvil real LG Q60 |

## 📂 Estructura del proyecto

```
com.example.herrezuelo_lopez_interfaz
├── MainActivity              -> menú principal
├── Ejercicio1
│   └── ConversorActivity     -> conversor de moneda
├── Ejercicio2
│   └── WebSitesActivity      -> lista de webs (RecyclerView)   [pendiente]
└── Ejercicio3
    └── WebsFragmentsActivity -> webs con fragments            [pendiente]
```

Cada ejercicio está en su propio paquete y tiene su layout en `res/layout/`.
Todos los textos están en `res/values/strings.xml` y los colores en `res/values/colors.xml`.

## 🏷️ Control de versiones

El desarrollo se ha hecho por fases, con un commit por cada parte funcional.
Las versiones importantes están marcadas con etiquetas (tags), visibles en la pestaña *Tags* del repositorio:

| Etiqueta | Contenido |
|---|---|
| — | Menú principal y View Binding en todas las actividades |
| `ej1-boton` | Ejercicio 1, versión 1: con botón «Convertir» y validación |
| `ej1-mejora` | Ejercicio 1, versión 2: conversión automática al escribir |
| `ej2` | Ejercicio 2: lista de webs con RecyclerView |
| `ej3` | Ejercicio 3: webs con fragments |

---

## 🏠 Pantalla principal

<img src="capturas/menu_principal.png" alt="Menú principal" width="300">

- Layout con **ConstraintLayout**: una cabecera propia (icono + título) atada arriba y los tres botones uno debajo de otro, centrados horizontalmente.
- La cabecera sustituye a la ActionBar. Para ello se ha creado un tema sin barra (`Theme.Herrezuelo_Lopez_Interfaz.NoActionBar`) que se aplica en el `AndroidManifest.xml` solo a las actividades con cabecera propia.
- Cada botón abre su ejercicio con un **Intent explícito** (`startActivity`).
- Acceso a las vistas con **View Binding**.

---

## 💱 Ejercicio 1 · Conversor de moneda

El ejercicio se ha hecho en dos versiones, cada una con su commit y su etiqueta, para que quede constancia de la evolución.

### 1️⃣ Versión 1: con botón «Convertir» (etiqueta `ej1-boton`)

<img src="capturas/conversor_funcionando.png" alt="Conversor funcionando" width="300">

**Interfaz (`activity_conversor.xml`)**
- **ConstraintLayout** con las vistas en columna: cada etiqueta encima de su campo, atadas con `layout_constraintTop_toBottomOf` a la vista anterior.
- Campos de dólares, euros y tipo de cambio con `inputType="numberDecimal"`, para que se muestre el teclado numérico.
- Un **RadioGroup** con dos opciones («Dólares a euros» / «Euros a dólares») para elegir el sentido de la conversión.
- El tipo de cambio se interpreta como **1 € = X $** y tiene un valor inicial por defecto.

**Funcionamiento (`ConversorActivity.kt`)**

Al pulsar «Convertir» se llama a la función `convertir()`, que:
1. Comprueba qué RadioButton está marcado para saber el campo de origen y el de destino.
2. Lee los textos y sustituye la coma por un punto, para aceptar también «1,5».
3. Convierte los textos a número con `toDoubleOrNull()`, que devuelve `null` en lugar de lanzar una excepción.
4. Calcula: de dólares a euros divide entre el cambio; de euros a dólares multiplica.
5. Muestra el resultado con 2 decimales en el otro campo, usando `Locale.US` para que el separador sea siempre un punto.

**⚠️ Control de errores**

| Caso | Comportamiento |
|---|---|
| Cantidad vacía | Error en el campo: «Introduce una cantidad» |
| Texto que no es un número | Error en el campo: «No es un número válido» |
| Cambio vacío, 0 o negativo | Error en el campo del cambio |
| Datos corregidos | Los avisos de error desaparecen |

Los errores se muestran con la propiedad `error` del EditText y el foco se mueve al campo con el problema (`requestFocus()`). La aplicación nunca se cierra por datos incorrectos.

### 2️⃣ Versión 2: conversión automática (etiqueta `ej1-mejora`)

|                                ✍️ Escribiendo en dólares                                 |                               ✍️ Escribiendo en euros                                |                               ⚠️ Error en el tipo de cambio                                |
|:----------------------------------------------------------------------------------------:|:------------------------------------------------------------------------------------:|:------------------------------------------------------------------------------------------:|
| <img src="capturas/conversor_auto_dolares.png" alt="Escribiendo en dólares" width="250"> | <img src="capturas/conversor_auto_euros.png" alt="Escribiendo en euros" width="250"> | <img src="capturas/conversor_auto_error.png" alt="Error en el tipo de cambio" width="250"> |

En esta versión **no hay botón ni RadioGroup**: el resultado se actualiza solo mientras se escribe, en los dos sentidos.

#### Cambios en la interfaz
- Se eliminan el botón «Convertir» y el RadioGroup.
- Se añade un texto de ayuda que indica que la conversión es automática.
- Se reajustan las restricciones: el tipo de cambio queda atado directamente debajo del campo de euros.

#### Cómo se sabe el sentido de la conversión
El sentido ya no lo elige un RadioButton: lo marca **el campo en el que se está escribiendo**.

- Se ha creado un `enum class Direccion` con dos valores: `DOLARES_A_EUROS` y `EUROS_A_DOLARES`.
- La función `convertir()` ahora recibe la dirección como **parámetro**, en vez de leer el RadioButton. El resto de la lógica (lectura, validación, cálculo y formato) es la misma que en la versión 1.

#### Escuchar el texto mientras se escribe
Cada campo tiene un listener `doAfterTextChanged`, que se ejecuta después de cada cambio en el texto, es decir, con cada tecla:

| Campo modificado | Acción |
|---|---|
| Dólares | Guarda la dirección `DOLARES_A_EUROS` y llama a `convertir()` |
| Euros | Guarda la dirección `EUROS_A_DOLARES` y llama a `convertir()` |
| Tipo de cambio | Recalcula con la **última dirección usada** (variable `direccionCambio`) |

Así, si se cambia el tipo de cambio después de haber escrito una cantidad, el resultado se actualiza al momento.

#### 🔁 El problema del bucle infinito y su solución
Al automatizar la conversión aparece un problema:

1. El usuario escribe en **Dólares** -> su listener convierte y escribe el resultado en **Euros**.
2. Escribir en Euros **dispara el listener de Euros** -> convierte y escribe en **Dólares**.
3. Escribir en Dólares dispara de nuevo el listener de Dólares… y así **indefinidamente**.

La solución es una **bandera** (`estaActualizando`) que indica si el cambio lo está haciendo el código o el usuario:

- El resultado se escribe siempre con la función `escribirCampoSinDispararListener()`, que:
  1. pone `estaActualizando = true`;
  2. escribe el texto con `setText()`;
  3. vuelve a poner `estaActualizando = false`.
- Lo primero que hace cada listener es comprobar la bandera. Si está activa, sale sin hacer nada (`return@doAfterTextChanged`), y la cadena se corta.

```
Usuario escribe en Dólares
   └─► listener Dólares (bandera = false) -> convertir()
          └─► escribirCampoSinDispararListener(Euros)
                 ├─ bandera = true
                 ├─ setText() -> listener Euros -> ve bandera = true -> SALE ✋
                 └─ bandera = false
```

#### Validación adaptada al modo automático
Con el botón, el usuario pedía convertir y tenía sentido avisarle. Ahora se convierte con cada tecla, así que mostrar un error mientras se escribe «1.» o al borrar el campo sería molesto:

| Situación | Versión 1 (botón) | Versión 2 (automática) |
|---|---|---|
| Cantidad vacía | Mensaje de error | Se vacía el otro campo, sin error |
| Cantidad incompleta o no numérica («.», «-») | Mensaje de error | Se vacía el otro campo, sin error |
| Cambio vacío, 0 o negativo | Error + el foco salta al campo | Error en el campo, **sin mover el foco** |
| Datos correctos | Se calcula | Se calcula y se quita el error del cambio |

No se usa `requestFocus()` para no mover el cursor mientras el usuario escribe en otro campo.


---

## 🌐 Ejercicio 2 · Webs Android

*⏳ Pendiente*

## 🧩 Ejercicio 3 · Webs con fragments

*⏳ Pendiente*