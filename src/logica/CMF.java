---
config:
  fontFamily: '''Merriweather Variable'', serif'
  theme: neutral
  themeVariables:
    fontFamily: '''Merriweather Variable'', serif'
---
classDiagram
direction TB
    class Empleado {
	    -String nombre
	    -String apellidos
	    -String numeroIdentidad
	    -LocalDate fechaInicioLaboral
      +String getNombre()
    }

    class Medico {
	    -String numeroRegistroMedico
	    -LocalDate fechaInscripcionCMF
    }

    class Enfermera {
	    -boolean tieneLicenciatura
	    -int aniosExperiencia
    }

    class CMF {
	    -int numero
	    -String nombrePoliclinico
	    -String nombreDirectorPoliclinico
    }

    class Paciente {
	    -String numeroHistoriaClinica
	    -String nombre
	    -String apellidos
	    -int edad
	    -Sexo sexo
	    -ArrayList~String~ enfermedadesCronicas
	    -boolean vacunacion
	    -Boolean embarazada
	    -LocalDate fechaUltimaPruebaCitologica
	    +estaEnRiesgo() boolean
    }

    class Sexo {
	    MASCULINO
	    FEMENINO
    }

    class HistoriaClinica {
	    -String numero
	    -ArrayList~Consulta~ consultas
	    +agregarConsulta(Consulta consulta) void
    }

    class Consulta {
	    -LocalDate fecha
	    -String diagnostico
	    -String tratamiento
	    -ArrayList~String~ indicacionesComplementarias
	    -boolean remitidoEspecialidad
    }

    class HojaDeCargo {
	    -LocalDate fecha
	    -ArrayList~RegistroAtencion~ registros
    }

    class RegistroAtencion {
	    -String diagnostico
	    -Paciente paciente
    }

    class Analisis {
	    -String tipo
	    -LocalDate fecha
	    -String resultado
    }

	<<abstract>> Empleado
	<<enum>> Sexo

    Empleado <|-- Medico
    Empleado <|-- Enfermera
    CMF "1" --> "1" Medico
    CMF "1" --> "1" Enfermera
    CMF "1" --* "0..*" Paciente
    Paciente "1" --* "1" HistoriaClinica
    HistoriaClinica "1" *-- "0..*" Consulta
    HistoriaClinica "1" --> "0..*" Analisis
    HojaDeCargo "1" *-- "0..*" RegistroAtencion
    RegistroAtencion "*" --* "1" Paciente
    Paciente --> Sexo
