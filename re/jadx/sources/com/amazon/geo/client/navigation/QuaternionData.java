package com.amazon.geo.client.navigation;

import a.D$$ExternalSyntheticOutline1;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class QuaternionData {
    final long mTimestamp;
    final SensorDataType mType;
    final float mW;
    final float mX;
    final float mY;
    final float mZ;

    public QuaternionData(SensorDataType sensorDataType, long j2, float f2, float f3, float f4, float f5) {
        this.mType = sensorDataType;
        this.mTimestamp = j2;
        this.mX = f2;
        this.mY = f3;
        this.mZ = f4;
        this.mW = f5;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public SensorDataType getType() {
        return this.mType;
    }

    public float getW() {
        return this.mW;
    }

    public float getX() {
        return this.mX;
    }

    public float getY() {
        return this.mY;
    }

    public float getZ() {
        return this.mZ;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("QuaternionData{mType=");
        sb.append(this.mType);
        sb.append(",mTimestamp=");
        sb.append(this.mTimestamp);
        sb.append(",mX=");
        sb.append(this.mX);
        sb.append(",mY=");
        sb.append(this.mY);
        sb.append(",mZ=");
        sb.append(this.mZ);
        sb.append(",mW=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.mW);
    }
}
