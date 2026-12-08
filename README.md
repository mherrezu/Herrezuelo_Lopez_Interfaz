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
│   ├── WebSite.kt            -> modelo de datos (data class)
│   ├── DatosWebs.kt          -> lista de webs (object)
│   ├── WebSitesActivity.kt   -> pantalla con la lista
│   ├── WebAdapter.kt         -> adaptador del RecyclerView
│   └── WebViewHolder.kt      -> ViewHolder de cada tarjeta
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

Listado de recursos para aprender a programar en Android. Se muestran en un **RecyclerView** con tarjetas (**CardView**). Se puede ver el detalle de cada web, borrarlas deslizando y añadir nuevas.

|                          📋 Lista de webs                           |                         💬 Diálogo con los detalles al pulsar                         |                        🗑️ Borrar deslizando                         |
|:-------------------------------------------------------------------:|:-------------------------------------------------------------------------------------:|:--------------------------------------------------------------------:|
| <img src="capturas/lista_items.png" alt="Lista de webs" width="220"> | <img src="capturas/dialogo_info_item.png" alt="Diálogo con los detalles" width="220"> | <img src="capturas/borrado_item.png" alt="Web eliminada" width="220"> |

|                                    ➕ Formulario de nueva web                                    |                                   ✅ Web añadida                                   |
|:-----------------------------------------------------------------------------------------------:|:---------------------------------------------------------------------------------:|
| <img src="capturas/formulario_crear_item.png" alt="Formulario para añadir una web" width="220"> | <img src="capturas/lista_anadida.png" alt="Lista con la web añadida" width="220"> |

### 🧱 Cómo encajan las piezas

```
DatosWebs (lista de webs) ──► WebAdapter ──► RecyclerView (activity_sitios_web.xml)
                                 │
                                 ├─ WebViewHolder: una tarjeta (item_web.xml)
                                 └─ lambda (WebSite) -> Unit ──► WebSitesActivity muestra el aviso
```

| Fichero | Para qué sirve |
|---|---|
| `WebSite.kt` | `data class` con los datos de una web: nombre, url, descripción, contacto y foto (id del drawable). |
| `DatosWebs.kt` | `object` con la lista inicial de webs (`MutableList`, para poder borrar y añadir). Al ser un `object` hay una única lista en toda la app, que se reutiliza en el ejercicio 3. |
| `item_web.xml` | Diseño de **una** tarjeta: `MaterialCardView` con esquinas redondeadas y sombra; dentro, un `ConstraintLayout` con el logo a la izquierda y el nombre y el enlace a la derecha. |
| `WebViewHolder.kt` | Una tarjeta concreta: guarda sus vistas y sabe rellenarse con los datos de una web. |
| `WebAdapter.kt` | Conecta la lista de webs con el RecyclerView. |
| `WebSitesActivity.kt` | Monta la pantalla: lista, clic, borrado y alta de webs. |
| `dialog_crear_web.xml` | Formulario para añadir una web nueva. |

### 🃏 La tarjeta (CardView)
- Se usa `MaterialCardView` (CardView de Material) con `cardCornerRadius="12dp"` y `cardElevation="4dp"`.
- La altura de la tarjeta es `wrap_content`. Con `match_parent`, cada tarjeta ocuparía la pantalla entera.
- El nombre y el enlace forman una **cadena vertical** (`chainStyle="packed"`) para quedar centrados junto al logo.
- El enlace usa `maxLines="1"` y `ellipsize="end"`: si es muy largo, termina en «…».
- Con `tools:text` y `tools:src` se previsualiza la tarjeta con datos en el editor, sin ejecutar.

### 📦 Patrón ViewHolder
`WebViewHolder` recibe el **binding** de la tarjeta (`ItemWebBinding`), que ya contiene las referencias a sus vistas (`ivFoto`, `tvNombre`, `tvUrl`). Así:
- las vistas se localizan **una sola vez**, al crear la tarjeta;
- su método `bind(web, clicarTarjeta)` solo copia los datos de la web en esas vistas.

