# Patrones de diseno en el modelo del proyecto

Este documento se enfoca en `src/modelo/*.java`. La idea es responder que
patrones de diseno aparecen en el modelo de dominio y donde estan, sin
mezclarlos con los patrones de la interfaz Swing.

## Resumen rapido

| Patron / concepto | Tipo | Donde se usa |
|---|---|---|
| Domain Model (capa de dominio) | Arquitectonico | `src/modelo/*.java` |
| Generalizacion / herencia | GoF relacionado | `Empleado` -> `Medico`, `Enfermera` |
| Objeto agregado / Composite estructural | Estructural | `CMF`, `HistoriaClinica`, `HojaDeCargo` |
| Value Object / Enum | Creacional ligero | `Sexo` |
| Objeto de asociacion | Modelado | `RegistroAtencion` |
| Information Expert | GRASP | `Paciente.estaEnRiesgo()`, setters |
| Creator | GRASP | `CMF.agregarPaciente`, `HistoriaClinica`, `HojaDeCargo` |
| Protected Variations | GRASP | validaciones en setters |
| Baja cohesion / bajo acoplamiento | GRASP | paquetes `modelo` e `interfaz` |

Importante: el modelo no usa patrones GoF clasicos como Singleton,
Observer, Strategy o State. Tiene un **modelo de dominio con herencia y
agregacion**, y aplicar los principios GRASP de asignacion de
responsabilidades. Abajo se explica que si existe y que patron se podria
aplicar si se quiere formalizar.

## 1. Domain Model

Todo el paquete `modelo` representa el dominio del consultorio: un `CMF`
con su `Medico`, `Enfermera` y lista de `Paciente`; cada `Paciente` tiene una
`HistoriaClinica` con `Consulta` y `Analisis`; y existe una `HojaDeCargo`
con `RegistroAtencion`.

El modelo no solo guarda datos: tambien tiene reglas de negocio.

- `Paciente.estaEnRiesgo()` (`Paciente.java:29`) decide si el paciente esta
  en riesgo segun edad, enfermedades cronicas, embarazo, sexo y fecha de la
  ultima prueba citologica.
- Cada setter valida invariantes:
  - `Paciente.setEdad` limita a `0..120` (`Paciente.java`).
  - `Paciente.setFechaUltimaPruebaCitologica` prohibe fechas futuras.
  - `Consulta.setFecha`, `Analisis.setFecha`, `HojaDeCargo.setFecha` y
    `Medico.setFechaInscripcionCMF` tambien prohiben fechas futuras.
  - `Empleado.setNumeroIdentidad` exige 11 digitos.
  - `Enfermera.setAniosExperiencia` exige `> 0`.
  - `Medico.setFechaInscripcionCMF` y `Enfermera.setFechaInicioLaboral`
    exigen fecha obligatoria.

El modelo depende solo de `java.time` y `java.util`, nunca de Swing. Por eso
es reutilizable y testeable sin interfaz grafica. Esta es la mitad "Model" de
un MVC en capas; la vista y el controlador viven en `interfaz`.

## 2. Generalizacion / herencia

`Empleado` (`Empleado.java:3`) es una clase abstracta con los atributos y
validaciones comunes a todo empleado:

- `nombre`, `apellidos`, `numeroIdentidad`
- validacion de nombre no vacio y de identidad de 11 digitos

De ella heredan:

- `Medico` (`Medico.java:5`): agrega `numeroRegistroMedico` y
  `fechaInscripcionCMF`.
- `Enfermera` (`Enfermera.java:5`): agrega `tieneLicenciatura`,
  `fechaInicioLaboral` y `aniosExperiencia`.

Uso: `CMF` declara `Medico medico` y `Enfermera enfermera` como tipos
separados, no un `Empleado` generico. La herencia se usa para reutilizar
validaciones y datos comunes, no para polimorfismo. `Empleado` no define
metodos abstractos.

Si se quisiera sacar mas provecho del patron se podria agregar un metodo
polimorfico (por ejemplo `calcularRol()` o `resumen()`), pero hoy la
herencia cumple solo una funcion de reutilizacion.

## 3. Agregados / composicion tipo Composite

Aunque no hay una interfaz comun de componente hoja/compuesto, el modelo
forma un arbol de agregados claramente definido:

```mermaid
classDiagram
    CMF "1" --> "1" Medico
    CMF "1" --> "1" Enfermera
    CMF "1" *-- "0..*" Paciente
    Paciente "1" --> "1" HistoriaClinica
    HistoriaClinica "1" *-- "0..*" Consulta
    HistoriaClinica "1" *-- "0..*" Analisis
    HojaDeCargo "1" *-- "0..*" RegistroAtencion
    RegistroAtencion "1" --> "1" Paciente
```

- `CMF` es la raiz del agregado de pacientes.
- `HistoriaClinica` es la raiz de consultas y analisis.
- `HojaDeCargo` es la raiz de los registros de atencion del dia.
- `Paciente` apunta a su `HistoriaClinica`.

Los metodos de agregado mantienen la coleccion encapsulada:

- `CMF.agregarPaciente(Paciente)` (`CMF.java:63`)
- `HistoriaClinica.agregarConsulta(Consulta)` (`HistoriaClinica.java:33`)
- `HistoriaClinica.agregarAnalisis(Analisis)` (`HistoriaClinica.java:37`)
- `HojaDeCargo.agregarRegistro(RegistroAtencion)` (`HojaDeCargo.java:34`)
- `Paciente.agregarEnfermedadCronica(String)` (`Paciente.java`)

