# Organizador de Ferias

Sistema de gestión para organizar ferias: feriantes, carritos de comida, comité organizador, documentación, mensajes, calendario e informes. Desarrollado con **Java, Spring Boot, Thymeleaf y MySQL** como proyecto final de la Tecnicatura Superior en Desarrollo de Software, a partir de una situación real de una feria de mi ciudad.

> Los datos que se ven en las capturas son de prueba.

## El problema

Los organizadores de la feria llevaban el control de participantes, permisos y fechas de forma manual. Este sistema centraliza esa información para:

- Saber quién participa en cada feria y con qué puesto o carrito.
- Controlar la documentación de cada participante (habilitación municipal, libreta sanitaria, contratos).
- Avisar a feriantes y carritos de novedades y cambios.
- Medir cómo le fue a la feria: participación, asistencia y gastos.

## Funcionalidades

| Módulo | Qué permite |
|---|---|
| **Login** | Acceso con usuario y contraseña. |
| **Feriantes** | Alta, consulta, edición y baja. Datos de contacto, emprendimiento, categoría, puesto asignado y pertenencia al comité. |
| **Carritos de comida** | Alta, consulta, edición y baja. Necesidades técnicas (agua, electricidad, gas) y documentación (libreta sanitaria, habilitación municipal). |
| **Comité organizador** | Búsqueda por nombre, apellido o DNI, y alta o baja de feriantes en el comité. |
| **Ferias** | Crear, ver, editar y eliminar ferias: participantes, gastos, fecha, horario, ubicación y entretenimientos (con precio y horario). |
| **Calendario** | Vista mensual de las ferias creadas, con acceso al detalle de cada una. |
| **Mensajes** | Envío de mensajes a feriantes y carritos seleccionados, eligiendo el canal (email, SMS o ambos). |
| **Documentos** | Subir, ver, descargar y eliminar archivos. |
| **Informes** | Por rango de fechas: total de ferias, participantes, promedios, gasto total y por feria, y ranking de feriantes con su porcentaje de asistencia. |

## Tecnologías

- **Lenguaje:** Java 17
- **Framework:** Spring Boot 3.5.6
- **Vistas:** Thymeleaf, HTML5 y CSS3
- **Base de datos:** MySQL
- **Build:** Maven 
- **Control de versiones:** Git y GitHub

Todas son herramientas de código abierto, por lo que el sistema no requiere licencias.

## Arquitectura

El proyecto está organizado en capas:

```
src/main/java/com/proyecto/feria
├── Model/        # entidades del dominio
├── config/       # configuración de la aplicación
├── controller/   # reciben las peticiones y devuelven las vistas
├── repository/   # acceso a la base de datos
└── service/      # lógica de negocio
src/main/resources
├── templates/    # vistas Thymeleaf
└── static/       # estilos, imágenes y otros recursos
```
![Diagrama de clasese](docs/imgs/diagrama-de-clases.png)

## Capturas

![Panel de inicio](docs/imgs/inicio.png)
![Gestión de ferias](docs/imgs/ferias.png)
![Informe de ferias](docs/imgs/informe.png)
![Calendario](docs/imgs/calendario.png)

## Documentación

- 📘 [Manual de usuario](docs/Manual-de-usuario.pdf): guía paso a paso de cada sección del sistema.

## Proceso de trabajo

El proyecto se desarrolló siguiendo estas etapas:

1. **Relevamiento** de las necesidades de la feria.
2. **Análisis de viabilidad** técnica y económica, con estimación de costos y tiempos.
3. **Diseño** de los módulos y del modelo de datos.
4. **Desarrollo** del sistema.
5. **Documentación** y manual de usuario.

## Autor

**Lucas Barrios**: Técnico Superior en Desarrollo de Software
[GitHub](https://github.com/LucasBarrios064) · [LinkedIn](www.linkedin.com/in/lucas-barrios-bbab13240) · [Portfolio]([https://TU-PORTFOLIO.vercel.app](https://portfolio-lucas-barrios.vercel.app/)) · lucasbarrios081@gmail.com
