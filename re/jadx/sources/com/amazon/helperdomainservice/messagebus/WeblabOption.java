package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabOption.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/WeblabOption;", "", "driverDirectedId", "", "wotaVersion", "(Ljava/lang/String;Ljava/lang/String;)V", "getDriverDirectedId", "()Ljava/lang/String;", "getWotaVersion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class WeblabOption {
    private final String driverDirectedId;
    private final String wotaVersion;

    /* JADX WARN: Multi-variable type inference failed */
    public WeblabOption() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WeblabOption(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public WeblabOption(String str, String str2) {
        this.driverDirectedId = str;
        this.wotaVersion = str2;
    }

    public /* synthetic */ WeblabOption(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ WeblabOption copy$default(WeblabOption weblabOption, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = weblabOption.driverDirectedId;
        }
        if ((i2 & 2) != 0) {
            str2 = weblabOption.wotaVersion;
        }
        return weblabOption.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverDirectedId() {
        return this.driverDirectedId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWotaVersion() {
        return this.wotaVersion;
    }

    public final WeblabOption copy(String driverDirectedId, String wotaVersion) {
        return new WeblabOption(driverDirectedId, wotaVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeblabOption)) {
            return false;
        }
        WeblabOption weblabOption = (WeblabOption) other;
        return Intrinsics.areEqual(this.driverDirectedId, weblabOption.driverDirectedId) && Intrinsics.areEqual(this.wotaVersion, weblabOption.wotaVersion);
    }

    public final String getDriverDirectedId() {
        return this.driverDirectedId;
    }

    public final String getWotaVersion() {
        return this.wotaVersion;
    }

    public int hashCode() {
        String str = this.driverDirectedId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.wotaVersion;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WeblabOption(driverDirectedId=");
        sb.append(this.driverDirectedId);
        sb.append(", wotaVersion=");
        return G$$ExternalSyntheticOutline0.m(sb, this.wotaVersion, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
