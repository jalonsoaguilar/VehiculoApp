Sistema de Gestión de Vehículos (VehicleApp)
Este proyecto implementa un sistema básico de gestión de vehículos (CRUD), desarrollado utilizando tecnologías Jakarta EE y el patrón Modelo-Vista-Controlador (MVC) para garantizar una arquitectura escalable y mantenible.

1. Arquitectura y Componentes (MVC)
El sistema está organizado en capas lógicas claras para separar las responsabilidades del código:

Capa	Componente Principal	Responsabilidad
Presentación	Vistas de la UI	JSP y CSS. Encargada de la interacción con el usuario y el estilo.
Control	VehicleServlet.java	Controller. Recibe peticiones, invoca la lógica de negocio y redirige a la vista apropiada.
Negocio/Servicio	VehiculoFacade.java	Implementa la lógica de negocio y las reglas críticas (ej: validación de placa única).
Persistencia	VehiculoDAO.java	Maneja el acceso y las operaciones CRUD directas con la Base de Datos.

Exportar a Hojas de cálculo
2. Flujo de Trabajo y Calidad de Código
2.1. Convenciones de Nombres
Se siguen las convenciones estándar de Java para asegurar la coherencia:

Clases/Interfaces: PascalCase (e.g., VehicleServlet).

Métodos/Variables: camelCase (e.g., agregarVehiculo()).

Constantes: SCREAMING_SNAKE_CASE (e.g., MAX_YEAR).

2.2. Documentación (Javadoc)
La documentación Javadoc es obligatoria en todos los métodos y clases públicas. Se debe incluir:

Una descripción clara del propósito.

Uso de etiquetas @author, @param, @return y @throws donde sea necesario.

2.3. Uso de GIT y Flujo
Se utiliza un flujo basado en Git Flow Básico:

Las nuevas características (feature) se desarrollan en ramas separadas.

La fusión a la rama develop requiere un Merge Request (MR) con una revisión de código y la verificación del cumplimiento del Javadoc.

La rama main solo contiene código estable, listo para producción.

3. Pruebas de Reglas de Negocio
El sistema aplica validaciones estrictas en la capa de Negocio (VehiculoFacade) para prevenir datos inconsistentes.

Regla de Negocio	Caso de Prueba (Test Manual)	Resultado Esperado	Capa de Validación
Placa Única	Intentar agregar un vehículo con una placa (ETM535) que ya existe.	El sistema rechaza el registro, lanza una excepción y muestra un mensaje de error: "La placa ya está registrada."	Facade
Año Válido	Intentar registrar un vehículo con el año 1890.	El Servlet o la lógica de negocio debe detener la operación y mostrar un mensaje sobre el rango de años válido.	Servlet/Facade

4. Diagrama de Secuencia (Agregar Vehículo)
El diagrama muestra el flujo de la aplicación cuando un usuario intenta agregar un vehículo, detallando la interacción entre las capas y el manejo de la validación de la Placa Única.

Fragmento de código

sequenceDiagram
    actor Usuario
    participant Navegador
    participant VehicleServlet
    participant VehiculoFacade
    participant VehiculoDAO
    participant BaseDeDatos

    Usuario->>Navegador: 1. Envía formulario POST
    Navegador->>VehicleServlet: 2. POST /vehicles?action=add
    VehicleServlet->>VehiculoFacade: 3. agregarVehiculo(datos)
    VehiculoFacade->>VehiculoDAO: 4. existePlaca(placa)
    
    alt Placa ya existe (Falla)
        VehiculoDAO->>VehiculoFacade: 5a. Retorna TRUE
        VehiculoFacade->>VehicleServlet: 6a. Lanza ExcepcionDeNegocio
        VehicleServlet->>Navegador: 7a. Muestra error y formulario
    else Placa es única (Éxito)
        VehiculoDAO->>BaseDeDatos: 5b. Guardar (INSERT)
        BaseDeDatos->>VehicleServlet: 6b. Éxito
        VehicleServlet->>Navegador: 7b. Redirige a GET /vehicles (Listado)
    end
5. Ejecución del Sistema
Requisitos: JDK 17+, Servidor de Aplicaciones (compatible con Jakarta EE 10 como GlassFish 7+).

Configuración: Verificar la configuración del recurso JDBC jdbc/garageDB en el servidor y el uso de jakarta.sql.DataSource en web.xml.

Inicio: El archivo web.xml está configurado para que la URL base de la aplicación redirija automáticamente a /vehicles.

Acceso: http://localhost:8080/VehicleApp/vehicles
