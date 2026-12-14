package com.amazon.rabbit.avd.presentation.scanid;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanIdContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/avd/presentation/scanid/ScanIdContract;", "", "minimumAgeRequired", "", "bornBeforeDate", "", "<init>", "(ILjava/lang/String;)V", "getMinimumAgeRequired", "()I", "getBornBeforeDate", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanIdContract {
    private final String bornBeforeDate;
    private final int minimumAgeRequired;

    public ScanIdContract(int i2, String str) {
        this.minimumAgeRequired = i2;
        this.bornBeforeDate = str;
    }

    public /* synthetic */ ScanIdContract(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ScanIdContract copy$default(ScanIdContract scanIdContract, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = scanIdContract.minimumAgeRequired;
        }
        if ((i3 & 2) != 0) {
            str = scanIdContract.bornBeforeDate;
        }
        return scanIdContract.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinimumAgeRequired() {
        return this.minimumAgeRequired;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBornBeforeDate() {
        return this.bornBeforeDate;
    }

    public final ScanIdContract copy(int minimumAgeRequired, String bornBeforeDate) {
        return new ScanIdContract(minimumAgeRequired, bornBeforeDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanIdContract)) {
            return false;
        }
        ScanIdContract scanIdContract = (ScanIdContract) other;
        return this.minimumAgeRequired == scanIdContract.minimumAgeRequired && Intrinsics.areEqual(this.bornBeforeDate, scanIdContract.bornBeforeDate);
    }

    public final String getBornBeforeDate() {
        return this.bornBeforeDate;
    }

    public final int getMinimumAgeRequired() {
        return this.minimumAgeRequired;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.minimumAgeRequired) * 31;
        String str = this.bornBeforeDate;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.minimumAgeRequired, "ScanIdContract(minimumAgeRequired=", ", bornBeforeDate=", this.bornBeforeDate, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
