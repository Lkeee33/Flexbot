package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Aspects.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/MinimumVersion;", "Lcom/amazon/rabbit/platform/aspects/Version;", "minimum", "", "<init>", "(D)V", "getMinimum", "()D", "evaluate", "", "inputVersion", "Lcom/google/gson/JsonElement;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MinimumVersion extends Version {
    public static final int $stable = 0;

    @SerializedName("Minimum")
    private final double minimum;

    public MinimumVersion(double d2) {
        super(null);
        this.minimum = d2;
    }

    public static /* synthetic */ MinimumVersion copy$default(MinimumVersion minimumVersion, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = minimumVersion.minimum;
        }
        return minimumVersion.copy(d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getMinimum() {
        return this.minimum;
    }

    public final MinimumVersion copy(double minimum) {
        return new MinimumVersion(minimum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MinimumVersion) && Double.compare(this.minimum, ((MinimumVersion) other).minimum) == 0;
    }

    @Override // com.amazon.rabbit.platform.aspects.Version
    public boolean evaluate(JsonElement inputVersion) {
        Intrinsics.checkNotNullParameter(inputVersion, "inputVersion");
        return this.minimum < inputVersion.getAsDouble();
    }

    public final double getMinimum() {
        return this.minimum;
    }

    public int hashCode() {
        return Double.hashCode(this.minimum);
    }

    public String toString() {
        return "MinimumVersion(minimum=" + this.minimum + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
