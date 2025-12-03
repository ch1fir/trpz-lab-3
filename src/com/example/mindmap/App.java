package com.example.mindmap;

import com.example.mindmap.db.JdbcConnectionProvider;
import com.example.mindmap.repositories.JdbcMindMapRepository;
import com.example.mindmap.repositories.JdbcUserRepository;
import com.example.mindmap.services.AuthService;
import com.example.mindmap.services.MindMapService;
import com.example.mindmap.ui.LoginForm;

import javax.swing.*;

public class App {
    public static void main(String[] args) {

        JdbcConnectionProvider connectionProvider = new JdbcConnectionProvider();
        JdbcUserRepository userRepo = new JdbcUserRepository(connectionProvider);
        JdbcMindMapRepository mapRepo = new JdbcMindMapRepository(connectionProvider);

        AuthService authService = new AuthService(userRepo);
        MindMapService mindMapService = new MindMapService(mapRepo);

        SwingUtilities.invokeLater(() -> {
            new LoginForm(authService, mindMapService).setVisible(true);
        });
    }
}
