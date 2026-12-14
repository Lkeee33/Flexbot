package com.amazon.transportstops.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes18.dex */
public class SequenceTravelOperation extends SequenceOperation {
    public SequenceTravelOperation(String str) {
        super(str);
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public boolean canEqual(Object obj) {
        return obj instanceof SequenceTravelOperation;
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof SequenceTravelOperation) && ((SequenceTravelOperation) obj).canEqual(this) && super.equals(obj);
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public int hashCode() {
        return 59 + super.hashCode();
    }

    @Override // com.amazon.transportstops.model.SequenceOperation
    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("SequenceTravelOperation(super="), super.toString(), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
