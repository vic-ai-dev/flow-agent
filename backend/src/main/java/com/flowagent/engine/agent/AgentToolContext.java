package com.flowagent.engine.agent;

import com.flowagent.engine.model.WorkflowNode;

import java.util.Map;

/**
 * Execution context exposed to ReAct runtime tools.
 */
public record AgentToolContext(
        WorkflowNode node,
        Map<String, Object> currentInput
) {
}
