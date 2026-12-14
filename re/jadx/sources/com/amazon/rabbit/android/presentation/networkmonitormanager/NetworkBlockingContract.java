package com.amazon.rabbit.android.presentation.networkmonitormanager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkBlockingContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/networkmonitormanager/NetworkBlockingContract;", "", "isDismissible", "", "modalAppearanceDelaySeconds", "", "displayString", "", "<init>", "(ZDLjava/lang/String;)V", "()Z", "getModalAppearanceDelaySeconds", "()D", "getDisplayString", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NetworkBlockingContract {
    public static final int $stable = 0;
    public static final String DEFAULT_DISPLAY_STRING = "You must have a network connection to continue delivering";
    public static final boolean DEFAULT_IS_DISMISSIBLE = false;
    public static final double DEFAULT_MODAL_APPEARANCE_DELAY_SECONDS = 0.0d;
    private final String displayString;
    private final boolean isDismissible;
    private final double modalAppearanceDelaySeconds;

    public NetworkBlockingContract() {
        this(false, 0.0d, null, 7, null);
    }

    public NetworkBlockingContract(boolean z2) {
        this(z2, 0.0d, null, 6, null);
    }

    public NetworkBlockingContract(boolean z2, double d2) {
        this(z2, d2, null, 4, null);
    }

    public NetworkBlockingContract(boolean z2, double d2, String displayString) {
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        this.isDismissible = z2;
        this.modalAppearanceDelaySeconds = d2;
        this.displayString = displayString;
    }

    public /* synthetic */ NetworkBlockingContract(boolean z2, double d2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? 0.0d : d2, (i2 & 4) != 0 ? DEFAULT_DISPLAY_STRING : str);
    }

    public static /* synthetic */ NetworkBlockingContract copy$default(NetworkBlockingContract networkBlockingContract, boolean z2, double d2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = networkBlockingContract.isDismissible;
        }
        if ((i2 & 2) != 0) {
            d2 = networkBlockingContract.modalAppearanceDelaySeconds;
        }
        if ((i2 & 4) != 0) {
            str = networkBlockingContract.displayString;
        }
        return networkBlockingContract.copy(z2, d2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDismissible() {
        return this.isDismissible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getModalAppearanceDelaySeconds() {
        return this.modalAppearanceDelaySeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayString() {
        return this.displayString;
    }

    public final NetworkBlockingContract copy(boolean isDismissible, double modalAppearanceDelaySeconds, String displayString) {
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        return new NetworkBlockingContract(isDismissible, modalAppearanceDelaySeconds, displayString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkBlockingContract)) {
            return false;
        }
        NetworkBlockingContract networkBlockingContract = (NetworkBlockingContract) other;
        return this.isDismissible == networkBlockingContract.isDismissible && Double.compare(this.modalAppearanceDelaySeconds, networkBlockingContract.modalAppearanceDelaySeconds) == 0 && Intrinsics.areEqual(this.displayString, networkBlockingContract.displayString);
    }

    public final String getDisplayString() {
        return this.displayString;
    }

    public final double getModalAppearanceDelaySeconds() {
        return this.modalAppearanceDelaySeconds;
    }

    public int hashCode() {
        return this.displayString.hashCode() + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.modalAppearanceDelaySeconds, Boolean.hashCode(this.isDismissible) * 31, 31);
    }

    public final boolean isDismissible() {
        return this.isDismissible;
    }

    public String toString() {
        boolean z2 = this.isDismissible;
        double d2 = this.modalAppearanceDelaySeconds;
        String str = this.displayString;
        StringBuilder sb = new StringBuilder("NetworkBlockingContract(isDismissible=");
        sb.append(z2);
        sb.append(", modalAppearanceDelaySeconds=");
        sb.append(d2);
        return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", displayString=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
