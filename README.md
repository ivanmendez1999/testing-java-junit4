Proyecto de Pruebas: Testing25082025

Este proyecto está hecho en Java con Maven y Spring Boot. El objetivo es practicar pruebas unitarias usando JUnit 4. Se incluyen dos clases simples (MoneyUtil y FizzBuzz) y sus respectivas pruebas.

Estructura del Proyecto

Testing25082025/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── MoneyUtil.java
│   │       └── FizzBuzz.java
│   └── test/
│       └── java/
│           ├── MoneyUtilTest.java
│           └── FizzBuzzTest.java
├── pom.xml
└── .gitignore

Tecnologías Usadas
Java 17
Maven
Spring Boot 3.5.3
JUnit 4.13.2

Clases probadas

**MoneyUtil
Clase que formatea números como dinero. Ejemplos:
MoneyUtil.format(1000) → $1000.00
MoneyUtil.format(-1000.0, "€") → -€1000.00

Pruebas incluidas:
Formato con símbolo por defecto
Formato con símbolo personalizado
Manejo de números negativos
Excepción si el símbolo es null


**FizzBuzz

Genera una lista del 1 al 100 con estas reglas:
Múltiplos de 3 → "Fizz"
Múltiplos de 5 → "Buzz"
Múltiplos de ambos → "FizzBuzz"
Otros → número como texto

Pruebas incluidas:
Verifica "Fizz", "Buzz" y "FizzBuzz" en posiciones correctas
Verifica números normales como "1", "2", "7"
Verifica que la lista tenga 100 elementos


