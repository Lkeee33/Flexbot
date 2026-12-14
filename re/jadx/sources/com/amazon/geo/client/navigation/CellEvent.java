package com.amazon.geo.client.navigation;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class CellEvent {
    final CellEventType mEventType;
    final long mX;
    final long mY;
    final long mZ;

    public CellEvent(CellEventType cellEventType, long j2, long j3, long j4) {
        this.mEventType = cellEventType;
        this.mX = j2;
        this.mY = j3;
        this.mZ = j4;
    }

    public CellEventType getEventType() {
        return this.mEventType;
    }

    public long getX() {
        return this.mX;
    }

    public long getY() {
        return this.mY;
    }

    public long getZ() {
        return this.mZ;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CellEvent{mEventType=");
        sb.append(this.mEventType);
        sb.append(",mX=");
        sb.append(this.mX);
        sb.append(",mY=");
        sb.append(this.mY);
        sb.append(",mZ=");
        return PendingValue$$ExternalSyntheticOutline0.m(this.mZ, VectorFormat.DEFAULT_SUFFIX, sb);
    }
}
