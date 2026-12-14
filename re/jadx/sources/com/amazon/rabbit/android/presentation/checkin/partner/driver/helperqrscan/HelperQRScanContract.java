package com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperQRScanContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/driver/helperqrscan/HelperQRScanContract;", "", "title", "", "subtitle", "helperCheckinLimit", "", "primaryButtonText", "secondaryButtonText", "shortSessionCodePrefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getHelperCheckinLimit", "()I", "getPrimaryButtonText", "getSecondaryButtonText", "getShortSessionCodePrefix", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HelperQRScanContract {
    public static final int $stable = 0;
    private final int helperCheckinLimit;
    private final String primaryButtonText;
    private final String secondaryButtonText;
    private final String shortSessionCodePrefix;
    private final String subtitle;
    private final String title;

    public HelperQRScanContract(String title, String subtitle, int i2, String primaryButtonText, String secondaryButtonText, String shortSessionCodePrefix) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        Intrinsics.checkNotNullParameter(shortSessionCodePrefix, "shortSessionCodePrefix");
        this.title = title;
        this.subtitle = subtitle;
        this.helperCheckinLimit = i2;
        this.primaryButtonText = primaryButtonText;
        this.secondaryButtonText = secondaryButtonText;
        this.shortSessionCodePrefix = shortSessionCodePrefix;
    }

    public static /* synthetic */ HelperQRScanContract copy$default(HelperQRScanContract helperQRScanContract, String str, String str2, int i2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = helperQRScanContract.title;
        }
        if ((i3 & 2) != 0) {
            str2 = helperQRScanContract.subtitle;
        }
        if ((i3 & 4) != 0) {
            i2 = helperQRScanContract.helperCheckinLimit;
        }
        if ((i3 & 8) != 0) {
            str3 = helperQRScanContract.primaryButtonText;
        }
        if ((i3 & 16) != 0) {
            str4 = helperQRScanContract.secondaryButtonText;
        }
        if ((i3 & 32) != 0) {
            str5 = helperQRScanContract.shortSessionCodePrefix;
        }
        String str6 = str4;
        String str7 = str5;
        return helperQRScanContract.copy(str, str2, i2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHelperCheckinLimit() {
        return this.helperCheckinLimit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShortSessionCodePrefix() {
        return this.shortSessionCodePrefix;
    }

    public final HelperQRScanContract copy(String title, String subtitle, int helperCheckinLimit, String primaryButtonText, String secondaryButtonText, String shortSessionCodePrefix) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(secondaryButtonText, "secondaryButtonText");
        Intrinsics.checkNotNullParameter(shortSessionCodePrefix, "shortSessionCodePrefix");
        return new HelperQRScanContract(title, subtitle, helperCheckinLimit, primaryButtonText, secondaryButtonText, shortSessionCodePrefix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelperQRScanContract)) {
            return false;
        }
        HelperQRScanContract helperQRScanContract = (HelperQRScanContract) other;
        return Intrinsics.areEqual(this.title, helperQRScanContract.title) && Intrinsics.areEqual(this.subtitle, helperQRScanContract.subtitle) && this.helperCheckinLimit == helperQRScanContract.helperCheckinLimit && Intrinsics.areEqual(this.primaryButtonText, helperQRScanContract.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, helperQRScanContract.secondaryButtonText) && Intrinsics.areEqual(this.shortSessionCodePrefix, helperQRScanContract.shortSessionCodePrefix);
    }

    public final int getHelperCheckinLimit() {
        return this.helperCheckinLimit;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final String getShortSessionCodePrefix() {
        return this.shortSessionCodePrefix;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.shortSessionCodePrefix.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.helperCheckinLimit, c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subtitle), 31), 31, this.primaryButtonText), 31, this.secondaryButtonText);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        int i2 = this.helperCheckinLimit;
        String str3 = this.primaryButtonText;
        String str4 = this.secondaryButtonText;
        String str5 = this.shortSessionCodePrefix;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("HelperQRScanContract(title=", str, ", subtitle=", str2, ", helperCheckinLimit=");
        g$$ExternalSyntheticOutline1.m(i2, ", primaryButtonText=", str3, ", secondaryButtonText=", sbM);
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", shortSessionCodePrefix=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
