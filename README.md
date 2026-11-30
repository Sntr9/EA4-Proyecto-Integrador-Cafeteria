# Cafetería: gestión de descuentos (EA4 Proyecto integrador)

Aplicación de escritorio en Java que calcula el descuento de los pedidos de una cafetería.
Proyecto integrador de **Programación Orientada a Objetos II**, Institución Universitaria Digital de Antioquia.

Autor: Santiago López Restrepo ([@Sntr9](https://github.com/Sntr9))

## Qué hace

- Ventana en Swing (`JFrame` + `JPanel`) con un `JTextField` para el monto total, el botón **Calcular Descuento** y un `JTextArea` con el resultado y los mensajes del sistema.
- También se pueden elegir productos de la carta (bebidas y comidas) y el monto se llena solo.
- Regla principal hecha con una expresión lambda: si el total es mayor a $10 se aplica el 15 %; si no, el 0 %. Hay una segunda regla de ejemplo (20 % en compras mayores a $50) para mostrar que se pueden agregar promociones sin modificar el servicio de cálculo.
- Al iniciar intenta conectarse a una base de datos SQLite local (`cafeteria.db`). Si la conexión falla, muestra el error en el `JTextArea` y la aplicación sigue funcionando con el catálogo local.
- Cada cálculo queda guardado en la tabla `pedidos` de SQLite y en el archivo `pedidos.csv`.

## Requisitos

- JDK 11 o superior (probado con JDK 21).
- No usa frameworks. La única librería es el driver JDBC de SQLite, incluido en `lib/`.

## Cómo ejecutarlo

**Windows:** doble clic en `ejecutar.bat` (o ejecutarlo desde la consola).

**Linux / macOS:**

```sh
sh ejecutar.sh
```

**A mano:**

```sh
javac -encoding UTF-8 -cp lib/sqlite-jdbc-3.47.1.0.jar -d bin $(find src -name "*.java")
java -cp "bin:lib/sqlite-jdbc-3.47.1.0.jar" cafeteria.App      # en Windows cambie ":" por ";"
```

**NetBeans / IntelliJ / VS Code:** abrir la carpeta como proyecto Java, marcar `src` como carpeta de fuentes, agregar `lib/sqlite-jdbc-3.47.1.0.jar` como librería y ejecutar `cafeteria.App`.

## Estructura

```
src/cafeteria/
├── App.java                      punto de entrada, arma las dependencias
├── modelo/                       Producto (abstracta), Bebida, Comida, Pedido, CatalogoPorDefecto
├── descuento/                    ReglaDescuento, CalculadoraDescuento (@FunctionalInterface),
│                                 DescuentoPorMonto, ServicioDescuentos, ResultadoDescuento
├── persistencia/                 ConexionBD, ProductoDAO, RepositorioPedidos,
│                                 PedidoSQLiteRepositorio, PedidoCSVRepositorio, ...
└── vista/                        VentanaCafeteria (Swing)
lib/                              sqlite-jdbc-3.47.1.0.jar
docs/                             informe en PDF y diagrama de clases
```

## Versiones

| Etiqueta   | Contenido |
|------------|-----------|
| `unidad-2` | Lógica y versiones: modelo, interfaz funcional y lambda (versión de consola) |
| `unidad-3` | Interfaz y persistencia: GUI Swing, JDBC con SQLite y CSV |

Para ver el código de cada unidad: `git checkout unidad-2` o `git checkout unidad-3`.