Cuando se hace scroll, el RecyclerView **recicla** las tarjetas que salen de la pantalla: no crea nuevas, solo vuelve a llamar a `bind` con otros datos. Por eso el ViewHolder no debe buscar vistas en cada `bind`.

### 🔌 Adapter y RecyclerView
El RecyclerView le pide al `WebAdapter` tres cosas:

| Método | Qué hace |
|---|---|
| `getItemCount()` | Devuelve cuántas webs hay. |
| `onCreateViewHolder()` | Infla `item_web.xml` con su binding y crea un `WebViewHolder`. Solo se llama unas pocas veces. |
| `onBindViewHolder()` | Coge la web de la posición indicada y llama a `holder.bind(...)`. Se llama cada vez que una tarjeta aparece o se recicla. |

En la Activity se asigna al RecyclerView un `LinearLayoutManager` (lista vertical) y el adaptador.

### 👆 Pulsar una web (usando lambdas)
En lugar de declarar una interfaz, el adaptador recibe una **función** de tipo `(WebSite) -> Unit`: «recibe una web y no devuelve nada».

1. La Activity crea el adaptador pasándole una **lambda**: `{ web -> mostrarDetalles(web) }`.
2. El adaptador pasa esa función a cada tarjeta en `onBindViewHolder`.
3. Cada tarjeta, al pulsarla (`binding.root.setOnClickListener`), ejecuta la función con **su** web.
4. La Activity muestra un **AlertDialog** con el nombre como título y la descripción y el contacto como mensaje.

La tarjeta no sabe qué ocurre al pulsarla: solo ejecuta lo que le han pasado. Así el adaptador y el ViewHolder son reutilizables.

### 🗑️ Borrar deslizando a la derecha
Se usa la clase **`ItemTouchHelper`** de Android, que detecta gestos sobre las tarjetas de un RecyclerView:

- Se crea un `ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT)`: 0 direcciones para arrastrar y solo la **derecha** para deslizar.
- `onMove()` devuelve `false`, porque no se permite reordenar.
- `onSwiped()` obtiene la posición de la tarjeta (`bindingAdapterPosition`) y llama a `adapter.eliminar(posicion)`.
- Se engancha a la lista con `attachToRecyclerView(binding.rvWebs)`.
- Después se muestra un **Snackbar** con el nombre de la web eliminada. Con `setAnchorView(binding.fabAnadir)` aparece encima del botón «+», sin taparlo.

### ➕ Añadir una web
1. El botón flotante «+» (`FloatingActionButton`) abre un **AlertDialog personalizado**: con `setView()` se le mete el layout `dialog_crear_web.xml`, con cuatro campos.
2. Cada campo tiene su `inputType` (`textUri` para el enlace, `textEmailAddress` para el contacto…).
3. **Validación**: el nombre y el enlace son obligatorios. Si faltan, se marca el error en el campo y el diálogo **no se cierra**, para no perder lo escrito. Para conseguirlo, el botón «Añadir» se crea sin acción y se le asigna después, en `setOnShowListener`; así se decide cuándo llamar a `dismiss()`.
4. Si el enlace no empieza por `http`, se le añade `https://`.
5. Los campos opcionales vacíos reciben un texto por defecto, y la web nueva usa un **logo por defecto**.
6. `adapter.anadir(web)` la añade al final, se hace scroll hasta ella y se avisa con un Snackbar.

### 🔔 Avisar al RecyclerView de los cambios
Cada vez que cambia la lista hay que avisar al RecyclerView de qué ha cambiado; si no, no se actualiza o la app se cierra. Por eso el adaptador tiene métodos que hacen las dos cosas juntas:

| Método del adaptador | Cambia la lista | Avisa al RecyclerView |
|---|---|---|
| `eliminar(posicion)` | `removeAt(posicion)` | `notifyItemRemoved(posicion)` |
| `anadir(web)` | `add(web)` | `notifyItemInserted(ultimaPosicion)` |