`HistoriaClinica` y `HojaDeCargo` inicializan sus listas en el constructor,
igual que `CMF` y `Consulta`. Eso evita `NullPointerException` al agregar.

## 4. Value Object / Enum

`Sexo` (`Sexo.java`) es un `enum` con `MASCULINO` y `FEMENINO`. Se usa en
`Paciente` como atributo de tipo y reduce el uso de cadenas o booleanos
ambiguos. Es un objeto de valor: no tiene identidad, solo el valor.

`LocalDate` en `Consulta`, `Analisis`, `HojaDeCargo`, `Medico` y `Enfermera`
tambien se utiliza como objeto de valor inmutable para fechas.

## 5. Objeto de asociacion

`RegistroAtencion` (`RegistroAtencion.java`) relaciona un `diagnostico` con
un `Paciente` dentro de la `HojaDeCargo`. No es una entidad independiente
con ciclo de vida propio: existe para representar la fila de la hoja. Es un
objeto de asociacion con atributo propio (el diagnostico), similar a una
"clase de asociacion" del diagrama UML.

## 6. Patrones GRASP aplicados

### Information Expert

Cada clase tiene la responsabilidad de los datos que almacena:

- `Paciente.estaEnRiesgo()` conoce todos los criterios de riesgo y los
  evalua usando sus propios campos.
- Los setters validan las reglas de cada atributo dentro de la clase duena
  del dato (`Empleado`, `Medico`, `Enfermera`, `Consulta`, `Analisis`,
  `HojaDeCargo`, `Paciente`).
- `CMF` solo conoce y gestiona sus medicos, enfermera y pacientes.

Beneficio: no hay un "validador externo" con `if` repartidos por la ventana.

### Creator

Las clases que contienen o agregan objetos son las que exponen los metodos
de alta:

- `CMF` crea/guarda la lista de `Paciente`.
- `HistoriaClinica` guarda `Consulta` y `Analisis`.
- `HojaDeCargo` guarda `RegistroAtencion`.
- `Consulta` guarda sus indicaciones y `Paciente` sus enfermedades cronicas.

Beneficio: las colecciones no se modifican desde afuera; se usan metodos con
nombre de dominio (`agregarPaciente`, `agregarConsulta`).

### Protected Variations

Las validaciones estan dentro de los setters y constructores. Si cambia una
regla (por ejemplo, el rango de edad valido), se modifica una sola clase y
quien la use sigue funcionando sin cambios:

- `Paciente.setEdad` (`0..120`)
- `Empleado.setNumeroIdentidad` (`\\d{11}`)
- `Enfermera.setAniosExperiencia` (`> 0`)
- fechas no futuras en `Consulta`, `Analisis`, `HojaDeCargo`, `Medico`,
  `Enfermera` y `Paciente`

### Low Coupling y High Cohesion

- El paquete `modelo` solo depende de si mismo, de `java.time` y de
  `java.util`. No importa nada de `interfaz`.
- Cada clase agrupa datos y reglas de una misma entidad.
- `VentanaPrincipal` no accede a campos privados: usa getters y metodos
  `agregar...`.

## 7. Patrones que NO estan en el modelo

Para no forzar patrones donde no existen:

- **Singleton:** no hay. `VentanaPrincipal` crea un unico `CMF` con
  `private final CMF cmf = new CMF();`, pero el modelo no lo impone; se
  podrian crear varios `CMF` en otros contextos.
- **Factory / Factory Method:** no hay fabricas en `modelo`. Los objetos se
  crean con `new` y constructores con parametros.
- **Builder:** los constructores de `Paciente`, `Consulta`, `Empleado`, etc.
  reciben varios parametros, pero no hay un builder.
- **Strategy:** las reglas de `estaEnRiesgo()` son `if` fijos, no
  estrategias intercambiables.
- **State:** no hay estados de objeto con transiciones.
- **Observer:** no hay eventos ni listeners en el modelo.
- **Decorator / Adapter:** no aplican al dominio actual.
- **Repository:** no hay persistencia; los datos viven en memoria.

## 8. Patrones que se podrian aplicar en el modelo (propuestas)

Si se desea justificar patrones GoF dentro del modelo para el informe:

1. **Builder** para `Paciente` o `Consulta`, que tienen muchos campos
   opcionales (`embarazada`, `vacunacion`, `fechaUltimaPruebaCitologica`,
   `indicacionesComplementarias`, etc.). Evita constructores largos y
   setters encadenados.
2. **Strategy** para las reglas de riesgo del paciente:
   `EstrategiaRiesgo` con implementaciones `RiesgoPorEdad`,
   `RiesgoPorEnfermedadCronica`, `RiesgoPorEmbarazo`, `RiesgoPorVacunacion`
   y `RiesgoPorCitologia`. `Paciente.estaEnRiesgo()` las recorreria.
3. **Factory Method** para validar y crear empleados o registros de forma
   centralizada (`EmpleadoFactory.crearMedico(...)`, etc.).
4. **Repository** si se agrega persistencia: `PacienteRepository`,
   `CMFRepository`, con interfaz en `modelo` e implementacion en memoria o
   archivo.
5. **State** para el ciclo de vida de una `Consulta` (registrada, remitida,
   atendida) si se agregan mas estados que el booleano
   `remitidoEspecialidad`.
6. **Null Object** para `HistoriaClinica` o `Medico` no asignado, y asi
   evitar comprobaciones `== null` en la interfaz.

Estas mejoras no estan implementadas; son opciones para que el modelo use
patrones GoF mas reconocibles sin cambiar el comportamiento actual.
