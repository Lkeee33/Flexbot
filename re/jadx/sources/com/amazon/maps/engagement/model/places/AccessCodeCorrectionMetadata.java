package com.amazon.maps.engagement.model.places;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessCodeCorrectionMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/maps/engagement/model/places/AccessCodeCorrectionMetadata;", "", "existingValue", "", "suggestedValue", "accessCodeType", "Lcom/amazon/maps/engagement/model/places/AccessCodeType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/maps/engagement/model/places/AccessCodeType;)V", "getExistingValue", "()Ljava/lang/String;", "getSuggestedValue", "getAccessCodeType", "()Lcom/amazon/maps/engagement/model/places/AccessCodeType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessCodeCorrectionMetadata {
    private final AccessCodeType accessCodeType;
    private final String existingValue;
    private final String suggestedValue;

    public AccessCodeCorrectionMetadata(String str, String suggestedValue, AccessCodeType accessCodeType) {
        Intrinsics.checkNotNullParameter(suggestedValue, "suggestedValue");
        this.existingValue = str;
        this.suggestedValue = suggestedValue;
        this.accessCodeType = accessCodeType;
    }

    public static /* synthetic */ AccessCodeCorrectionMetadata copy$default(AccessCodeCorrectionMetadata accessCodeCorrectionMetadata, String str, String str2, AccessCodeType accessCodeType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessCodeCorrectionMetadata.existingValue;
        }
        if ((i2 & 2) != 0) {
            str2 = accessCodeCorrectionMetadata.suggestedValue;
        }
        if ((i2 & 4) != 0) {
            accessCodeType = accessCodeCorrectionMetadata.accessCodeType;
        }
        return accessCodeCorrectionMetadata.copy(str, str2, accessCodeType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExistingValue() {
        return this.existingValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AccessCodeType getAccessCodeType() {
        return this.accessCodeType;
    }

    public final AccessCodeCorrectionMetadata copy(String existingValue, String suggestedValue, AccessCodeType accessCodeType) {
        Intrinsics.checkNotNullParameter(suggestedValue, "suggestedValue");
        return new AccessCodeCorrectionMetadata(existingValue, suggestedValue, accessCodeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessCodeCorrectionMetadata)) {
            return false;
        }
        AccessCodeCorrectionMetadata accessCodeCorrectionMetadata = (AccessCodeCorrectionMetadata) other;
        return Intrinsics.areEqual(this.existingValue, accessCodeCorrectionMetadata.existingValue) && Intrinsics.areEqual(this.suggestedValue, accessCodeCorrectionMetadata.suggestedValue) && this.accessCodeType == accessCodeCorrectionMetadata.accessCodeType;
    }

    public final AccessCodeType getAccessCodeType() {
        return this.accessCodeType;
    }

    public final String getExistingValue() {
        return this.existingValue;
    }

    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    public int hashCode() {
        String str = this.existingValue;
        int iM = c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.suggestedValue);
        AccessCodeType accessCodeType = this.accessCodeType;
        return iM + (accessCodeType != null ? accessCodeType.hashCode() : 0);
    }

    public String toString() {
        String str = this.existingValue;
        String str2 = this.suggestedValue;
        AccessCodeType accessCodeType = this.accessCodeType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessCodeCorrectionMetadata(existingValue=", str, ", suggestedValue=", str2, ", accessCodeType=");
        sbM.append(accessCodeType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
