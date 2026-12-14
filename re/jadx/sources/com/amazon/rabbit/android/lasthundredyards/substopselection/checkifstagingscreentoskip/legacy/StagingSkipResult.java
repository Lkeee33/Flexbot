package com.amazon.rabbit.android.lasthundredyards.substopselection.checkifstagingscreentoskip.legacy;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoadRunnerContracts.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/checkifstagingscreentoskip/legacy/StagingSkipResult;", "", "shouldSkip", "", DeliveryActivity.DELIVERY_OPTION_KEY, "", "<init>", "(ZLjava/lang/String;)V", "getShouldSkip", "()Z", "getDeliveryOption", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StagingSkipResult {
    private final String deliveryOption;
    private final boolean shouldSkip;

    public StagingSkipResult(boolean z2, String deliveryOption) {
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        this.shouldSkip = z2;
        this.deliveryOption = deliveryOption;
    }

    public static /* synthetic */ StagingSkipResult copy$default(StagingSkipResult stagingSkipResult, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = stagingSkipResult.shouldSkip;
        }
        if ((i2 & 2) != 0) {
            str = stagingSkipResult.deliveryOption;
        }
        return stagingSkipResult.copy(z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldSkip() {
        return this.shouldSkip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryOption() {
        return this.deliveryOption;
    }

    public final StagingSkipResult copy(boolean shouldSkip, String deliveryOption) {
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        return new StagingSkipResult(shouldSkip, deliveryOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StagingSkipResult)) {
            return false;
        }
        StagingSkipResult stagingSkipResult = (StagingSkipResult) other;
        return this.shouldSkip == stagingSkipResult.shouldSkip && Intrinsics.areEqual(this.deliveryOption, stagingSkipResult.deliveryOption);
    }

    public final String getDeliveryOption() {
        return this.deliveryOption;
    }

    public final boolean getShouldSkip() {
        return this.shouldSkip;
    }

    public int hashCode() {
        return this.deliveryOption.hashCode() + (Boolean.hashCode(this.shouldSkip) * 31);
    }

    public String toString() {
        return "StagingSkipResult(shouldSkip=" + this.shouldSkip + ", deliveryOption=" + this.deliveryOption + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
