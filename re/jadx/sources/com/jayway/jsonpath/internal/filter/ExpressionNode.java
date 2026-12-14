package com.jayway.jsonpath.internal.filter;

import com.jayway.jsonpath.Predicate;

/* JADX INFO: loaded from: classes16.dex */
public abstract class ExpressionNode implements Predicate {
    public static ExpressionNode createExpressionNode(ExpressionNode expressionNode, LogicalOperator logicalOperator, ExpressionNode expressionNode2) {
        LogicalOperator logicalOperator2 = LogicalOperator.AND;
        if (logicalOperator == logicalOperator2) {
            if (expressionNode instanceof LogicalExpressionNode) {
                LogicalExpressionNode logicalExpressionNode = (LogicalExpressionNode) expressionNode;
                if (logicalExpressionNode.operator == logicalOperator2) {
                    logicalExpressionNode.chain.add(0, expressionNode2);
                    return logicalExpressionNode;
                }
            }
            return LogicalExpressionNode.createLogicalAnd(expressionNode2, expressionNode);
        }
        if (expressionNode instanceof LogicalExpressionNode) {
            LogicalExpressionNode logicalExpressionNode2 = (LogicalExpressionNode) expressionNode;
            if (logicalExpressionNode2.operator == LogicalOperator.OR) {
                logicalExpressionNode2.chain.add(0, expressionNode2);
                return logicalExpressionNode2;
            }
        }
        return LogicalExpressionNode.createLogicalOr(expressionNode2, expressionNode);
    }
}
