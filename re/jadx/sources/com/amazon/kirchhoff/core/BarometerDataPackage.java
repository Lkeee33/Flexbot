package com.amazon.kirchhoff.core;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/kirchhoff/core/BarometerDataPackage;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "rawTimestamp", KirchhoffDaoConstants.BAROMETER_COL_PRESSURE, "", "<init>", "(JJF)V", "getTimestamp", "()J", "getRawTimestamp", "getPressure", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BarometerDataPackage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BarometerDataPackage SAMPLE_VALUE = new BarometerDataPackage(0, 0, 0.0f);
    private final float pressure;
    private final long rawTimestamp;
    private final long timestamp;

    /* JADX INFO: compiled from: SensorDataTypes.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/kirchhoff/core/BarometerDataPackage$Companion;", "", "<init>", "()V", "SAMPLE_VALUE", "Lcom/amazon/kirchhoff/core/BarometerDataPackage;", "getSAMPLE_VALUE", "()Lcom/amazon/kirchhoff/core/BarometerDataPackage;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BarometerDataPackage getSAMPLE_VALUE() {
            return BarometerDataPackage.SAMPLE_VALUE;
        }
    }

    public BarometerDataPackage(long j2, long j3, float f2) {
        this.timestamp = j2;
        this.rawTimestamp = j3;
        this.pressure = f2;
    }

    public static /* synthetic */ BarometerDataPackage copy$default(BarometerDataPackage barometerDataPackage, long j2, long j3, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = barometerDataPackage.timestamp;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            j3 = barometerDataPackage.rawTimestamp;
        }
        long j5 = j3;
        if ((i2 & 4) != 0) {
            f2 = barometerDataPackage.pressure;
        }
        return barometerDataPackage.copy(j4, j5, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRawTimestamp() {
        return this.rawTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPressure() {
        return this.pressure;
    }

    public final BarometerDataPackage copy(long timestamp, long rawTimestamp, float pressure) {
        return new BarometerDataPackage(timestamp, rawTimestamp, pressure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BarometerDataPackage)) {
            return false;
        }
        BarometerDataPackage barometerDataPackage = (BarometerDataPackage) other;
        return this.timestamp == barometerDataPackage.timestamp && this.rawTimestamp == barometerDataPackage.rawTimestamp && Float.compare(this.pressure, barometerDataPackage.pressure) == 0;
    }

    public final float getPressure() {
        return this.pressure;
    }

    public final long getRawTimestamp() {
        return this.rawTimestamp;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Float.hashCode(this.pressure) + F$$ExternalSyntheticOutline1.m(Long.hashCode(this.timestamp) * 31, 31, this.rawTimestamp);
    }

    public String toString() {
        long j2 = this.timestamp;
        long j3 = this.rawTimestamp;
        float f2 = this.pressure;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "BarometerDataPackage(timestamp=", ", rawTimestamp=");
        sbM.append(j3);
        sbM.append(", pressure=");
        sbM.append(f2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
