package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class GetStopsInput {
    private final List<TransportVector> vectors;

    public GetStopsInput(List<TransportVector> list) {
        this.vectors = list;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof GetStopsInput;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetStopsInput)) {
            return false;
        }
        GetStopsInput getStopsInput = (GetStopsInput) obj;
        if (!getStopsInput.canEqual(this)) {
            return false;
        }
        List<TransportVector> vectors = getVectors();
        List<TransportVector> vectors2 = getStopsInput.getVectors();
        return vectors != null ? vectors.equals(vectors2) : vectors2 == null;
    }

    public List<TransportVector> getVectors() {
        return this.vectors;
    }

    public int hashCode() {
        List<TransportVector> vectors = getVectors();
        return 59 + (vectors == null ? 0 : vectors.hashCode());
    }

    public String toString() {
        return "GetStopsInput(vectors=" + getVectors() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
