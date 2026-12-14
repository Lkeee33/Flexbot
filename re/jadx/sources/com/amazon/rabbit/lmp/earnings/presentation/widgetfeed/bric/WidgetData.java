package com.amazon.rabbit.lmp.earnings.presentation.widgetfeed.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ItemizedEarningsDetailInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.QCBlockEarningsInternal;
import com.amazon.rabbit.lmp.earnings.utils.DataHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WidgetFeedInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetData;", "", "additionalDataFromParent", "Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;", "itemizedEarningsDetail", "Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ItemizedEarningsDetailInternal;", "blockDetails", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/QCBlockEarningsInternal;", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;)V", "getAdditionalDataFromParent", "()Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;", "setAdditionalDataFromParent", "(Lcom/amazon/rabbit/lmp/earnings/presentation/widgetfeed/bric/WidgetFeedAdditionalData;)V", "getItemizedEarningsDetail", "()Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;", "setItemizedEarningsDetail", "(Lcom/amazon/rabbit/lmp/earnings/utils/DataHolder;)V", "getBlockDetails", "setBlockDetails", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WidgetData {
    private WidgetFeedAdditionalData additionalDataFromParent;
    private DataHolder<QCBlockEarningsInternal> blockDetails;
    private DataHolder<ItemizedEarningsDetailInternal> itemizedEarningsDetail;

    public WidgetData() {
        this(null, null, null, 7, null);
    }

    public WidgetData(WidgetFeedAdditionalData widgetFeedAdditionalData, DataHolder<ItemizedEarningsDetailInternal> dataHolder, DataHolder<QCBlockEarningsInternal> dataHolder2) {
        this.additionalDataFromParent = widgetFeedAdditionalData;
        this.itemizedEarningsDetail = dataHolder;
        this.blockDetails = dataHolder2;
    }

    public /* synthetic */ WidgetData(WidgetFeedAdditionalData widgetFeedAdditionalData, DataHolder dataHolder, DataHolder dataHolder2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : widgetFeedAdditionalData, (i2 & 2) != 0 ? null : dataHolder, (i2 & 4) != 0 ? null : dataHolder2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WidgetData copy$default(WidgetData widgetData, WidgetFeedAdditionalData widgetFeedAdditionalData, DataHolder dataHolder, DataHolder dataHolder2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            widgetFeedAdditionalData = widgetData.additionalDataFromParent;
        }
        if ((i2 & 2) != 0) {
            dataHolder = widgetData.itemizedEarningsDetail;
        }
        if ((i2 & 4) != 0) {
            dataHolder2 = widgetData.blockDetails;
        }
        return widgetData.copy(widgetFeedAdditionalData, dataHolder, dataHolder2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WidgetFeedAdditionalData getAdditionalDataFromParent() {
        return this.additionalDataFromParent;
    }

    public final DataHolder<ItemizedEarningsDetailInternal> component2() {
        return this.itemizedEarningsDetail;
    }

    public final DataHolder<QCBlockEarningsInternal> component3() {
        return this.blockDetails;
    }

    public final WidgetData copy(WidgetFeedAdditionalData additionalDataFromParent, DataHolder<ItemizedEarningsDetailInternal> itemizedEarningsDetail, DataHolder<QCBlockEarningsInternal> blockDetails) {
        return new WidgetData(additionalDataFromParent, itemizedEarningsDetail, blockDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetData)) {
            return false;
        }
        WidgetData widgetData = (WidgetData) other;
        return Intrinsics.areEqual(this.additionalDataFromParent, widgetData.additionalDataFromParent) && Intrinsics.areEqual(this.itemizedEarningsDetail, widgetData.itemizedEarningsDetail) && Intrinsics.areEqual(this.blockDetails, widgetData.blockDetails);
    }

    public final WidgetFeedAdditionalData getAdditionalDataFromParent() {
        return this.additionalDataFromParent;
    }

    public final DataHolder<QCBlockEarningsInternal> getBlockDetails() {
        return this.blockDetails;
    }

    public final DataHolder<ItemizedEarningsDetailInternal> getItemizedEarningsDetail() {
        return this.itemizedEarningsDetail;
    }

    public int hashCode() {
        WidgetFeedAdditionalData widgetFeedAdditionalData = this.additionalDataFromParent;
        int iHashCode = (widgetFeedAdditionalData == null ? 0 : widgetFeedAdditionalData.hashCode()) * 31;
        DataHolder<ItemizedEarningsDetailInternal> dataHolder = this.itemizedEarningsDetail;
        int iHashCode2 = (iHashCode + (dataHolder == null ? 0 : dataHolder.hashCode())) * 31;
        DataHolder<QCBlockEarningsInternal> dataHolder2 = this.blockDetails;
        return iHashCode2 + (dataHolder2 != null ? dataHolder2.hashCode() : 0);
    }

    public final void setAdditionalDataFromParent(WidgetFeedAdditionalData widgetFeedAdditionalData) {
        this.additionalDataFromParent = widgetFeedAdditionalData;
    }

    public final void setBlockDetails(DataHolder<QCBlockEarningsInternal> dataHolder) {
        this.blockDetails = dataHolder;
    }

    public final void setItemizedEarningsDetail(DataHolder<ItemizedEarningsDetailInternal> dataHolder) {
        this.itemizedEarningsDetail = dataHolder;
    }

    public String toString() {
        return "WidgetData(additionalDataFromParent=" + this.additionalDataFromParent + ", itemizedEarningsDetail=" + this.itemizedEarningsDetail + ", blockDetails=" + this.blockDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
