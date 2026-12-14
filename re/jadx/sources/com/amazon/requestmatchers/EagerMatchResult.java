package com.amazon.requestmatchers;

/* JADX INFO: loaded from: classes18.dex */
public class EagerMatchResult extends MatchResult {
    private final double distance;

    public EagerMatchResult(double d2) {
        this.distance = d2;
    }

    @Override // com.amazon.requestmatchers.MatchResult
    public double getDistance() {
        return this.distance;
    }

    @Override // com.amazon.requestmatchers.MatchResult
    public boolean isExactMatch() {
        return this.distance == 0.0d;
    }
}
