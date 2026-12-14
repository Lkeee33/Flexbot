package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/DeliveryInstructionFeedbackIngressCard;", "Lcom/amazon/treeadapter/TreeNodeValue;", "substopId", "", "<init>", "(Ljava/lang/String;)V", "getSubstopId", "()Ljava/lang/String;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryInstructionFeedbackIngressCard implements TreeNodeValue {
    private final String substopId;

    public DeliveryInstructionFeedbackIngressCard(String substopId) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        this.substopId = substopId;
    }

    public static /* synthetic */ DeliveryInstructionFeedbackIngressCard copy$default(DeliveryInstructionFeedbackIngressCard deliveryInstructionFeedbackIngressCard, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryInstructionFeedbackIngressCard.substopId;
        }
        return deliveryInstructionFeedbackIngressCard.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    public final DeliveryInstructionFeedbackIngressCard copy(String substopId) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        return new DeliveryInstructionFeedbackIngressCard(substopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeliveryInstructionFeedbackIngressCard) && Intrinsics.areEqual(this.substopId, ((DeliveryInstructionFeedbackIngressCard) other).substopId);
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        return this.substopId.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof DeliveryInstructionFeedbackIngressCard;
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DeliveryInstructionFeedbackIngressCard(substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
