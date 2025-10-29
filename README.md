# Aplicación OpenStreetMap con Fragmentos

## Descripción
Esta aplicación Android utiliza Fragmentos para implementar una interfaz con dos secciones:
- **FormularioFragment**: Formulario de registro en la parte superior
- **MapFragment**: Mapa interactivo de OpenStreetMap en la parte inferior

## Funcionalidades
- ✅ Interfaz dividida en dos fragmentos usando Fragmentos de Android
- ✅ Integración con OpenStreetMap usando osmdroid-android 6.1.20
- ✅ Registro de marcadores mediante formulario
- ✅ Visualización de marcadores guardados en el mapa
- ✅ Información del marcador al hacer clic sobre él

## Estructura del Proyecto

### Clases Principales

#### 1. MainActivity.java
Actividad principal que gestiona los dos fragmentos y la comunicación entre ellos.

**Características:**
- Implementa las interfaces `OnMarkerSavedListener` y `OnMapClickListener`
- Gestiona el ciclo de vida de los fragmentos
- Solicita permisos necesarios para ubicación e internet
- Coordina la comunicación entre fragmentos

#### 2. FormularioFragment.java
Fragmento que contiene el formulario de registro de marcadores.

**Métodos principales:**
- `actualizarCoordenadas()`: Actualiza las coordenadas cuando se selecciona una ubicación en el mapa
- `guardarMarcador()`: Valida y guarda el marcador con la información del formulario
- `limpiarFormulario()`: Limpia los campos después de guardar

**Interfaz:**
- `OnMarkerSavedListener`: Comunica a la actividad cuando se guarda un marcador

#### 3. MapFragment.java
Fragmento que contiene el mapa de OpenStreetMap.

**Métodos principales:**
- `agregarMarcador()`: Agrega un marcador al mapa con la información proporcionada
- `mostrarInfoMarcador()`: Muestra la información del marcador cuando se presiona

**Interfaz:**
- `OnMapClickListener`: Comunica a la actividad cuando se hace clic en el mapa

#### 4. MarkerInfo.java
Clase modelo que almacena la información de un marcador (título, descripción, latitud, longitud).

## Uso de Fragmentos en Android

### ¿Qué son los Fragmentos?
Los Fragmentos son componentes reutilizables de la interfaz de usuario que pueden ser combinados en una actividad. Permiten crear interfaces modulares y adaptables a diferentes tamaños de pantalla.

### Ventajas de usar Fragmentos
1. **Reutilización**: Pueden ser compartidos entre múltiples actividades
2. **Modularidad**: Facilita la separación de responsabilidades
3. **Adaptabilidad**: Permiten crear interfaces adaptables a tablets y teléfonos
4. **Gestión de ciclo de vida**: Tienen su propio ciclo de vida independiente

### Implementación en este proyecto

#### 1. Creación de Fragmentos
```java
public class FormularioFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_formulario, container, false);
    }
}
```

#### 2. Agregar Fragmentos a la Actividad
```java
FragmentManager fragmentManager = getSupportFragmentManager();
FragmentTransaction transaction = fragmentManager.beginTransaction();

FormularioFragment formularioFragment = new FormularioFragment();
MapFragment mapFragment = new MapFragment();

transaction.replace(R.id.fragmentFormulario, formularioFragment);
transaction.replace(R.id.fragmentMapa, mapFragment);
transaction.commit();
```

#### 3. Comunicación entre Fragmentos
La comunicación se realiza a través de la Actividad principal usando interfaces:

```java
// En FormularioFragment
public interface OnMarkerSavedListener {
    void onMarkerSaved(MarkerInfo markerInfo);
}

// En MainActivity
@Override
public void onMarkerSaved(MarkerInfo markerInfo) {
    mapFragment.agregarMarcador(markerInfo);
}
```

#### 4. Ciclo de Vida de Fragmentos
Los fragmentos tienen métodos clave del ciclo de vida:
- `onCreate()`: Inicialización del fragmento
- `onCreateView()`: Creación de la vista del fragmento
- `onViewCreated()`: Configuración después de crear la vista
- `onResume()`: Cuando el fragmento se vuelve visible
- `onPause()`: Cuando el fragmento deja de ser visible
- `onDestroyView()`: Limpieza de recursos de la vista

### Gestión de Fragmentos
En este proyecto se utiliza `FragmentManager` y `FragmentTransaction` para gestionar los fragmentos:

```java
FragmentManager fragmentManager = getSupportFragmentManager();
FragmentTransaction transaction = fragmentManager.beginTransaction();
transaction.replace(R.id.fragmentFormulario, formularioFragment);
transaction.commit();
```

## Requisitos del Sistema
- Android API 24 (Android 7.0) o superior
- Permisos de ubicación e internet
- Conexión a internet para cargar los tiles del mapa

## Dependencias
- osmdroid-android: 6.1.20
- androidx.fragment:fragment: 1.8.0
- Material Design Components

## Configuración

### Permisos (AndroidManifest.xml)
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

### Configuración de osmdroid
La configuración de osmdroid se realiza en `MapFragment.onCreate()`:
```java
Configuration.getInstance().load(ctx, 
    ctx.getSharedPreferences("osmdroid_prefs", Context.MODE_PRIVATE));
```

## Flujo de la Aplicación

1. **Inicio**: La aplicación muestra dos fragmentos (formulario arriba, mapa abajo)
2. **Selección de ubicación**: El usuario hace clic en el mapa
3. **Actualización del formulario**: Las coordenadas se muestran en el formulario
4. **Registro**: El usuario completa título y descripción
5. **Guardado**: Al presionar "Guardar Marcador", se agrega al mapa
6. **Visualización**: Al hacer clic en un marcador, se muestra su información

## Archivos de Layout

### activity_main.xml
Contiene dos `FrameLayout` para los fragmentos:
- `fragmentFormulario`: Parte superior
- `fragmentMapa`: Parte inferior

### fragment_formulario.xml
Formulario con Material Design que incluye:
- Campo de texto para título
- Campo de texto para descripción
- TextView para mostrar coordenadas
- Botón para guardar marcador

### fragment_mapa.xml
Contiene el `MapView` de osmdroid para mostrar el mapa.

## Buenas Prácticas Implementadas

1. **Separación de responsabilidades**: Cada fragmento tiene una función específica
2. **Comunicación mediante interfaces**: Los fragmentos se comunican a través de la actividad
3. **Validación de datos**: El formulario valida los datos antes de guardar
4. **Gestión de permisos**: Se solicitan permisos dinámicamente
5. **Manejo del ciclo de vida**: Se gestionan correctamente los recursos del mapa

## Referencias
- [Documentación oficial de Fragmentos de Android](https://developer.android.com/guide/fragments)
- [Documentación de osmdroid](https://javadoc.io/doc/org.osmdroid/osmdroid-android/latest/index.html)
- [osmdroid GitHub](https://github.com/osmdroid/osmdroid)

## Autor
Desarrollado como parte de la Actividad 5: Marcadores con Open Street Map

