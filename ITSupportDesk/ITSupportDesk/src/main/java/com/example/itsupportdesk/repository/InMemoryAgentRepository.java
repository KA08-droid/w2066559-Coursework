package com.example.ITSupportDesk.repository;

import com.example.ITSupportDesk.model.Agent;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryAgentRepository
        implements AgentRepository {

    private final Map<Long, Agent> agents =
            new LinkedHashMap<>();

    private long nextId = 1L;

    public InMemoryAgentRepository() {

        save(new Agent(null, "James",
                "james@example.com", true));

        save(new Agent(null, "Olivia",
                "olivia@example.com", true));

        save(new Agent(null, "Daniel",
                "daniel@example.com", false));

        save(new Agent(null, "Sophia",
                "sophia@example.com", true));

        save(new Agent(null, "Thomas",
                "thomas@example.com", true));
    }

    @Override
    public List<Agent> findAll() {
        return List.of();
    }

    @Override
    public Optional<Agent> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public Agent save(Agent entity) {
        return null;
    }

    @Override
    public void deleteById(Long aLong) {

    }
}