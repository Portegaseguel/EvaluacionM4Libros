# EvaluacionM4Libros
Evaluacion Modulo 4

App Android (Java) del **Módulo 4: Desarrollo de la Interfaz de Usuario Android**.  
Incluye 3 vistas (Inicio, Libros, Créditos), navegación por **BottomNavigation** (Material m2), y una vista de **Detalle** accesible desde “Más detalles”.

---

## Enunciado cumplido

- **Pantalla de listado** con **3 CardView**: portada, título y botón **“Más detalles”**.
- **Detalle** que muestra **portada completa**, **título, autor, año, tipo y descripción** (con **scroll**).
- **Barra de navegación** con 3 vistas:
  - **Inicio**: logo centrado.
  - **Libros**: listado de libros.
  - **Créditos**: información del autor del proyecto.
- **Material Components (m2.material.io)**, **ConstraintLayout** en todas las pantallas y **Navigation Component**.

---

## Tecnologías y configuración

- **Lenguaje:** Java 11  
- **AGP:** 8.12.2  
- **minSdk / targetSdk / compileSdk:** 24 / 36 / 36  
- **Librerías clave:**
  - Material Components: **1.13.0**
  - Navigation (fragment/ui): **2.9.3**
  - ConstraintLayout: **2.2.1**
  - AppCompat: **1.7.1**
- **ViewBinding:** habilitado

---

## Pantallas y flujo

- **Inicio:** muestra el **logo** centrado.
- **Libros:** **3 tarjetas** con portada (miniatura), **título** y **botón** “Más detalles” (estilo Material **Outlined**, tamaño pequeño).
- **Detalle:** **portada completa** (sin recortes) + **título, autor, año, tipo, descripción**.  
  Implementado con **NestedScrollView** para permitir **desplazamiento vertical**.
- **Créditos:** título “Créditos” y datos del autor y del módulo.
- **Navegación:**
  - **BottomNavigation** enlazado al `NavController`.
  - **AppBar** sin títulos (“Inicio/Detalle/Créditos” ocultos).
  - **Botón Atrás** automático **solo** en Detalle.

---

## Manejo de recursos y accesibilidad

- **Imágenes:** en `res/drawable/` (portadas y logo). Preferencia por **Vector Asset** para íconos.
- **Strings:** en `res/values/strings.xml` (tabs, etiquetas y textos reutilizados).

---

## Cómo ejecutar

1. Clonar o descargar el repo en **Android Studio**.
2. Abrir el proyecto (KTS + Version Catalog).
3. Verificar SDK **36** instalado.
4. **Sync Project** y **Run** en un emulador o dispositivo físico.

---

## Créditos

- Desarrolladora: **Paulina Ortega**
- Proyecto: **EvaluacionM4-Libros** — Módulo 4: Desarrollo de la Interfaz de Usuario Android








