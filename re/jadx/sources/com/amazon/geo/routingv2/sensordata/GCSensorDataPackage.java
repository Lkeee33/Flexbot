package com.amazon.geo.routingv2.sensordata;

import com.amazon.geo.client.navigation.CartesianVector3;
import com.amazon.geo.client.navigation.QuaternionData;
import com.amazon.geo.client.navigation.SensorDataType;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: GCSensorDataImplementations.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J(\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J(\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J0\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/geo/routingv2/sensordata/GCSensorDataPackage;", "Lcom/amazon/geo/routingv2/sensordata/SensorDataPackage;", "Lcom/amazon/geo/client/navigation/SensorDataPackage;", "<init>", "()V", "acceleration", "Lcom/amazon/geo/client/navigation/CartesianVector3;", "gravity", ViewProps.POSITION, "gyro", "attitude", "Lcom/amazon/geo/client/navigation/QuaternionData;", "setAcceleration", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "x", "", "y", "z", "setGravity", "setPosition", "setGyro", "setAttitude", "w", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class GCSensorDataPackage extends com.amazon.geo.client.navigation.SensorDataPackage implements SensorDataPackage {
    private CartesianVector3 acceleration;
    private QuaternionData attitude;
    private CartesianVector3 gravity;
    private CartesianVector3 gyro;
    private CartesianVector3 position;

    @Override // com.amazon.geo.client.navigation.SensorDataPackage
    /* JADX INFO: renamed from: acceleration, reason: from getter */
    public CartesianVector3 getAcceleration() {
        return this.acceleration;
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage
    /* JADX INFO: renamed from: attitude, reason: from getter */
    public QuaternionData getAttitude() {
        return this.attitude;
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage
    /* JADX INFO: renamed from: gravity, reason: from getter */
    public CartesianVector3 getGravity() {
        return this.gravity;
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage
    /* JADX INFO: renamed from: gyro, reason: from getter */
    public CartesianVector3 getGyro() {
        return this.gyro;
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage
    /* JADX INFO: renamed from: position, reason: from getter */
    public CartesianVector3 getPosition() {
        return this.position;
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage, com.amazon.geo.routingv2.sensordata.SensorDataPackage
    public void setAcceleration(long timestamp, float x2, float y2, float z2) {
        this.acceleration = new CartesianVector3(SensorDataType.ACCELERATION, timestamp, x2, y2, z2);
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage, com.amazon.geo.routingv2.sensordata.SensorDataPackage
    public void setAttitude(long timestamp, float x2, float y2, float z2, float w2) {
        this.attitude = new QuaternionData(SensorDataType.ATTITUDE, timestamp, x2, y2, z2, w2);
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage, com.amazon.geo.routingv2.sensordata.SensorDataPackage
    public void setGravity(long timestamp, float x2, float y2, float z2) {
        this.gravity = new CartesianVector3(SensorDataType.GRAVITY, timestamp, x2, y2, z2);
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage, com.amazon.geo.routingv2.sensordata.SensorDataPackage
    public void setGyro(long timestamp, float x2, float y2, float z2) {
        this.gyro = new CartesianVector3(SensorDataType.GYRO, timestamp, x2, y2, z2);
    }

    @Override // com.amazon.geo.client.navigation.SensorDataPackage, com.amazon.geo.routingv2.sensordata.SensorDataPackage
    public void setPosition(long timestamp, float x2, float y2, float z2) {
        this.position = new CartesianVector3(SensorDataType.POSITION, timestamp, x2, y2, z2);
    }
}
