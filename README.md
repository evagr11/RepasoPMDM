<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0D1B2A,50:2E7D5B,100:3DDC84&height=200&section=header&text=Repaso%20PMDM&fontSize=60&fontColor=fff&fontAlignY=38&desc=UT3%20y%20UT4%3A%20Compose%2C%20Navigation%203%20y%20DataStore%20en%20una%20app%20de%20repaso&descAlignY=62&descSize=18" width="100%"/>

<a href="https://github.com/evagr11/RepasoPMDM" target="_blank"><img src="https://img.shields.io/badge/Ver_Código-0D1B2A?style=for-the-badge&logo=github&logoColor=white"/></a>

<br/><br/>

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&size=18&duration=3500&pause=800&color=3DDC84&center=true&vCenter=true&width=600&lines=Repaso+de+PMDM+(2%C2%BA+DAM)%3A+UT3+y+UT4;Column%2C+Row%2C+Box+y+Modifier;Estado+y+state+hoisting;Navigation+3+con+NavDisplay;Persistencia+con+DataStore" alt="Typing SVG"/>

</div>

---

# 🚀 Sobre el Proyecto

**Repaso PMDM** es una app Android que hice para preparar **Programación Multimedia y Dispositivos Móviles**: empezó con el examen de la **Unidad 3** (diseños composables y navegación) y la sigo ampliando con la **Unidad 4** (arquitectura y persistencia de datos). En vez de tener los ejercicios repartidos en varios proyectos, los reuní todos en una sola app: al abrirla aparece un menú con los apuntes de cada módulo, los exámenes de práctica, las guías de entrenamiento y el cuaderno de prácticas, y desde ahí se navega a cada uno.

Cada pantalla de apuntes combina **explicación y ejemplo funcionando**: el texto cuenta qué hace cada composable y, justo debajo, se ve el resultado en vivo.

### ✨ Características principales:

- 📋 **Menú principal** con `Scaffold`, `TopAppBar` y una `LazyColumn` agrupada por bloques.
- ⭐ **Chuleta rápida** con lo imprescindible para el examen en una sola pantalla.
- 📘 **Apuntes por módulos**: componentes básicos, organización (`Column`, `Row`, `Box`), `Modifier`, `TextField` y estado, menú principal con `Scaffold` y Navigation 3.
- ⚖️ **IMC App**: selectores de género, altura y contadores, con paso del resultado a otra pantalla.
- 📝 **Exámenes de práctica resueltos**: destino turístico (A), ficha de videojuego (B) e inscripción a un curso con dos pantallas y estado.
- ✍️ **Guías de entrenamiento**: ejercicios de nivel inicial, reto «Mi perfil» y tarjetas (producto, noticia, oferta…).
- 📒 **Cuaderno de prácticas**: 5 prácticas de navegación, desde dos pantallas hasta una miniaplicación de biblioteca con barra inferior.
- 📗 **UT4 · SettingsApp**: pantalla de ajustes (nickname, notificaciones, vibración y sonidos) que se guardan en una base de datos local con **DataStore Preferences**, con su página de apuntes del módulo 8 (8.1 a 8.6).
- 🧪 **Codelabs**: calculadora de propinas y la misma navegación hecha con `NavHostController` (Navigation 2) para compararla con `NavDisplay`.

---

# 🧠 Contexto del Proyecto

Lo desarrollé en **2º de DAM** (IES Donoso Cortés, Don Benito), en la asignatura **Programación Multimedia y Dispositivos Móviles**, como repaso para el examen de la UT3 y, después, para los ejercicios de la UT4.

Los enunciados de los módulos, las guías, el cuaderno y los exámenes de práctica son los del material de clase; el código de las soluciones y la organización de todo en una sola app son míos. La calculadora de propinas y la comparación con `NavHostController` parten de los codelabs del curso básico de Android con Compose de Google.

Me sirvió para entender bien tres cosas que en los ejercicios sueltos se me escapaban:

- **El orden del `Modifier` importa** (no es lo mismo `background` y luego `padding` que al revés).
- **State hoisting**: el estado sube al padre y el hijo solo recibe el valor y una lambda.
- **Navigation 3**: cada pantalla es una `NavKey`, la pila (`backStack`) se maneja como una lista y `NavDisplay` pinta la que está arriba.

En la UT4 añadí la parte que faltaba: que los datos **no se pierdan al cerrar la app**. Con DataStore se leen como `Flow` (que la pantalla convierte en estado con `collectAsState`) y se guardan con `edit`, una función suspendida que se lanza dentro de una corrutina.