## 🧩 Ejercicio 3 · Webs con fragments

Una única actividad que contiene **dos fragments**:
- arriba, una **lista con los nombres** de las webs (RecyclerView);
- abajo, el **detalle** con todos los datos de la web elegida: nombre, enlace, descripción, contacto y foto.

Al pulsar una web de la lista, el fragment de detalle se actualiza: los dos fragments están **sincronizados**.

|                             🟢 Al abrir (sin selección)                              |                                     🔵 Con una web seleccionada                                     |
|:------------------------------------------------------------------------------------:|:---------------------------------------------------------------------------------------------------:|
| <img src="capturas/ej3_menu_inicio.png" alt="Ejercicio 3 sin selección" width="250"> | <img src="capturas/ej3_mostrar_detalle.png" alt="Ejercicio 3 con una web seleccionada" width="250"> |

### 💡 ¿Qué es un fragment?
Un **fragment** es un **trozo de pantalla** con su propio diseño (XML), su propio código (`.kt`) y su propio ciclo de vida, que vive **dentro de una Activity**. Una misma Activity puede contener varios, y un mismo fragment se puede reutilizar en otras pantallas (por ejemplo, colocar los dos uno al lado del otro en una tablet sin tocar su código).

En este ejercicio:
- 📌 **`WebsFragmentsActivity`**: el contenedor. Sujeta los dos fragments y hace de **intermediaria** entre ellos.
- 📋 **`ListaWebsFragment`**: muestra la lista de nombres y avisa cuando se elige uno.
- 📄 **`DetalleWebFragment`**: muestra los datos de la web que le indiquen.

### 🗂️ Ficheros

| Fichero | Para qué sirve |
|---|---|
| `activity_webs_fragments.xml` | Diseño de la actividad: la cabecera y **dos huecos** (`FragmentContainerView`) para los fragments. |
| `fragment_lista_webs.xml` | Diseño del fragment 1: un RecyclerView. |
| `item_nombre_web.xml` | Diseño de una fila de la lista: logo pequeño + nombre. |
| `fragment_detalle_web.xml` | Diseño del fragment 2: un mensaje inicial y un bloque con todos los datos de la web. |
| `WebsFragmentsActivity.kt` | Carga el diseño y pasa la web elegida de la lista al detalle. |
| `ListaWebsFragment.kt` | Monta la lista y avisa a la actividad cuando se elige una web. |
| `DetalleWebFragment.kt` | Rellena sus vistas con los datos de la web que recibe. |
| `NombreWebAdapter.kt` | Adaptador de la lista de nombres. Recuerda qué fila está seleccionada. |
| `NombreWebViewHolder.kt` | Una fila de la lista (patrón ViewHolder). |

Se **reutilizan** del ejercicio 2 la clase `WebSite` y la lista `DatosWebs`, así que los dos ejercicios muestran las mismas webs.

### 🖼️ Cómo se colocan los fragments
- En `activity_webs_fragments.xml` hay dos **`FragmentContainerView`**. Su atributo `android:name` indica el fragment que se crea dentro, con el **nombre completo de la clase**. Son **fragments estáticos**: se crean automáticamente al cargar el layout y siempre son los mismos.
- La raíz es un `LinearLayout` vertical. Los dos huecos tienen `layout_height="0dp"` y `layout_weight` **2** (lista) y **3** (detalle): la lista ocupa 2/5 del espacio y el detalle, 3/5.
- Entre ambos hay una línea separadora (un `View` de 1dp de alto).

### 🔗 Sincronizar los fragments (comunicación a través de la Activity)
Los fragments **no se comunican entre ellos directamente**: la lista avisa a la actividad, y la actividad le pasa la web al detalle. Para ello se usa una **interfaz**:

