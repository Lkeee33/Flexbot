package com.amazon.rabbit.android.presentation.presentgenericcontent;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentGenericContentContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentgenericcontent/PresentGenericContentAlert;", "", "type", "Lcom/amazon/meridian/alert/MeridianAlert$Type;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/meridian/alert/MeridianAlert$Size;", "message", "", "<init>", "(Lcom/amazon/meridian/alert/MeridianAlert$Type;Lcom/amazon/meridian/alert/MeridianAlert$Size;Ljava/lang/String;)V", "getType", "()Lcom/amazon/meridian/alert/MeridianAlert$Type;", "getSize", "()Lcom/amazon/meridian/alert/MeridianAlert$Size;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentGenericContentAlert {
    public static final int $stable = 0;
    private final String message;
    private final MeridianAlert.Size size;
    private final MeridianAlert.Type type;

    public PresentGenericContentAlert(MeridianAlert.Type type, MeridianAlert.Size size, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(message, "message");
        this.type = type;
        this.size = size;
        this.message = message;
    }

    public static /* synthetic */ PresentGenericContentAlert copy$default(PresentGenericContentAlert presentGenericContentAlert, MeridianAlert.Type type, MeridianAlert.Size size, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = presentGenericContentAlert.type;
        }
        if ((i2 & 2) != 0) {
            size = presentGenericContentAlert.size;
        }
        if ((i2 & 4) != 0) {
            str = presentGenericContentAlert.message;
        }
        return presentGenericContentAlert.copy(type, size, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MeridianAlert.Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianAlert.Size getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final PresentGenericContentAlert copy(MeridianAlert.Type type, MeridianAlert.Size size, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(message, "message");
        return new PresentGenericContentAlert(type, size, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentGenericContentAlert)) {
            return false;
        }
        PresentGenericContentAlert presentGenericContentAlert = (PresentGenericContentAlert) other;
        return this.type == presentGenericContentAlert.type && this.size == presentGenericContentAlert.size && Intrinsics.areEqual(this.message, presentGenericContentAlert.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final MeridianAlert.Size getSize() {
        return this.size;
    }

    public final MeridianAlert.Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.message.hashCode() + ((this.size.hashCode() + (this.type.hashCode() * 31)) * 31);
    }

    public String toString() {
        MeridianAlert.Type type = this.type;
        MeridianAlert.Size size = this.size;
        String str = this.message;
        StringBuilder sb = new StringBuilder("PresentGenericContentAlert(type=");
        sb.append(type);
        sb.append(", size=");
        sb.append(size);
        sb.append(", message=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
