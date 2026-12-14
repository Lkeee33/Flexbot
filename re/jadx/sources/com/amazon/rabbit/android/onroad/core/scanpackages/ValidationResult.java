package com.amazon.rabbit.android.onroad.core.scanpackages;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesConstants.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ValidationResult;", "", "scanFailureType", "", "validationType", "Lcom/amazon/rabbit/android/shared/ValidationType;", "message", GlanceViewTracker.JSON_KEY_ITEM_ID, "fulfillmentId", "itemType", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItemType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/shared/ValidationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItemType;)V", "getScanFailureType", "()Ljava/lang/String;", "getValidationType", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "getMessage", "getItemId", "getFulfillmentId", "getItemType", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidationResult {
    private final String fulfillmentId;
    private final String itemId;
    private final ScannableItemType itemType;
    private final String message;
    private final String scanFailureType;
    private final ValidationType validationType;

    public ValidationResult(String str, ValidationType validationType, String str2, String itemId, String str3, ScannableItemType scannableItemType) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.scanFailureType = str;
        this.validationType = validationType;
        this.message = str2;
        this.itemId = itemId;
        this.fulfillmentId = str3;
        this.itemType = scannableItemType;
    }

    public /* synthetic */ ValidationResult(String str, ValidationType validationType, String str2, String str3, String str4, ScannableItemType scannableItemType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, validationType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : scannableItemType);
    }

    public static /* synthetic */ ValidationResult copy$default(ValidationResult validationResult, String str, ValidationType validationType, String str2, String str3, String str4, ScannableItemType scannableItemType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = validationResult.scanFailureType;
        }
        if ((i2 & 2) != 0) {
            validationType = validationResult.validationType;
        }
        if ((i2 & 4) != 0) {
            str2 = validationResult.message;
        }
        if ((i2 & 8) != 0) {
            str3 = validationResult.itemId;
        }
        if ((i2 & 16) != 0) {
            str4 = validationResult.fulfillmentId;
        }
        if ((i2 & 32) != 0) {
            scannableItemType = validationResult.itemType;
        }
        String str5 = str4;
        ScannableItemType scannableItemType2 = scannableItemType;
        return validationResult.copy(str, validationType, str2, str3, str5, scannableItemType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScanFailureType() {
        return this.scanFailureType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ValidationType getValidationType() {
        return this.validationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFulfillmentId() {
        return this.fulfillmentId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ScannableItemType getItemType() {
        return this.itemType;
    }

    public final ValidationResult copy(String scanFailureType, ValidationType validationType, String message, String itemId, String fulfillmentId, ScannableItemType itemType) {
        Intrinsics.checkNotNullParameter(validationType, "validationType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new ValidationResult(scanFailureType, validationType, message, itemId, fulfillmentId, itemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationResult)) {
            return false;
        }
        ValidationResult validationResult = (ValidationResult) other;
        return Intrinsics.areEqual(this.scanFailureType, validationResult.scanFailureType) && this.validationType == validationResult.validationType && Intrinsics.areEqual(this.message, validationResult.message) && Intrinsics.areEqual(this.itemId, validationResult.itemId) && Intrinsics.areEqual(this.fulfillmentId, validationResult.fulfillmentId) && this.itemType == validationResult.itemType;
    }

    public final String getFulfillmentId() {
        return this.fulfillmentId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final ScannableItemType getItemType() {
        return this.itemType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getScanFailureType() {
        return this.scanFailureType;
    }

    public final ValidationType getValidationType() {
        return this.validationType;
    }

    public int hashCode() {
        String str = this.scanFailureType;
        int iHashCode = (this.validationType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.message;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.itemId);
        String str3 = this.fulfillmentId;
        int iHashCode2 = (iM + (str3 == null ? 0 : str3.hashCode())) * 31;
        ScannableItemType scannableItemType = this.itemType;
        return iHashCode2 + (scannableItemType != null ? scannableItemType.hashCode() : 0);
    }

    public String toString() {
        String str = this.scanFailureType;
        ValidationType validationType = this.validationType;
        String str2 = this.message;
        String str3 = this.itemId;
        String str4 = this.fulfillmentId;
        ScannableItemType scannableItemType = this.itemType;
        StringBuilder sb = new StringBuilder("ValidationResult(scanFailureType=");
        sb.append(str);
        sb.append(", validationType=");
        sb.append(validationType);
        sb.append(", message=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", itemId=", str3, ", fulfillmentId=");
        sb.append(str4);
        sb.append(", itemType=");
        sb.append(scannableItemType);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
