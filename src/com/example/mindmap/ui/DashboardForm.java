package com.example.mindmap.ui;

import com.example.mindmap.entities.MindMap;
import com.example.mindmap.entities.User;
import com.example.mindmap.services.MindMapService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardForm extends JFrame {

    private final User user;
    private final MindMapService mindMapService;

    private DefaultListModel<MindMap> listModel;
    private JList<MindMap> mapsList;

    public DashboardForm(User user, MindMapService mindMapService) {
        super("Mind Map - Dashboard");
        this.user = user;
        this.mindMapService = mindMapService;

        initComponents();
        loadMaps();
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(500, 320);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        top.add(new JLabel("Logged in as: " + user.getUsername()), BorderLayout.WEST);

        JButton createBtn = new JButton("Create new map");
        top.add(createBtn, BorderLayout.EAST);

        listModel = new DefaultListModel<>();
        mapsList = new JList<>(listModel);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(mapsList), BorderLayout.CENTER);

        createBtn.addActionListener(e -> onCreateMap());
    }

    private void loadMaps() {
        listModel.clear();
        List<MindMap> maps = mindMapService.getMapsByUser(user);
        for (MindMap m : maps) {
            listModel.addElement(m);
        }
    }

    private void onCreateMap() {
        String title = JOptionPane.showInputDialog(this, "Enter map title:");
        if (title == null) {
            return; // користувач натиснув Cancel
        }
        if (title.isBlank()) {
            JOptionPane.showMessageDialog(this, "Назва мапи обов'язкова");
            return;
        }

        mindMapService.createMap(title, user);
        loadMaps();
    }
}
