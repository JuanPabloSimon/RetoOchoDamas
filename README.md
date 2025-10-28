# ♕ Reto de las Ocho Reinas

## 📘 Descripción del Proyecto
El **Reto de las Ocho Reinas** es un proyecto universitario desarrollado en **Java** que resuelve el clásico problema del ajedrez: colocar **ocho reinas en un tablero de 8x8** de manera que **ninguna se ataque entre sí**, es decir, que no compartan la misma **fila, columna o diagonal**.

El programa utiliza el algoritmo de **backtracking** (vuelta atrás) para explorar todas las posibles combinaciones válidas y muestra las soluciones directamente en la **consola**.

🎥 Video introductorio: [Explicación del problema de las Ocho Reinas](https://www.youtube.com/watch?v=WOZ4wDt-iYA)

---

## 🧠 Explicación del Algoritmo (Backtracking)
El **backtracking** es una técnica de búsqueda sistemática que intenta construir soluciones paso a paso y retrocede ("backtrack") cuando una opción no lleva a una solución válida.

En este caso:
1. Se intenta colocar una reina en una fila del tablero.
2. Antes de colocarla, se verifica que no esté amenazada por ninguna reina ya ubicada.
3. Si es válida, se pasa a la siguiente fila y se repite el proceso.
4. Si no hay posiciones posibles, el algoritmo retrocede a la fila anterior y prueba una nueva posición.
5. De esta forma, se exploran **todas las configuraciones posibles** del tablero hasta encontrar **todas las soluciones válidas**.

---

## ⚙️ Tecnologías Utilizadas
- Lenguaje: **Java**
- Entorno de ejecución: **Consola / Terminal**
- Paradigma: **Programación orientada a objetos**
- Algoritmo principal: **Backtracking**

---

## 🚀 Ejecución del Proyecto

### 1. Clonar el repositorio
```bash
git clone https://github.com/JuanPabloSimon/RetoOchoDamas.git
cd RetoOchoDamas
```

### 2. Compilar los archivos Java
```bash
javac -d out src/org/example/OchoReinas.java
```
*Si no usás estructura de carpetas, podés simplemente ejecutar:*
```bash
javac OchoReinas.java
```
### 3. Ejecutar el programa
```bash
java org.example.OchoReinas
```
o, si compilaste en el mismo directorio:
```bash
java OchoReinas
```

💡 *El programa imprimirá en consola todas las configuraciones posibles del tablero donde las ocho reinas no se atacan.*

## 🧩 Estructura del Proyecto
```bash
RetoOchoDamas/
├── src/
│   └── org/example/
│       └── OchoReinas.java   # Clase principal con el algoritmo completo
├── out/                      # Archivos compilados (generados por javac)
└── README.md                 # Archivo de documentación
```

## 🧮 Ejemplo de Salida
```css
Q  .  .  .  .  .  .  .
.  .  .  Q  .  .  .  .
.  .  .  .  .  .  Q  .
.  .  .  .  Q  .  .  .
.  Q  .  .  .  .  .  .
.  .  .  .  .  Q  .  .
.  .  Q  .  .  .  .  .
.  .  .  .  .  .  .  Q

---------------------------------
Q  .  .  .  .  .  .  .
.  .  .  .  Q  .  .  .
.  .  .  .  .  .  Q  .
.  .  Q  .  .  .  .  .
.  .  .  .  .  Q  .  .
.  Q  .  .  .  .  .  .
.  .  .  Q  .  .  .  .
.  .  .  .  .  .  .  Q
---------------------------------
...
```
## 👨‍💻 Autor

Desarrollado por: Juan Pablo Simón
📍 Proyecto universitario – Instituto Tecnológico Universitario
📆 Año: 2025
