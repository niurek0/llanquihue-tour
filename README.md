# LlanquihueTourApp

## Descripción

Aplicación Java que gestiona el catálogo de tours de la agencia **Llanquihue Tour**, ubicada en la Región de Los Lagos. El programa lee los tours desde un archivo `.txt`, los instancia como objetos Java y los almacena en un `ArrayList`, permitiendo recorrerlos y filtrarlos según distintas condiciones.

## Estructura de carpetas

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   └── Tour.java          # Clase que representa un tour
│   ├── data/
│   │   └── GestorDatos.java   # Lee el archivo y crea los objetos
│   └── ui/
│       └── Main.java          # Clase principal con el menú y filtros
└── resources/
    └── tours.txt              # Archivo de texto con los tour disponbiles
```

## Instrucciones para ejecutar

1. Abre el proyecto en **IntelliJ IDEA**.
2. Ejecuta la clase `ui/Main.java`.
3. La salida mostrará:
   - El catálogo completo de tours.
   - Los tours filtrados por tipo gastronómico.
   - Los tours con duración mayor a 120 minutos.