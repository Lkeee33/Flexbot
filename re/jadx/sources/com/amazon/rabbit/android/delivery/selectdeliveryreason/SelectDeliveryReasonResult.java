package com.amazon.rabbit.android.delivery.selectdeliveryreason;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.stopdetail.PhotoGalleryStateMachineAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectDeliveryReasonContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0001HÆ\u0003J\u000e\u0010\u0016\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0017J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonResult;", "", "reasonCode", "displayText", "", "action", "Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryAction;", "photoGalleryStateMachineAttributes", "Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "thumbnailPhotoReasonCode", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryAction;Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;Ljava/lang/String;)V", "getReasonCode", "()Ljava/lang/Object;", "getDisplayText$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getAction", "()Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryAction;", "getPhotoGalleryStateMachineAttributes", "()Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "getThumbnailPhotoReasonCode", "component1", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectDeliveryReasonResult {
    private final SelectDeliveryAction action;
    private final String displayText;
    private final PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes;
    private final Object reasonCode;
    private final String thumbnailPhotoReasonCode;

    public SelectDeliveryReasonResult(Object reasonCode, String displayText, SelectDeliveryAction selectDeliveryAction, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.reasonCode = reasonCode;
        this.displayText = displayText;
        this.action = selectDeliveryAction;
        this.photoGalleryStateMachineAttributes = photoGalleryStateMachineAttributes;
        this.thumbnailPhotoReasonCode = str;
    }

    public /* synthetic */ SelectDeliveryReasonResult(Object obj, String str, SelectDeliveryAction selectDeliveryAction, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, (i2 & 4) != 0 ? null : selectDeliveryAction, (i2 & 8) != 0 ? null : photoGalleryStateMachineAttributes, (i2 & 16) != 0 ? null : str2);
    }

    public static /* synthetic */ SelectDeliveryReasonResult copy$default(SelectDeliveryReasonResult selectDeliveryReasonResult, Object obj, String str, SelectDeliveryAction selectDeliveryAction, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = selectDeliveryReasonResult.reasonCode;
        }
        if ((i2 & 2) != 0) {
            str = selectDeliveryReasonResult.displayText;
        }
        if ((i2 & 4) != 0) {
            selectDeliveryAction = selectDeliveryReasonResult.action;
        }
        if ((i2 & 8) != 0) {
            photoGalleryStateMachineAttributes = selectDeliveryReasonResult.photoGalleryStateMachineAttributes;
        }
        if ((i2 & 16) != 0) {
            str2 = selectDeliveryReasonResult.thumbnailPhotoReasonCode;
        }
        String str3 = str2;
        SelectDeliveryAction selectDeliveryAction2 = selectDeliveryAction;
        return selectDeliveryReasonResult.copy(obj, str, selectDeliveryAction2, photoGalleryStateMachineAttributes, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SelectDeliveryAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes() {
        return this.photoGalleryStateMachineAttributes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThumbnailPhotoReasonCode() {
        return this.thumbnailPhotoReasonCode;
    }

    public final SelectDeliveryReasonResult copy(Object reasonCode, String displayText, SelectDeliveryAction action, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String thumbnailPhotoReasonCode) {
        Intrinsics.checkNotNullParameter(reasonCode, "reasonCode");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        return new SelectDeliveryReasonResult(reasonCode, displayText, action, photoGalleryStateMachineAttributes, thumbnailPhotoReasonCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectDeliveryReasonResult)) {
            return false;
        }
        SelectDeliveryReasonResult selectDeliveryReasonResult = (SelectDeliveryReasonResult) other;
        return Intrinsics.areEqual(this.reasonCode, selectDeliveryReasonResult.reasonCode) && Intrinsics.areEqual(this.displayText, selectDeliveryReasonResult.displayText) && this.action == selectDeliveryReasonResult.action && Intrinsics.areEqual(this.photoGalleryStateMachineAttributes, selectDeliveryReasonResult.photoGalleryStateMachineAttributes) && Intrinsics.areEqual(this.thumbnailPhotoReasonCode, selectDeliveryReasonResult.thumbnailPhotoReasonCode);
    }

    public final SelectDeliveryAction getAction() {
        return this.action;
    }

    public final String getDisplayText$RabbitAndroidStandardDelivery_release() {
        return this.displayText;
    }

    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes() {
        return this.photoGalleryStateMachineAttributes;
    }

    public final Object getReasonCode() {
        return this.reasonCode;
    }

    public final String getThumbnailPhotoReasonCode() {
        return this.thumbnailPhotoReasonCode;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.reasonCode.hashCode() * 31, 31, this.displayText);
        SelectDeliveryAction selectDeliveryAction = this.action;
        int iHashCode = (iM + (selectDeliveryAction == null ? 0 : selectDeliveryAction.hashCode())) * 31;
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = this.photoGalleryStateMachineAttributes;
        int iHashCode2 = (iHashCode + (photoGalleryStateMachineAttributes == null ? 0 : photoGalleryStateMachineAttributes.hashCode())) * 31;
        String str = this.thumbnailPhotoReasonCode;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Object obj = this.reasonCode;
        String str = this.displayText;
        SelectDeliveryAction selectDeliveryAction = this.action;
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = this.photoGalleryStateMachineAttributes;
        String str2 = this.thumbnailPhotoReasonCode;
        StringBuilder sb = new StringBuilder("SelectDeliveryReasonResult(reasonCode=");
        sb.append(obj);
        sb.append(", displayText=");
        sb.append(str);
        sb.append(", action=");
        sb.append(selectDeliveryAction);
        sb.append(", photoGalleryStateMachineAttributes=");
        sb.append(photoGalleryStateMachineAttributes);
        sb.append(", thumbnailPhotoReasonCode=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
