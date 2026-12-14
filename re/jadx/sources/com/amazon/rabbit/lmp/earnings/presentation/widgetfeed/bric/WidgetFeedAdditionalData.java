package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;", "", "titleStringId", "", "providerEarningsInternal", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "<init>", "(ILcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "getTitleStringId", "()I", "getProviderEarningsInternal", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "setProviderEarningsInternal", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;)V", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "setEarningsBiller", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WidgetFeedAdditionalData {
    private ProviderEarningsBillerInternal earningsBiller;
    private ProviderEarningsInternal providerEarningsInternal;
    private final int titleStringId;

    public WidgetFeedAdditionalData(@StringRes int i2, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.titleStringId = i2;
        this.providerEarningsInternal = providerEarningsInternal;
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public /* synthetic */ WidgetFeedAdditionalData(int i2, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : providerEarningsInternal, (i3 & 4) != 0 ? null : providerEarningsBillerInternal);
    }

    public static /* synthetic */ WidgetFeedAdditionalData copy$default(WidgetFeedAdditionalData widgetFeedAdditionalData, int i2, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal providerEarningsBillerInternal, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = widgetFeedAdditionalData.titleStringId;
        }
        if ((i3 & 2) != 0) {
            providerEarningsInternal = widgetFeedAdditionalData.providerEarningsInternal;
        }
        if ((i3 & 4) != 0) {
            providerEarningsBillerInternal = widgetFeedAdditionalData.earningsBiller;
        }
        return widgetFeedAdditionalData.copy(i2, providerEarningsInternal, providerEarningsBillerInternal);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTitleStringId() {
        return this.titleStringId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProviderEarningsInternal getProviderEarningsInternal() {
        return this.providerEarningsInternal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final WidgetFeedAdditionalData copy(@StringRes int titleStringId, ProviderEarningsInternal providerEarningsInternal, ProviderEarningsBillerInternal earningsBiller) {
        return new WidgetFeedAdditionalData(titleStringId, providerEarningsInternal, earningsBiller);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetFeedAdditionalData)) {
            return false;
        }
        WidgetFeedAdditionalData widgetFeedAdditionalData = (WidgetFeedAdditionalData) other;
        return this.titleStringId == widgetFeedAdditionalData.titleStringId && Intrinsics.areEqual(this.providerEarningsInternal, widgetFeedAdditionalData.providerEarningsInternal) && Intrinsics.areEqual(this.earningsBiller, widgetFeedAdditionalData.earningsBiller);
    }

    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final ProviderEarningsInternal getProviderEarningsInternal() {
        return this.providerEarningsInternal;
    }

    public final int getTitleStringId() {
        return this.titleStringId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.titleStringId) * 31;
        ProviderEarningsInternal providerEarningsInternal = this.providerEarningsInternal;
        int iHashCode2 = (iHashCode + (providerEarningsInternal == null ? 0 : providerEarningsInternal.hashCode())) * 31;
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        return iHashCode2 + (providerEarningsBillerInternal != null ? providerEarningsBillerInternal.hashCode() : 0);
    }

    public final void setEarningsBiller(ProviderEarningsBillerInternal providerEarningsBillerInternal) {
        this.earningsBiller = providerEarningsBillerInternal;
    }

    public final void setProviderEarningsInternal(ProviderEarningsInternal providerEarningsInternal) {
        this.providerEarningsInternal = providerEarningsInternal;
    }

    public String toString() {
        return "WidgetFeedAdditionalData(titleStringId=" + this.titleStringId + ", providerEarningsInternal=" + this.providerEarningsInternal + ", earningsBiller=" + this.earningsBiller + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
