package com.amazon.rabbit.android.data.feedback.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessCodeAltitude.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/AccessCodeAltitude;", "", "value", "", "unit", "", "<init>", "(DLjava/lang/String;)V", "getValue", "()D", "getUnit", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessCodeAltitude {
    public static final int $stable = 0;

    @SerializedName("unit")
    private final String unit;

    @SerializedName("value")
    private final double value;

    public AccessCodeAltitude(double d2, String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.value = d2;
        this.unit = unit;
    }

    public static /* synthetic */ AccessCodeAltitude copy$default(AccessCodeAltitude accessCodeAltitude, double d2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = accessCodeAltitude.value;
        }
        if ((i2 & 2) != 0) {
            str = accessCodeAltitude.unit;
        }
        return accessCodeAltitude.copy(d2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    public final AccessCodeAltitude copy(double value, String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new AccessCodeAltitude(value, unit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessCodeAltitude)) {
            return false;
        }
        AccessCodeAltitude accessCodeAltitude = (AccessCodeAltitude) other;
        return Double.compare(this.value, accessCodeAltitude.value) == 0 && Intrinsics.areEqual(this.unit, accessCodeAltitude.unit);
    }

    public final String getUnit() {
        return this.unit;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.unit.hashCode() + (Double.hashCode(this.value) * 31);
    }

    public String toString() {
        return "AccessCodeAltitude(value=" + this.value + ", unit=" + this.unit + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
