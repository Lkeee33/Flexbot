package com.amazon.transportstops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public class GetStopsWithSequenceInput {
    private final String mergePolicy;
    private final Sequence sequence;
    private final List<TransportVector> vectors;

    public GetStopsWithSequenceInput(List<TransportVector> list, Sequence sequence, String str) {
        this.vectors = list;
        this.sequence = sequence;
        this.mergePolicy = str;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof GetStopsWithSequenceInput;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetStopsWithSequenceInput)) {
            return false;
        }
        GetStopsWithSequenceInput getStopsWithSequenceInput = (GetStopsWithSequenceInput) obj;
        if (!getStopsWithSequenceInput.canEqual(this)) {
            return false;
        }
        List<TransportVector> vectors = getVectors();
        List<TransportVector> vectors2 = getStopsWithSequenceInput.getVectors();
        if (vectors != null ? !vectors.equals(vectors2) : vectors2 != null) {
            return false;
        }
        Sequence sequence = getSequence();
        Sequence sequence2 = getStopsWithSequenceInput.getSequence();
        if (sequence != null ? !sequence.equals(sequence2) : sequence2 != null) {
            return false;
        }
        String mergePolicy = getMergePolicy();
        String mergePolicy2 = getStopsWithSequenceInput.getMergePolicy();
        return mergePolicy != null ? mergePolicy.equals(mergePolicy2) : mergePolicy2 == null;
    }

    public String getMergePolicy() {
        return this.mergePolicy;
    }

    public Sequence getSequence() {
        return this.sequence;
    }

    public List<TransportVector> getVectors() {
        return this.vectors;
    }

    public int hashCode() {
        List<TransportVector> vectors = getVectors();
        int iHashCode = vectors == null ? 0 : vectors.hashCode();
        Sequence sequence = getSequence();
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = sequence == null ? 0 : sequence.hashCode();
        String mergePolicy = getMergePolicy();
        return ((i2 + iHashCode2) * 59) + (mergePolicy != null ? mergePolicy.hashCode() : 0);
    }

    public String toString() {
        return "GetStopsWithSequenceInput(vectors=" + getVectors() + ", sequence=" + getSequence() + ", mergePolicy=" + getMergePolicy() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
