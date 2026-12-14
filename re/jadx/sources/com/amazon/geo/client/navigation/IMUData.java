package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class IMUData {
    final CartesianVector3 mAccWorldPlane;
    final CartesianVector3 mAcceleration;
    final QuaternionData mAttitude;
    final CartesianVector3 mGravity;

    public IMUData(CartesianVector3 cartesianVector3, CartesianVector3 cartesianVector4, CartesianVector3 cartesianVector5, QuaternionData quaternionData) {
        this.mAcceleration = cartesianVector3;
        this.mAccWorldPlane = cartesianVector4;
        this.mGravity = cartesianVector5;
        this.mAttitude = quaternionData;
    }

    public CartesianVector3 getAccWorldPlane() {
        return this.mAccWorldPlane;
    }

    public CartesianVector3 getAcceleration() {
        return this.mAcceleration;
    }

    public QuaternionData getAttitude() {
        return this.mAttitude;
    }

    public CartesianVector3 getGravity() {
        return this.mGravity;
    }

    public String toString() {
        return "IMUData{mAcceleration=" + this.mAcceleration + ",mAccWorldPlane=" + this.mAccWorldPlane + ",mGravity=" + this.mGravity + ",mAttitude=" + this.mAttitude + VectorFormat.DEFAULT_SUFFIX;
    }
}