---

# 🛠 Stack Tecnológico

<div align="center">

<img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white"/>
<img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
<img src="https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white"/>
<img src="https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=androidstudio&logoColor=white"/>
<img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white"/>

</div>

| Componente | Tecnología |
|---|---|
| Lenguaje | Kotlin |
| Interfaz | Jetpack Compose + Material 3 |
| Navegación | Navigation 3 (`NavKey`, `rememberNavBackStack`, `NavDisplay`) |
| Comparativa | Navigation Compose 2 (`NavHostController`), solo en un ejemplo |
| Rutas | `kotlinx.serialization` (`@Serializable`) |
| Persistencia | DataStore Preferences (`Flow`, `edit`, corrutinas) |
| Build | Gradle con Kotlin DSL y catálogo de versiones (`libs.versions.toml`) |
| Android | minSdk 24 · targetSdk 37 |
| IDE | Android Studio |

---

# 📂 Estructura del Proyecto

```bash
RepasoPMDM/
├── app/src/main/
│   ├── java/com/evagallardo/repasopmdm/
│   │   ├── MainActivity.kt          # Punto de entrada: tema + AppNavigation
│   │   ├── core/                    # Menú, chuleta, rutas (NavKey) y NavDisplay principal
│   │   ├── comun/                   # Plantilla de página de apuntes (Seccion, Nota, Codigo)
│   │   ├── modulo1_componentes/     # Text, Button, Image y @Preview
│   │   ├── modulo2_organizacion/    # Column, Row, Box, alineaciones y weight
│   │   ├── modulo3_modifier/        # ProfileScreen paso a paso y el orden del Modifier
│   │   ├── modulo4_estado/          # TextField, remember, rememberSaveable y state hoisting
│   │   ├── modulo5_scaffold/        # Scaffold, TopAppBar y menú principal
│   │   ├── modulo6_navegacion/      # Navigation 3 y paso de datos entre pantallas
│   │   ├── imc/                     # IMC App: selectores y pantalla de resultado
│   │   ├── examenes/                # Exámenes de práctica A y B resueltos
│   │   ├── inscripcioncurso/        # Examen de inscripción: pantallas, componentes, tema y navegación
│   │   ├── guias/                   # Guías de entrenamiento 1 y 2
│   │   ├── cuaderno/                # Cuaderno de prácticas (practica1 … practica5)
│   │   ├── ut4_settings/            # UT4: SettingsApp con DataStore y apuntes del módulo 8
│   │   ├── codelabs/                # Calculadora de propinas y NavHostController vs NavDisplay
│   │   └── ui/theme/                # Colores, tipografía y tema de la app
│   └── res/drawable/                # Imágenes de los ejercicios e iconos vectoriales
├── docs/material_moodle/            # Material de clase usado para el repaso
├── gradle/libs.versions.toml        # Versiones de dependencias y plugins
└── build.gradle.kts
```

---

# 🚀 Cómo Utilizar el Proyecto

1. Clona el repositorio:

   ```bash
   git clone https://github.com/evagr11/RepasoPMDM.git
   ```

2. Ábrelo con una versión reciente de **Android Studio** (usa AGP 9 y compileSdk 37) y deja que Gradle sincronice.
3. Ejecuta la configuración `app` en un emulador o en un móvil con **Android 7.0 (API 24)** o superior.
4. Desde el menú principal entra en cualquier apartado; la flecha de arriba o el botón atrás te devuelven al menú.

> 💡 Casi todos los composables tienen su `@Preview`, así que también se pueden revisar uno a uno desde la vista de diseño sin lanzar la app.

---

# 🎯 Mejoras futuras

- 📸 Añadir capturas de las pantallas principales a este README.
- 📦 Publicar la APK como release para poder probarla sin Android Studio.
- 🔎 Añadir un buscador en el menú para ir directo a un concepto (`Box`, `weight`, `rememberSaveable`…).

---

<div align="center">

**Creado por Eva Gallardo**

<a href="https://github.com/evagr11" target="_blank"><img src="https://img.shields.io/badge/GitHub-evagr11-0D1B2A?style=for-the-badge&logo=github&logoColor=white"/></a>
<a href="https://www.linkedin.com/in/eva-gallardo-romero" target="_blank"><img src="https://img.shields.io/badge/LinkedIn-Eva_Gallardo-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white"/></a>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:3DDC84,50:2E7D5B,100:0D1B2A&height=120&section=footer" width="100%"/>

</div>
