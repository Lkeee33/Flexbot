package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannersDataInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BannerActionInternal;", "", "actionType", "", "actionValue", "localizedActionMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionType", "()Ljava/lang/String;", "getActionValue", "getLocalizedActionMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BannerActionInternal {
    private final String actionType;
    private final String actionValue;
    private final String localizedActionMessage;

    public BannerActionInternal(String str, String str2, String str3) {
        this.actionType = str;
        this.actionValue = str2;
        this.localizedActionMessage = str3;
    }

    public static /* synthetic */ BannerActionInternal copy$default(BannerActionInternal bannerActionInternal, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bannerActionInternal.actionType;
        }
        if ((i2 & 2) != 0) {
            str2 = bannerActionInternal.actionValue;
        }
        if ((i2 & 4) != 0) {
            str3 = bannerActionInternal.localizedActionMessage;
        }
        return bannerActionInternal.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionValue() {
        return this.actionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalizedActionMessage() {
        return this.localizedActionMessage;
    }

    public final BannerActionInternal copy(String actionType, String actionValue, String localizedActionMessage) {
        return new BannerActionInternal(actionType, actionValue, localizedActionMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerActionInternal)) {
            return false;
        }
        BannerActionInternal bannerActionInternal = (BannerActionInternal) other;
        return Intrinsics.areEqual(this.actionType, bannerActionInternal.actionType) && Intrinsics.areEqual(this.actionValue, bannerActionInternal.actionValue) && Intrinsics.areEqual(this.localizedActionMessage, bannerActionInternal.localizedActionMessage);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getActionValue() {
        return this.actionValue;
    }

    public final String getLocalizedActionMessage() {
        return this.localizedActionMessage;
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionValue;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.localizedActionMessage;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.actionType;
        String str2 = this.actionValue;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BannerActionInternal(actionType=", str, ", actionValue=", str2, ", localizedActionMessage="), this.localizedActionMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
