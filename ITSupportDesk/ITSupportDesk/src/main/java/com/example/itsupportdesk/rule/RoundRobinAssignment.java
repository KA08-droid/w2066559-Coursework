package com.example.ITSupportDesk.rule;

import com.example.ITSupportDesk.model.Agent;
import com.example.ITSupportDesk.exception.ConflictException;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoundRobinAssignment implements AssignmentRule {

    private int nextIndex = 0;

    @Override
    public synchronized Agent assignAgent(List<Agent> agents) {

        if (agents == null || agents.isEmpty()) {
            throw new ConflictException("No agents found");
        }

        Agent agent = agents.get(nextIndex);
        nextIndex = (nextIndex + 1) % agents.size();
        return agent;
    }
}