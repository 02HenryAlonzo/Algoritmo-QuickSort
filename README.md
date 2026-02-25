# 📊 Algoritmo — QuickSort

## 📌 Descripción del Proyecto

En este proyecto se implementó el algoritmo **QuickSort** en Java, utilizando el último elemento del arreglo como pivote.

El objetivo fue analizar el comportamiento del algoritmo bajo distintos escenarios y tamaños de entrada, midiendo el tiempo de ejecución y observando cómo se relaciona con su complejidad teórica.

---

## ⚙️ Implementación

Características principales:

- QuickSort
- Pivote = último elemento
- Uso de recursividad
- Medición de tiempo con `System.nanoTime()`
- Promedio de 3 ejecuciones por escenario
- Verificación automática de correctitud

---

## 🧪 Escenarios Evaluados

Se analizaron 5 escenarios:

| Escenario        | Descripción |
|------------------|------------|
| Aleatorio        | Valores generados al azar |
| Ordenado         | Arreglo en orden ascendente |
| Inverso          | Arreglo en orden descendente |
| Repetidos        | Solo 5 valores distintos |
| Casi Ordenado    | Arreglo ordenado con pequeños intercambios |

Tamaños evaluados:
- 100
- 1,000
- 5,000
- 10,000

---

## 📈 Resultados

Se generó una gráfica en formato PDF donde se comparan los tiempos de ejecución en milisegundos para cada escenario.

Los resultados muestran que:

- El caso **Aleatorio** mantiene un comportamiento cercano a O(n log n).
- Los casos **Ordenado** e **Inverso** presentan un crecimiento considerable, reflejando el peor caso O(n²).
- El escenario **Casi Ordenado** demuestra mejor rendimiento que el totalmente ordenado.
- La elección del pivote influye directamente en el desempeño del algoritmo.

---

## 🧠 Conclusión

Este análisis permitió comprobar de forma práctica cómo la teoría de complejidad se refleja en los resultados experimentales.

El uso del último elemento como pivote provoca particiones desbalanceadas cuando el arreglo ya está ordenado, lo que genera el peor caso del algoritmo.

---

## 🤖 Uso de Inteligencia Artificial

Para la construcción del algoritmo y el análisis del proyecto se utilizó apoyo de ChatGPT, principalmente para:

- Planificar la estructura del programa
- Organizar los escenarios de prueba
- Redactar el informe final

El código fue comprendido, adaptado y probado manualmente antes de su entrega.

---

## 📝 Prompt Utilizado

A continuación se incluye el prompt base utilizado para generar el código del algoritmo:

Necesito implementar el algoritmo QuickSort clásico en Java para un curso de Estructura de Datos.
Debe utilizar el último elemento como pivote, incluir medición de tiempo con System.nanoTime(),
probar distintos escenarios (aleatorio, ordenado, inverso y repetidos)
y generar resultados que permitan analizar el comportamiento del algoritmo según su complejidad teórica.
El código debe ser claro, estructurado y adecuado.



✍️ Autor: Henry Alonzo  
Curso: Estructura de Datos