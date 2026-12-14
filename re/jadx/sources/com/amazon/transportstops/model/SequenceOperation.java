package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes18.dex */
public class SequenceOperation {
    private final String operationId;

    public SequenceOperation(String str) {
        this.operationId = str;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SequenceOperation;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SequenceOperation)) {
            return false;
        }
        SequenceOperation sequenceOperation = (SequenceOperation) obj;
        if (!sequenceOperation.canEqual(this)) {
            return false;
        }
        String operationId = getOperationId();
        String operationId2 = sequenceOperation.getOperationId();
        return operationId != null ? operationId.equals(operationId2) : operationId2 == null;
    }

    public String getOperationId() {
        return this.operationId;
    }

    public int hashCode() {
        String operationId = getOperationId();
        return 59 + (operationId == null ? 0 : operationId.hashCode());
    }

    public String toString() {
        return "SequenceOperation(operationId=" + getOperationId() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
