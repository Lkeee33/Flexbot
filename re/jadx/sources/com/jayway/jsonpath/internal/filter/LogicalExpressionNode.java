package com.jayway.jsonpath.internal.filter;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.jayway.jsonpath.internal.Utils;
import com.jayway.jsonpath.internal.path.PredicateContextImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes16.dex */
public final class LogicalExpressionNode extends ExpressionNode {
    public final ArrayList chain;
    public final LogicalOperator operator;

    public LogicalExpressionNode(ExpressionNode expressionNode, LogicalOperator logicalOperator, ExpressionNode expressionNode2) {
        ArrayList arrayList = new ArrayList();
        this.chain = arrayList;
        arrayList.add(expressionNode);
        arrayList.add(expressionNode2);
        this.operator = logicalOperator;
    }

    public LogicalExpressionNode(LogicalOperator logicalOperator, Collection<ExpressionNode> collection) {
        ArrayList arrayList = new ArrayList();
        this.chain = arrayList;
        arrayList.addAll(collection);
        this.operator = logicalOperator;
    }

    public static LogicalExpressionNode createLogicalAnd(ExpressionNode expressionNode, ExpressionNode expressionNode2) {
        return new LogicalExpressionNode(expressionNode, LogicalOperator.AND, expressionNode2);
    }

    public static LogicalExpressionNode createLogicalAnd(Collection<ExpressionNode> collection) {
        return new LogicalExpressionNode(LogicalOperator.AND, collection);
    }

    public static ExpressionNode createLogicalNot(ExpressionNode expressionNode) {
        return new LogicalExpressionNode(expressionNode, LogicalOperator.NOT, null);
    }

    public static LogicalExpressionNode createLogicalOr(ExpressionNode expressionNode, ExpressionNode expressionNode2) {
        return new LogicalExpressionNode(expressionNode, LogicalOperator.OR, expressionNode2);
    }

    public static LogicalExpressionNode createLogicalOr(Collection<ExpressionNode> collection) {
        return new LogicalExpressionNode(LogicalOperator.OR, collection);
    }

    @Override // com.jayway.jsonpath.Predicate
    public final boolean apply(PredicateContextImpl predicateContextImpl) {
        LogicalOperator logicalOperator = LogicalOperator.OR;
        ArrayList arrayList = this.chain;
        LogicalOperator logicalOperator2 = this.operator;
        if (logicalOperator2 == logicalOperator) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((ExpressionNode) it.next()).apply(predicateContextImpl)) {
                    return true;
                }
            }
            return false;
        }
        if (logicalOperator2 != LogicalOperator.AND) {
            return !((ExpressionNode) arrayList.get(0)).apply(predicateContextImpl);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((ExpressionNode) it2.next()).apply(predicateContextImpl)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return "(" + Utils.join(" " + this.operator.getOperatorString() + " ", this.chain) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
