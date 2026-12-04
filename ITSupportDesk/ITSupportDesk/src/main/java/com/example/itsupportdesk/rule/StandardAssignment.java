package com.example.ITSupportDesk.rule;

import com.example.ITSupportDesk.model.Agent;
import com.example.ITSupportDesk.exception.ConflictException;
import com.example.ITSupportDesk.rule.AssignmentRule;

import java.util.List;

public class StandardAssignment implements AssignmentRule {

    @Override
    public Agent assignAgent(List<Agent> agents) {

        for (Agent agent : agents) {
            if (agent.isAvailable()) {
                return agent;
            }
        }

        throw new ConflictException("No available agents");
    }
}