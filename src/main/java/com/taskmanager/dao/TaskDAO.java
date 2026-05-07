package com.taskmanager.dao;

import com.taskmanager.config.DBConnection;
import com.taskmanager.model.Task;
import oracle.jdbc.OracleTypes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {


    /**
     * Función para obtener todas las tareas
     * @return
     */
    public List<Task> getAllTasks() {

        List<Task> tasks = new ArrayList<>();

        String sql = "{call TASK_PKG.GET_ALL_TASKS(?)}";

        try (
                Connection conn = DBConnection.getConnection();
                CallableStatement stmt = conn.prepareCall(sql)
        ) {

            stmt.registerOutParameter(1, OracleTypes.CURSOR);

            stmt.execute();

            ResultSet rs = (ResultSet) stmt.getObject(1);

            while (rs.next()) {

                Task task = new Task();

                task.setTaskId(rs.getInt("TASK_ID"));
                task.setTitle(rs.getString("TITLE"));
                task.setDescription(rs.getString("DESCRIPTION"));
                task.setCompleted(rs.getInt("COMPLETED"));
                task.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                task.setUpdatedAt(rs.getTimestamp("UPDATED_AT"));

                tasks.add(task);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

    /**
     * Función para obtener una tarea en especifico
     * @param id
     * @return
     */
    public Task getTaskById(int id) {

        Task task = null;

        String sql = "{call TASK_PKG.GET_TASK_BY_ID(?, ?)}";

        try (
                Connection conn = DBConnection.getConnection();
                CallableStatement stmt = conn.prepareCall(sql)
        ) {

            stmt.setInt(1, id);

            stmt.registerOutParameter(2, OracleTypes.CURSOR);

            stmt.execute();

            ResultSet rs = (ResultSet) stmt.getObject(2);

            if (rs.next()) {

                task = new Task();

                task.setTaskId(rs.getInt("TASK_ID"));
                task.setTitle(rs.getString("TITLE"));
                task.setDescription(rs.getString("DESCRIPTION"));
                task.setCompleted(rs.getInt("COMPLETED"));
                task.setCreatedAt(rs.getTimestamp("CREATED_AT"));
                task.setUpdatedAt(rs.getTimestamp("UPDATED_AT"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return task;
    }

    /**
     * Función para crear una tarea
     * @param task
     * @return
     */
    public int createTask(Task task) {

        int generatedId = 0;

        String sql = "{call TASK_PKG.CREATE_TASK(?, ?, ?)}";

        try (
                Connection conn = DBConnection.getConnection();
                CallableStatement stmt = conn.prepareCall(sql)
        ) {

            stmt.setString(1, task.getTitle());

            stmt.setString(2, task.getDescription());

            stmt.registerOutParameter(3, Types.INTEGER);

            stmt.execute();

            generatedId = stmt.getInt(3);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return generatedId;
    }

    /**
     * Función para actualizar una tarea
     * @param task
     * @return
     */
    public boolean updateTask(Task task) {

        String sql = "{ call TASK_PKG.UPDATE_TASK(?, ?, ?, ?) }";

        try (
                Connection con = DBConnection.getConnection();
                CallableStatement cs = con.prepareCall(sql)
        ) {

            cs.setInt(1, task.getTaskId());
            cs.setString(2, task.getTitle());
            cs.setString(3, task.getDescription());
            cs.setInt(4, task.getCompleted());

            cs.execute();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Función para eliminar una tarea
     * @param id
     * @return
     */
    public boolean deleteTask(int id) {

        String sql = "{ call TASK_PKG.DELETE_TASK(?) }";

        try (
                Connection con = DBConnection.getConnection();
                CallableStatement cs = con.prepareCall(sql)
        ) {

            cs.setInt(1, id);
            cs.execute();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
