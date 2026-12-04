package com.example.ITSupportDesk.rule;

import com.example.ITSupportDesk.model.Agent;
import java.util.List;

public interface AssignmentRule {

    Agent assignAgent(List<Agent> agents);
}
