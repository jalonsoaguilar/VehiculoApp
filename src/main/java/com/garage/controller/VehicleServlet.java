package com.garage.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.garage.facade.VehiculoFacade;
import com.garage.model.Vehicle;
import jakarta.ejb.EJB;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controlador web para la gestión de vehículos.
 * Recibe peticiones HTTP y las traduce en operaciones CRUD.
 * Debe mostrar mensajes claros en caso de error de negocio.
 */
@WebServlet("/vehicles")
public class VehicleServlet extends HttpServlet {
    @EJB
    private VehiculoFacade facade = new VehiculoFacade();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Vehicle> vehicles = facade.listar();
            request.setAttribute("vehicles", vehicles);
            request.getRequestDispatcher("/vehicles.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    String plate = request.getParameter("plate");
    String brand = request.getParameter("brand");
    String model = request.getParameter("model");
    String owner = request.getParameter("owner");
    String color = request.getParameter("color");

    int year = 0; // Default value in case of a parsing error
    String yearParam = request.getParameter("year");

    if (yearParam != null && !yearParam.isEmpty()) {
        try {
            year = Integer.parseInt(yearParam);
        } catch (NumberFormatException e) {
            // Log the error or handle it as needed
            System.err.println("Invalid year format: " + yearParam);
        }
    }

    Vehicle newVehicle = new Vehicle(0, plate, brand, model, year, owner, color);

    try {
        facade.agregar(newVehicle);
    } catch (SQLException e) {
        throw new ServletException(e);
    }
    response.sendRedirect("vehicles");
}
}