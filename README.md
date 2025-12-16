### Actividad Sumativa 3: Interfaces e integración con colecciones genéricas

#### Autor del proyecto

Nombre: Benjamin Jesus Piñeiro Ramos
Asignatura: Desarrollo orientado a objetos 1
Profesor: Pablo Andrés Vilches Valenzuela
Carrera: Analista Programador Computacional

#### Descripcion del proyecto

En esta octava semana se desarrolla la actividad “Integrando interfaces, polimorfismo y estructuras dinámicas”, en la cual el sistema de la empresa Salmontt continúa su evolución incorporando nuevas herramientas orientadas a mejorar su flexibilidad y mantenibilidad. Sobre la base del modelo creado en semanas anteriores, se añaden interfaces para estandarizar comportamientos, se amplía el uso del polimorfismo junto con validaciones mediante instanceof y se integran estructuras dinámicas que permiten gestionar objetos de forma más eficiente. Además, se implementa una interfaz gráfica sencilla que simula el ingreso y visualización de datos, acercando el sistema a un entorno más práctico para operadores internos y reforzando su capacidad de crecimiento dentro del proyecto.

#### Estructura de clases y paquetes

```
📁src/
├── ui/
│   └── Main.java                
│
├── data/
│   └── gestorUnidades.java      
│
└──model/
       └── unidadOperativa.java       
       └── centroCultivo.java   
       └── plantaProceso.java
       └── registrable (interfaz)
       └── persona.java
       └── empleado.java
       └── proveedor.java
```

#### Como ejecutar metodo Main 
1-Clonar o descargar el proyecto en tu computador.
```
https://github.com/benjapineiro/SalmonttApp-S8.git
```
2-Abrir el proyecto en tu IDE.

3-Ubicar la clase Main dentro del paquete ui.

4- Ejecutar el método main haciendo clic en Run sobre la clase.

5- Revisar la consola, donde se mostrará la información cargada y procesada por el sistema.
