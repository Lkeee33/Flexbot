package com.amazon.rabbit.android.presentation.view;

import a.G$$ExternalSyntheticOutline0;
import android.text.SpannableString;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DestinationDetailsInfo.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/DestinationDetailsInfo;", "", "largeDetail", "", "smallDetailFirst", "smallBoldDetailFirst", "Landroid/text/SpannableString;", "smallDetailSecond", "extraSmallDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/text/SpannableString;Ljava/lang/String;Ljava/lang/String;)V", "getLargeDetail", "()Ljava/lang/String;", "getSmallDetailFirst", "getSmallBoldDetailFirst", "()Landroid/text/SpannableString;", "getSmallDetailSecond", "getExtraSmallDetail", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DestinationDetailsInfo {
    public static final int $stable = 8;
    private final String extraSmallDetail;
    private final String largeDetail;
    private final SpannableString smallBoldDetailFirst;
    private final String smallDetailFirst;
    private final String smallDetailSecond;

    public DestinationDetailsInfo(String str, String str2, SpannableString spannableString, String str3, String str4) {
        this.largeDetail = str;
        this.smallDetailFirst = str2;
        this.smallBoldDetailFirst = spannableString;
        this.smallDetailSecond = str3;
        this.extraSmallDetail = str4;
    }

    public /* synthetic */ DestinationDetailsInfo(String str, String str2, SpannableString spannableString, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : spannableString, str3, str4);
    }

    public static /* synthetic */ DestinationDetailsInfo copy$default(DestinationDetailsInfo destinationDetailsInfo, String str, String str2, SpannableString spannableString, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = destinationDetailsInfo.largeDetail;
        }
        if ((i2 & 2) != 0) {
            str2 = destinationDetailsInfo.smallDetailFirst;
        }
        if ((i2 & 4) != 0) {
            spannableString = destinationDetailsInfo.smallBoldDetailFirst;
        }
        if ((i2 & 8) != 0) {
            str3 = destinationDetailsInfo.smallDetailSecond;
        }
        if ((i2 & 16) != 0) {
            str4 = destinationDetailsInfo.extraSmallDetail;
        }
        String str5 = str4;
        SpannableString spannableString2 = spannableString;
        return destinationDetailsInfo.copy(str, str2, spannableString2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLargeDetail() {
        return this.largeDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSmallDetailFirst() {
        return this.smallDetailFirst;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpannableString getSmallBoldDetailFirst() {
        return this.smallBoldDetailFirst;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSmallDetailSecond() {
        return this.smallDetailSecond;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExtraSmallDetail() {
        return this.extraSmallDetail;
    }

    public final DestinationDetailsInfo copy(String largeDetail, String smallDetailFirst, SpannableString smallBoldDetailFirst, String smallDetailSecond, String extraSmallDetail) {
        return new DestinationDetailsInfo(largeDetail, smallDetailFirst, smallBoldDetailFirst, smallDetailSecond, extraSmallDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationDetailsInfo)) {
            return false;
        }
        DestinationDetailsInfo destinationDetailsInfo = (DestinationDetailsInfo) other;
        return Intrinsics.areEqual(this.largeDetail, destinationDetailsInfo.largeDetail) && Intrinsics.areEqual(this.smallDetailFirst, destinationDetailsInfo.smallDetailFirst) && Intrinsics.areEqual(this.smallBoldDetailFirst, destinationDetailsInfo.smallBoldDetailFirst) && Intrinsics.areEqual(this.smallDetailSecond, destinationDetailsInfo.smallDetailSecond) && Intrinsics.areEqual(this.extraSmallDetail, destinationDetailsInfo.extraSmallDetail);
    }

    public final String getExtraSmallDetail() {
        return this.extraSmallDetail;
    }

    public final String getLargeDetail() {
        return this.largeDetail;
    }

    public final SpannableString getSmallBoldDetailFirst() {
        return this.smallBoldDetailFirst;
    }

    public final String getSmallDetailFirst() {
        return this.smallDetailFirst;
    }

    public final String getSmallDetailSecond() {
        return this.smallDetailSecond;
    }

    public int hashCode() {
        String str = this.largeDetail;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.smallDetailFirst;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SpannableString spannableString = this.smallBoldDetailFirst;
        int iHashCode3 = (iHashCode2 + (spannableString == null ? 0 : spannableString.hashCode())) * 31;
        String str3 = this.smallDetailSecond;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extraSmallDetail;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.largeDetail;
        String str2 = this.smallDetailFirst;
        SpannableString spannableString = this.smallBoldDetailFirst;
        String str3 = this.smallDetailSecond;
        String str4 = this.extraSmallDetail;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DestinationDetailsInfo(largeDetail=", str, ", smallDetailFirst=", str2, ", smallBoldDetailFirst=");
        sbM.append((Object) spannableString);
        sbM.append(", smallDetailSecond=");
        sbM.append(str3);
        sbM.append(", extraSmallDetail=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
