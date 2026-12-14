package com.amazon.rabbit.android.presentation.scan.model;

import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: PackageScanUIData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/model/PackageErrorRes;", "", "mainTitle", "", "subTitle", "<init>", "(II)V", "getMainTitle", "()I", "getSubTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageErrorRes {
    public static final int $stable = 0;
    private final int mainTitle;
    private final int subTitle;

    public PackageErrorRes(@PluralsRes int i2, @StringRes int i3) {
        this.mainTitle = i2;
        this.subTitle = i3;
    }

    public static /* synthetic */ PackageErrorRes copy$default(PackageErrorRes packageErrorRes, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = packageErrorRes.mainTitle;
        }
        if ((i4 & 2) != 0) {
            i3 = packageErrorRes.subTitle;
        }
        return packageErrorRes.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMainTitle() {
        return this.mainTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSubTitle() {
        return this.subTitle;
    }

    public final PackageErrorRes copy(@PluralsRes int mainTitle, @StringRes int subTitle) {
        return new PackageErrorRes(mainTitle, subTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageErrorRes)) {
            return false;
        }
        PackageErrorRes packageErrorRes = (PackageErrorRes) other;
        return this.mainTitle == packageErrorRes.mainTitle && this.subTitle == packageErrorRes.subTitle;
    }

    public final int getMainTitle() {
        return this.mainTitle;
    }

    public final int getSubTitle() {
        return this.subTitle;
    }

    public int hashCode() {
        return Integer.hashCode(this.subTitle) + (Integer.hashCode(this.mainTitle) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("PackageErrorRes(mainTitle=", this.mainTitle, ", subTitle=", this.subTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
