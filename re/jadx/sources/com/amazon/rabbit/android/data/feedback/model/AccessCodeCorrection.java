package com.amazon.rabbit.android.data.feedback.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessCodeCorrection.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/model/AccessCodeCorrection;", "", "accessCodeType", "", "existingValue", "suggestedValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessCodeType", "()Ljava/lang/String;", "getExistingValue", "getSuggestedValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessCodeCorrection {
    public static final int $stable = 0;

    @SerializedName("accessCodeType")
    private final String accessCodeType;

    @SerializedName("existingValue")
    private final String existingValue;

    @SerializedName("suggestedValue")
    private final String suggestedValue;

    public AccessCodeCorrection(String str, String str2, String str3) {
        this.accessCodeType = str;
        this.existingValue = str2;
        this.suggestedValue = str3;
    }

    public static /* synthetic */ AccessCodeCorrection copy$default(AccessCodeCorrection accessCodeCorrection, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessCodeCorrection.accessCodeType;
        }
        if ((i2 & 2) != 0) {
            str2 = accessCodeCorrection.existingValue;
        }
        if ((i2 & 4) != 0) {
            str3 = accessCodeCorrection.suggestedValue;
        }
        return accessCodeCorrection.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessCodeType() {
        return this.accessCodeType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExistingValue() {
        return this.existingValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    public final AccessCodeCorrection copy(String accessCodeType, String existingValue, String suggestedValue) {
        return new AccessCodeCorrection(accessCodeType, existingValue, suggestedValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessCodeCorrection)) {
            return false;
        }
        AccessCodeCorrection accessCodeCorrection = (AccessCodeCorrection) other;
        return Intrinsics.areEqual(this.accessCodeType, accessCodeCorrection.accessCodeType) && Intrinsics.areEqual(this.existingValue, accessCodeCorrection.existingValue) && Intrinsics.areEqual(this.suggestedValue, accessCodeCorrection.suggestedValue);
    }

    public final String getAccessCodeType() {
        return this.accessCodeType;
    }

    public final String getExistingValue() {
        return this.existingValue;
    }

    public final String getSuggestedValue() {
        return this.suggestedValue;
    }

    public int hashCode() {
        String str = this.accessCodeType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.existingValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.suggestedValue;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.accessCodeType;
        String str2 = this.existingValue;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AccessCodeCorrection(accessCodeType=", str, ", existingValue=", str2, ", suggestedValue="), this.suggestedValue, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
