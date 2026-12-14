package com.amazon.driversafety.telematics.math;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\fJ\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\u0003J*\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0002J\u0011\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0003H\u0086\u0002J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010(\u001a\u00020)H\u0096\u0080\u0004J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J1\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\n\u0010/\u001a\u000200HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00062"}, d2 = {"Lcom/amazon/driversafety/telematics/math/Quaternion;", "", "x", "", "y", "z", "w", "<init>", "(DDDD)V", "pitch", "yaw", "roll", "(DDD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "getZ", "setZ", "getW", "setW", "v", "Lcom/amazon/driversafety/telematics/math/Double3;", "xyz", "getXyz", "()Lcom/amazon/driversafety/telematics/math/Double3;", "setXyz", "(Lcom/amazon/driversafety/telematics/math/Double3;)V", "put", "", "plus", "q", "minus", "times", "double", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "Companion", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Quaternion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Quaternion identity = new Quaternion(0.0d, 0.0d, 0.0d, 1.0d);
    private double w;
    private double x;
    private double y;
    private double z;

    /* JADX INFO: compiled from: VectorModels.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/telematics/math/Quaternion$Companion;", "", "<init>", "()V", "identity", "Lcom/amazon/driversafety/telematics/math/Quaternion;", "getIdentity", "()Lcom/amazon/driversafety/telematics/math/Quaternion;", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Quaternion getIdentity() {
            return Quaternion.identity;
        }
    }

    public Quaternion() {
        this(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
    }

    public Quaternion(double d2, double d3, double d4) {
        this(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
        double d5 = d3 * 0.5d;
        double dCos = Math.cos(d5);
        double dSin = Math.sin(d5);
        double d6 = d4 * 0.5d;
        double dCos2 = Math.cos(d6);
        double dSin2 = Math.sin(d6);
        double d7 = 0.5d * d2;
        double dCos3 = Math.cos(d7);
        double dSin3 = Math.sin(d7);
        double d8 = dCos * dSin2;
        double d9 = dSin * dCos2;
        double d10 = dCos * dCos2;
        double d11 = dSin * dSin2;
        put((d8 * dCos3) - (d9 * dSin3), (d11 * dCos3) + (d10 * dSin3), (d9 * dCos3) - (d8 * dSin3), (d11 * dSin3) + (d10 * dCos3));
    }

    public Quaternion(double d2, double d3, double d4, double d5) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.w = d5;
    }

    public /* synthetic */ Quaternion(double d2, double d3, double d4, double d5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? 0.0d : d3, (i2 & 4) != 0 ? 0.0d : d4, (i2 & 8) != 0 ? 0.0d : d5);
    }

    public static /* synthetic */ Quaternion copy$default(Quaternion quaternion, double d2, double d3, double d4, double d5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = quaternion.x;
        }
        double d6 = d2;
        if ((i2 & 2) != 0) {
            d3 = quaternion.y;
        }
        double d7 = d3;
        if ((i2 & 4) != 0) {
            d4 = quaternion.z;
        }
        return quaternion.copy(d6, d7, d4, (i2 & 8) != 0 ? quaternion.w : d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void put(double x2, double y2, double z2, double w2) {
        this.x = x2;
        this.y = y2;
        this.z = z2;
        this.w = w2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getW() {
        return this.w;
    }

    public final Quaternion copy(double x2, double y2, double z2, double w2) {
        return new Quaternion(x2, y2, z2, w2);
    }

    public boolean equals(Object other) {
        if (!(other instanceof Quaternion)) {
            return false;
        }
        Quaternion quaternion = (Quaternion) other;
        return this.x == quaternion.x && this.y == quaternion.y && this.z == quaternion.z && this.w == quaternion.w;
    }

    public final double getW() {
        return this.w;
    }

    public final double getX() {
        return this.x;
    }

    public final Double3 getXyz() {
        return new Double3(this.x, this.y, this.z);
    }

    public final double getY() {
        return this.y;
    }

    public final double getZ() {
        return this.z;
    }

    public int hashCode() {
        return Double.hashCode(this.w) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.z, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.y, Double.hashCode(this.x) * 31, 31), 31);
    }

    public final Quaternion minus(Quaternion q2) {
        Intrinsics.checkNotNullParameter(q2, "q");
        return new Quaternion(this.x - q2.x, this.y - q2.y, this.z - q2.z, this.w - q2.w);
    }

    public final double pitch() {
        return Math.asin(Math.min(1.0d, Math.max(-1.0d, ((this.w * this.y) - (this.z * this.x)) * 2.0d)));
    }

    public final Quaternion plus(Quaternion q2) {
        Intrinsics.checkNotNullParameter(q2, "q");
        return new Quaternion(this.x + q2.x, this.y + q2.y, this.z + q2.z, this.w + q2.w);
    }

    public final double roll() {
        double d2 = this.w;
        double d3 = this.x;
        double d4 = this.y;
        return Math.atan2(((this.z * d4) + (d2 * d3)) * 2.0d, 1.0d - (((d4 * d4) + (d3 * d3)) * 2.0d));
    }

    public final void setW(double d2) {
        this.w = d2;
    }

    public final void setX(double d2) {
        this.x = d2;
    }

    public final void setXyz(Double3 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        this.x = v2.getX();
        this.y = v2.getY();
        this.z = v2.getZ();
    }

    public final void setY(double d2) {
        this.y = d2;
    }

    public final void setZ(double d2) {
        this.z = d2;
    }

    public final Quaternion times(double d2) {
        return new Quaternion(this.x * d2, this.y * d2, this.z * d2, this.w * d2);
    }

    public String toString() {
        double d2 = this.x;
        double d3 = this.y;
        double d4 = this.z;
        double d5 = this.w;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Quaternion(x=", ", y=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", z=", ", w=", sbM);
        return zzbe$$ExternalSyntheticOutline0.m(sbM, d5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final double yaw() {
        double d2 = this.w;
        double d3 = this.z;
        double d4 = this.x;
        double d5 = this.y;
        return Math.atan2(((d4 * d5) + (d2 * d3)) * 2.0d, 1.0d - (((d3 * d3) + (d5 * d5)) * 2.0d));
    }
}
