package com.amazon.rabbit.android.delivery.selectdeliveryreason;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.stopdetail.PhotoGalleryStateMachineAttributes;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectDeliveryReasonTaskHandlerContractV2.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÀ\u0003¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b!JO\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonTaskHandlerResult;", "", "selectedReasonCodeKey", "", "selectedFulfillmentReasonCodeKey", "selectedReasonCodeDisplayString", "action", "Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonTaskHandlerAction;", "photoGalleryStateMachineAttributes", "Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "thumbnailPhotoReasonCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonTaskHandlerAction;Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;Ljava/lang/String;)V", "getSelectedReasonCodeKey$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getSelectedFulfillmentReasonCodeKey$RabbitAndroidStandardDelivery_release", "getSelectedReasonCodeDisplayString$RabbitAndroidStandardDelivery_release", "getAction$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/delivery/selectdeliveryreason/SelectDeliveryReasonTaskHandlerAction;", "getPhotoGalleryStateMachineAttributes$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "getThumbnailPhotoReasonCode$RabbitAndroidStandardDelivery_release", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "component5", "component5$RabbitAndroidStandardDelivery_release", "component6", "component6$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectDeliveryReasonTaskHandlerResult {
    private final SelectDeliveryReasonTaskHandlerAction action;
    private final PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes;
    private final String selectedFulfillmentReasonCodeKey;
    private final String selectedReasonCodeDisplayString;
    private final String selectedReasonCodeKey;
    private final String thumbnailPhotoReasonCode;

    public SelectDeliveryReasonTaskHandlerResult(String str, String str2, String str3, SelectDeliveryReasonTaskHandlerAction action, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str4) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.selectedReasonCodeKey = str;
        this.selectedFulfillmentReasonCodeKey = str2;
        this.selectedReasonCodeDisplayString = str3;
        this.action = action;
        this.photoGalleryStateMachineAttributes = photoGalleryStateMachineAttributes;
        this.thumbnailPhotoReasonCode = str4;
    }

    public /* synthetic */ SelectDeliveryReasonTaskHandlerResult(String str, String str2, String str3, SelectDeliveryReasonTaskHandlerAction selectDeliveryReasonTaskHandlerAction, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, selectDeliveryReasonTaskHandlerAction, (i2 & 16) != 0 ? null : photoGalleryStateMachineAttributes, (i2 & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ SelectDeliveryReasonTaskHandlerResult copy$default(SelectDeliveryReasonTaskHandlerResult selectDeliveryReasonTaskHandlerResult, String str, String str2, String str3, SelectDeliveryReasonTaskHandlerAction selectDeliveryReasonTaskHandlerAction, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectDeliveryReasonTaskHandlerResult.selectedReasonCodeKey;
        }
        if ((i2 & 2) != 0) {
            str2 = selectDeliveryReasonTaskHandlerResult.selectedFulfillmentReasonCodeKey;
        }
        if ((i2 & 4) != 0) {
            str3 = selectDeliveryReasonTaskHandlerResult.selectedReasonCodeDisplayString;
        }
        if ((i2 & 8) != 0) {
            selectDeliveryReasonTaskHandlerAction = selectDeliveryReasonTaskHandlerResult.action;
        }
        if ((i2 & 16) != 0) {
            photoGalleryStateMachineAttributes = selectDeliveryReasonTaskHandlerResult.photoGalleryStateMachineAttributes;
        }
        if ((i2 & 32) != 0) {
            str4 = selectDeliveryReasonTaskHandlerResult.thumbnailPhotoReasonCode;
        }
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes2 = photoGalleryStateMachineAttributes;
        String str5 = str4;
        return selectDeliveryReasonTaskHandlerResult.copy(str, str2, str3, selectDeliveryReasonTaskHandlerAction, photoGalleryStateMachineAttributes2, str5);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getSelectedReasonCodeKey() {
        return this.selectedReasonCodeKey;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getSelectedFulfillmentReasonCodeKey() {
        return this.selectedFulfillmentReasonCodeKey;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getSelectedReasonCodeDisplayString() {
        return this.selectedReasonCodeDisplayString;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final SelectDeliveryReasonTaskHandlerAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes() {
        return this.photoGalleryStateMachineAttributes;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getThumbnailPhotoReasonCode() {
        return this.thumbnailPhotoReasonCode;
    }

    public final SelectDeliveryReasonTaskHandlerResult copy(String selectedReasonCodeKey, String selectedFulfillmentReasonCodeKey, String selectedReasonCodeDisplayString, SelectDeliveryReasonTaskHandlerAction action, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, String thumbnailPhotoReasonCode) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SelectDeliveryReasonTaskHandlerResult(selectedReasonCodeKey, selectedFulfillmentReasonCodeKey, selectedReasonCodeDisplayString, action, photoGalleryStateMachineAttributes, thumbnailPhotoReasonCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectDeliveryReasonTaskHandlerResult)) {
            return false;
        }
        SelectDeliveryReasonTaskHandlerResult selectDeliveryReasonTaskHandlerResult = (SelectDeliveryReasonTaskHandlerResult) other;
        return Intrinsics.areEqual(this.selectedReasonCodeKey, selectDeliveryReasonTaskHandlerResult.selectedReasonCodeKey) && Intrinsics.areEqual(this.selectedFulfillmentReasonCodeKey, selectDeliveryReasonTaskHandlerResult.selectedFulfillmentReasonCodeKey) && Intrinsics.areEqual(this.selectedReasonCodeDisplayString, selectDeliveryReasonTaskHandlerResult.selectedReasonCodeDisplayString) && this.action == selectDeliveryReasonTaskHandlerResult.action && Intrinsics.areEqual(this.photoGalleryStateMachineAttributes, selectDeliveryReasonTaskHandlerResult.photoGalleryStateMachineAttributes) && Intrinsics.areEqual(this.thumbnailPhotoReasonCode, selectDeliveryReasonTaskHandlerResult.thumbnailPhotoReasonCode);
    }

    public final SelectDeliveryReasonTaskHandlerAction getAction$RabbitAndroidStandardDelivery_release() {
        return this.action;
    }

    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes$RabbitAndroidStandardDelivery_release() {
        return this.photoGalleryStateMachineAttributes;
    }

    public final String getSelectedFulfillmentReasonCodeKey$RabbitAndroidStandardDelivery_release() {
        return this.selectedFulfillmentReasonCodeKey;
    }

    public final String getSelectedReasonCodeDisplayString$RabbitAndroidStandardDelivery_release() {
        return this.selectedReasonCodeDisplayString;
    }

    public final String getSelectedReasonCodeKey$RabbitAndroidStandardDelivery_release() {
        return this.selectedReasonCodeKey;
    }

    public final String getThumbnailPhotoReasonCode$RabbitAndroidStandardDelivery_release() {
        return this.thumbnailPhotoReasonCode;
    }

    public int hashCode() {
        String str = this.selectedReasonCodeKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedFulfillmentReasonCodeKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedReasonCodeDisplayString;
        int iHashCode3 = (this.action.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = this.photoGalleryStateMachineAttributes;
        int iHashCode4 = (iHashCode3 + (photoGalleryStateMachineAttributes == null ? 0 : photoGalleryStateMachineAttributes.hashCode())) * 31;
        String str4 = this.thumbnailPhotoReasonCode;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.selectedReasonCodeKey;
        String str2 = this.selectedFulfillmentReasonCodeKey;
        String str3 = this.selectedReasonCodeDisplayString;
        SelectDeliveryReasonTaskHandlerAction selectDeliveryReasonTaskHandlerAction = this.action;
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = this.photoGalleryStateMachineAttributes;
        String str4 = this.thumbnailPhotoReasonCode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SelectDeliveryReasonTaskHandlerResult(selectedReasonCodeKey=", str, ", selectedFulfillmentReasonCodeKey=", str2, ", selectedReasonCodeDisplayString=");
        sbM.append(str3);
        sbM.append(", action=");
        sbM.append(selectDeliveryReasonTaskHandlerAction);
        sbM.append(", photoGalleryStateMachineAttributes=");
        sbM.append(photoGalleryStateMachineAttributes);
        sbM.append(", thumbnailPhotoReasonCode=");
        sbM.append(str4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
