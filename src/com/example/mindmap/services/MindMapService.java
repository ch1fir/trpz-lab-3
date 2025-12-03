package com.example.mindmap.services;

import com.example.mindmap.entities.MindMap;
import com.example.mindmap.entities.User;
import com.example.mindmap.repositories.JdbcMindMapRepository;

import java.util.List;

public class MindMapService {

    private final JdbcMindMapRepository mapRepository;

    public MindMapService(JdbcMindMapRepository mapRepository) {
        this.mapRepository = mapRepository;
    }

    public MindMap createMap(String title, User owner) {
        MindMap map = new MindMap(0, title, owner);
        return mapRepository.save(map);
    }

    public List<MindMap> getMapsByUser(User owner) {
        return mapRepository.getAllByUser(owner);
    }
}

