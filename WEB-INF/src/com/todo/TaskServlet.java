package com.todo;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/tasks")
public class TaskServlet extends HttpServlet {

    // VIEW all tasks
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String json = "";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM tasks");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Task task = new Task(rs.getInt("id"),
                        rs.getString("task_name"), rs.getString("status"));
                if (!json.isEmpty()) json += ",";
                json += task.toJson();
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().print("[" + json + "]");
    }

    // ADD, EDIT, STATUS and DELETE
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String status = request.getParameter("status");

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps;
            if (action.equals("add")) {
                ps = con.prepareStatement("INSERT INTO tasks (task_name) VALUES (?)");
                ps.setString(1, name);
            } else if (action.equals("edit")) {
                ps = con.prepareStatement("UPDATE tasks SET task_name=? WHERE id=?");
                ps.setString(1, name);
                ps.setString(2, id);
            } else if (action.equals("status")) {
                ps = con.prepareStatement("UPDATE tasks SET status=? WHERE id=?");
                ps.setString(1, status);
                ps.setString(2, id);
            } else {
                ps = con.prepareStatement("DELETE FROM tasks WHERE id=?");
                ps.setString(1, id);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}