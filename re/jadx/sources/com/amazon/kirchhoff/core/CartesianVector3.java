package com.amazon.kirchhoff.core;

import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline1;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006%"}, d2 = {"Lcom/amazon/kirchhoff/core/CartesianVector3;", "", "type", "Lcom/amazon/kirchhoff/core/SensorDataType;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "rawTimestamp", "x", "", "y", "z", "<init>", "(Lcom/amazon/kirchhoff/core/SensorDataType;JJFFF)V", "getType", "()Lcom/amazon/kirchhoff/core/SensorDataType;", "getTimestamp", "()J", "getRawTimestamp", "getX", "()F", "getY", "getZ", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CartesianVector3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long rawTimestamp;
    private final long timestamp;
    private final SensorDataType type;
    private final float x;
    private final float y;
    private final float z;

    /* JADX INFO: compiled from: SensorDataTypes.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/kirchhoff/core/CartesianVector3$Companion;", "", "<init>", "()V", "withType", "Lcom/amazon/kirchhoff/core/CartesianVector3;", "type", "Lcom/amazon/kirchhoff/core/SensorDataType;", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CartesianVector3 withType(SensorDataType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new CartesianVector3(type, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m() * ((long) 1000), 0L, 0.0f, 0.0f, 0.0f);
        }
    }

    public CartesianVector3(SensorDataType type, long j2, long j3, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.timestamp = j2;
        this.rawTimestamp = j3;
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public static /* synthetic */ CartesianVector3 copy$default(CartesianVector3 cartesianVector3, SensorDataType sensorDataType, long j2, long j3, float f2, float f3, float f4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sensorDataType = cartesianVector3.type;
        }
        if ((i2 & 2) != 0) {
            j2 = cartesianVector3.timestamp;
        }
        if ((i2 & 4) != 0) {
            j3 = cartesianVector3.rawTimestamp;
        }
        if ((i2 & 8) != 0) {
            f2 = cartesianVector3.x;
        }
        if ((i2 & 16) != 0) {
            f3 = cartesianVector3.y;
        }
        if ((i2 & 32) != 0) {
            f4 = cartesianVector3.z;
        }
        float f5 = f4;
        float f6 = f2;
        long j4 = j3;
        return cartesianVector3.copy(sensorDataType, j2, j4, f6, f3, f5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SensorDataType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRawTimestamp() {
        return this.rawTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getZ() {
        return this.z;
    }

    public final CartesianVector3 copy(SensorDataType type, long timestamp, long rawTimestamp, float x2, float y2, float z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new CartesianVector3(type, timestamp, rawTimestamp, x2, y2, z2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartesianVector3)) {
            return false;
        }
        CartesianVector3 cartesianVector3 = (CartesianVector3) other;
        return this.type == cartesianVector3.type && this.timestamp == cartesianVector3.timestamp && this.rawTimestamp == cartesianVector3.rawTimestamp && Float.compare(this.x, cartesianVector3.x) == 0 && Float.compare(this.y, cartesianVector3.y) == 0 && Float.compare(this.z, cartesianVector3.z) == 0;
    }

    public final long getRawTimestamp() {
        return this.rawTimestamp;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final SensorDataType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }

    public int hashCode() {
        return Float.hashCode(this.z) + MetricSchema$$ExternalSyntheticOutline1.m(this.y, MetricSchema$$ExternalSyntheticOutline1.m(this.x, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(this.type.hashCode() * 31, 31, this.timestamp), 31, this.rawTimestamp), 31), 31);
    }

    public String toString() {
        SensorDataType sensorDataType = this.type;
        long j2 = this.timestamp;
        long j3 = this.rawTimestamp;
        float f2 = this.x;
        float f3 = this.y;
        float f4 = this.z;
        StringBuilder sb = new StringBuilder("CartesianVector3(type=");
        sb.append(sensorDataType);
        sb.append(", timestamp=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", rawTimestamp=", ", x=", sb);
        GraphLocation$$ExternalSyntheticOutline0.m(sb, f2, ", y=", f3, ", z=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, f4);
    }
}