1. **`ListaWebsFragment` declara la interfaz `OnWebSeleccionadaListener`**, con una única función: `onWebSeleccionada(web: WebSite)`. Es la función a la que el fragment llamará cada vez que se elija una web.
2. **`WebsFragmentsActivity` implementa esa interfaz** (`class WebsFragmentsActivity : AppCompatActivity(), ListaWebsFragment.OnWebSeleccionadaListener`) y escribe el código de `onWebSeleccionada(web)`. Es decir, la actividad define qué ocurre cuando se elige una web.
3. **En `onAttach(context)`** (el momento en que el fragment se une a la actividad), el fragment convierte el `context`, que es la actividad, al tipo de la interfaz con `context as? OnWebSeleccionadaListener`, y lo guarda en la variable `listener`. Si la actividad no implementa la interfaz, la conversión da `null` y se lanza una `ClassCastException` con un mensaje que indica el problema.
4. **Al pulsar una web**, la lambda del adaptador llama a `listener?.onWebSeleccionada(web)`. Como `listener` es la actividad, se ejecuta su función `onWebSeleccionada`.
5. **La actividad obtiene el fragment de detalle** a través del gestor de fragments, buscándolo por el id de su contenedor: `supportFragmentManager.findFragmentById(R.id.contenedorDetalle) as DetalleWebFragment`. Después llama a su función pública **`mostrarWeb(web)`**, que rellena las vistas con los datos de la web.
6. **En `onDetach()`** (cuando el fragment se separa de la actividad), se pone `listener = null` para no guardar una referencia a una actividad que ya no existe.

```
👆 Pulsar "Roadmap.sh" en la lista
   └─► NombreWebAdapter: resalta la fila y ejecuta su lambda con la web
          └─► ListaWebsFragment: listener.onWebSeleccionada(web)
                 └─► WebsFragmentsActivity (implementa la interfaz)
                        └─► busca DetalleWebFragment → detalle.mostrarWeb(web)
                               └─► 📄 el detalle muestra los datos de Roadmap.sh ✅
```

Ventaja: cada fragment es independiente. La lista no sabe que existe un detalle (solo avisa a «quien la contenga»), y el detalle no sabe de dónde viene la web. Así se podrían reutilizar por separado.

### 📋 La lista de nombres (fragment 1)
Funciona igual que el RecyclerView del ejercicio 2 (Adapter + ViewHolder + lambda), con una novedad: **la fila seleccionada se resalta** con otro color de fondo.

- El adaptador guarda la posición elegida en `posicionSeleccionada`, que empieza en `NO_POSITION`, es decir, ninguna.
- Al pulsar una fila:
  1. se actualiza `posicionSeleccionada`;
  2. con **`notifyItemChanged()`** se repintan la fila anterior (sin color) y la nueva (resaltada);
  3. se ejecuta la lambda `(WebSite) -> Unit` que le pasó el fragment, con la web elegida.
- En `onBindViewHolder`, cada fila recibe si está seleccionada o no, y el ViewHolder pinta su fondo con el color `seleccion` o transparente.

### 📄 El detalle (fragment 2)
- Su diseño tiene dos estados, que se alternan con `visibility` (`VISIBLE` / `GONE`):
  - **sin selección**: solo el mensaje «Selecciona una web de la lista…»;
  - **con una web**: el bloque con logo, nombre, enlace, descripción y contacto.
- Tiene una función **pública**, `mostrarWeb(web)`, que oculta el mensaje, muestra el bloque y rellena los datos. Es la que llama la actividad.
- Todo va dentro de un `ScrollView`, por si el contenido no cabe en pantalla.

### 🧷 View Binding en los fragments
En los fragments, View Binding se usa de forma algo distinta que en una Activity, porque **un fragment puede seguir existiendo aunque su vista se haya destruido**:

- El layout se pasa directamente al constructor, `Fragment(R.layout.fragment_xxx)`, y el fragment lo infla solo.
- En `onViewCreated()` se conecta el binding con `XxxBinding.bind(view)`.
- Se guarda en una variable que puede ser null (`_binding`), con un atajo (`binding`) para usarla cómodamente.
- En `onDestroyView()` se pone `_binding = null`, para no mantener en memoria vistas que ya no existen.
- En `onDestroy()` se elimina el binding.