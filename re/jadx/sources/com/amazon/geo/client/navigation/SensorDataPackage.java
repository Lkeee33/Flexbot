package com.amazon.geo.client.navigation;

/* JADX INFO: loaded from: classes24.dex */
public abstract class SensorDataPackage {
    public abstract CartesianVector3 acceleration();

    public abstract QuaternionData attitude();

    public abstract CartesianVector3 gravity();

    public abstract CartesianVector3 gyro();

    public abstract CartesianVector3 position();

    public abstract void setAcceleration(long j2, float f2, float f3, float f4);

    public abstract void setAttitude(long j2, float f2, float f3, float f4, float f5);

    public abstract void setGravity(long j2, float f2, float f3, float f4);

    public abstract void setGyro(long j2, float f2, float f3, float f4);

    public abstract void setPosition(long j2, float f2, float f3, float f4);
}
