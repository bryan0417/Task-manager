package com.taskmanager.resource;

import com.taskmanager.config.DBConnection;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import java.sql.Connection;

@Path("/db-test")
public class TestDBResource {

    @GET
    public String testConnection() {

        try (Connection conn = DBConnection.getConnection()) {

            if (conn != null) {
                return "Conexion Oracle exitosa";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }

        return "No conectado";
    }
}