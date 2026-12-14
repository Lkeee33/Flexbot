package com.amazon.driversafety.telematics.math;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VectorModels.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\u0011\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/driversafety/telematics/math/Double2;", "", "x", "", "y", "<init>", "(DD)V", "getX", "()D", "setX", "(D)V", "getY", "setY", "unaryMinus", "plus", "v", "minus", "times", "div", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Double2 {
    private double x;
    private double y;

    public Double2() {
        this(0.0d, 0.0d, 3, null);
    }

    public Double2(double d2, double d3) {
        this.x = d2;
        this.y = d3;
    }

    public /* synthetic */ Double2(double d2, double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? 0.0d : d3);
    }

    public static /* synthetic */ Double2 copy$default(Double2 double2, double d2, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = double2.x;
        }
        if ((i2 & 2) != 0) {
            d3 = double2.y;
        }
        return double2.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getY() {
        return this.y;
    }

    public final Double2 copy(double x2, double y2) {
        return new Double2(x2, y2);
    }

    public final Double2 div(double v2) {
        return new Double2(getX() / v2, getY() / v2);
    }

    public final Double2 div(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double2(getX() / v2.getX(), getY() / v2.getY());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Double2)) {
            return false;
        }
        Double2 double2 = (Double2) other;
        return Double.compare(this.x, double2.x) == 0 && Double.compare(this.y, double2.y) == 0;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public int hashCode() {
        return Double.hashCode(this.y) + (Double.hashCode(this.x) * 31);
    }

    public final Double2 minus(double v2) {
        return new Double2(getX() - v2, getY() - v2);
    }

    public final Double2 minus(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double2(getX() - v2.getX(), getY() - v2.getY());
    }

    public final Double2 plus(double v2) {
        return new Double2(getX() + v2, getY() + v2);
    }

    public final Double2 plus(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double2(v2.getX() + getX(), v2.getY() + getY());
    }

    public final void setX(double d2) {
        this.x = d2;
    }

    public final void setY(double d2) {
        this.y = d2;
    }

    public final Double2 times(double v2) {
        return new Double2(getX() * v2, getY() * v2);
    }

    public final Double2 times(Double2 v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        return new Double2(v2.getX() * getX(), v2.getY() * getY());
    }

    public String toString() {
        double d2 = this.x;
        return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Double2(x=", ", y="), this.y, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    public final Double2 unaryMinus() {
        return new Double2(-this.x, -this.y);
    }
}
