package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.SimpsonConfigRequestInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedContract;", "", "widgetConfigRequest", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "additionalData", "Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;)V", "getWidgetConfigRequest", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "getAdditionalData", "()Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WidgetFeedContract {
    private final WidgetFeedAdditionalData additionalData;
    private final SimpsonConfigRequestInternal widgetConfigRequest;

    public WidgetFeedContract(SimpsonConfigRequestInternal widgetConfigRequest, WidgetFeedAdditionalData additionalData) {
        Intrinsics.checkNotNullParameter(widgetConfigRequest, "widgetConfigRequest");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        this.widgetConfigRequest = widgetConfigRequest;
        this.additionalData = additionalData;
    }

    public static /* synthetic */ WidgetFeedContract copy$default(WidgetFeedContract widgetFeedContract, SimpsonConfigRequestInternal simpsonConfigRequestInternal, WidgetFeedAdditionalData widgetFeedAdditionalData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            simpsonConfigRequestInternal = widgetFeedContract.widgetConfigRequest;
        }
        if ((i2 & 2) != 0) {
            widgetFeedAdditionalData = widgetFeedContract.additionalData;
        }
        return widgetFeedContract.copy(simpsonConfigRequestInternal, widgetFeedAdditionalData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SimpsonConfigRequestInternal getWidgetConfigRequest() {
        return this.widgetConfigRequest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetFeedAdditionalData getAdditionalData() {
        return this.additionalData;
    }

    public final WidgetFeedContract copy(SimpsonConfigRequestInternal widgetConfigRequest, WidgetFeedAdditionalData additionalData) {
        Intrinsics.checkNotNullParameter(widgetConfigRequest, "widgetConfigRequest");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        return new WidgetFeedContract(widgetConfigRequest, additionalData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetFeedContract)) {
            return false;
        }
        WidgetFeedContract widgetFeedContract = (WidgetFeedContract) other;
        return Intrinsics.areEqual(this.widgetConfigRequest, widgetFeedContract.widgetConfigRequest) && Intrinsics.areEqual(this.additionalData, widgetFeedContract.additionalData);
    }

    public final WidgetFeedAdditionalData getAdditionalData() {
        return this.additionalData;
    }

    public final SimpsonConfigRequestInternal getWidgetConfigRequest() {
        return this.widgetConfigRequest;
    }

    public int hashCode() {
        return this.additionalData.hashCode() + (this.widgetConfigRequest.hashCode() * 31);
    }

    public String toString() {
        return "WidgetFeedContract(widgetConfigRequest=" + this.widgetConfigRequest + ", additionalData=" + this.additionalData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
