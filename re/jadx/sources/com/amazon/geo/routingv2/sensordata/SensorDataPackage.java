package com.amazon.geo.routingv2.sensordata;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorDataInterfaces.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J0\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/sensordata/SensorDataPackage;", "", "setAcceleration", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "x", "", "y", "z", "setGravity", "setPosition", "setGyro", "setAttitude", "w", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SensorDataPackage {
    void setAcceleration(long timestamp, float x2, float y2, float z2);

    void setAttitude(long timestamp, float x2, float y2, float z2, float w2);

    void setGravity(long timestamp, float x2, float y2, float z2);

    void setGyro(long timestamp, float x2, float y2, float z2);

    void setPosition(long timestamp, float x2, float y2, float z2);
}
