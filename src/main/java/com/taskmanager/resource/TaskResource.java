package com.taskmanager.resource;

import com.taskmanager.dao.TaskDAO;
import com.google.gson.Gson;
import com.taskmanager.model.Task;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/tasks")
public class TaskResource {

    /**
     * Endpoints para recibir los requests
     */

    private final TaskDAO taskDAO = new TaskDAO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String getTasks() {

        Gson gson = new Gson();

        return gson.toJson(
                taskDAO.getAllTasks()
        );
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String getTaskById(@PathParam("id") int id) {

        Gson gson = new Gson();

        return gson.toJson(
                taskDAO.getTaskById(id)
        );
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String createTask(String json) {

        Gson gson = new Gson();

        Task task = gson.fromJson(json, Task.class);

        int id = taskDAO.createTask(task);

        return gson.toJson(
                "Task creada con ID: " + id
        );
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String updateTask(@PathParam("id") int id, String json) {

        Gson gson = new Gson();

        Task task = gson.fromJson(json, Task.class);
        task.setTaskId(id);

        boolean updated = taskDAO.updateTask(task);

        return gson.toJson(
                updated ? "Task actualizada correctamente" : "No se pudo actualizar la task"
        );
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String deleteTask(@PathParam("id") int id) {

        Gson gson = new Gson();

        boolean deleted = taskDAO.deleteTask(id);

        return gson.toJson(
                deleted ? "Task eliminada correctamente" : "No se pudo eliminar la task"
        );
    }
}
