package com.amazon.rabbit.android.forwardnode.presentation.routedispatch;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatchRoutesContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b!J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRouteResources;", "", "title", "", "scanQRCodeHeader", "scanQRCodeBody", "scanQRCodeGotItTitle", "markDispatchedTitle", "markNotDispatchedTitle", "primaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitForwardNode_Kotlin_release", "()Ljava/lang/String;", "getScanQRCodeHeader$RabbitForwardNode_Kotlin_release", "getScanQRCodeBody$RabbitForwardNode_Kotlin_release", "getScanQRCodeGotItTitle$RabbitForwardNode_Kotlin_release", "getMarkDispatchedTitle$RabbitForwardNode_Kotlin_release", "getMarkNotDispatchedTitle$RabbitForwardNode_Kotlin_release", "getPrimaryButtonTitle$RabbitForwardNode_Kotlin_release", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "component3", "component3$RabbitForwardNode_Kotlin_release", "component4", "component4$RabbitForwardNode_Kotlin_release", "component5", "component5$RabbitForwardNode_Kotlin_release", "component6", "component6$RabbitForwardNode_Kotlin_release", "component7", "component7$RabbitForwardNode_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DispatchRouteResources {
    private final String markDispatchedTitle;
    private final String markNotDispatchedTitle;
    private final String primaryButtonTitle;
    private final String scanQRCodeBody;
    private final String scanQRCodeGotItTitle;
    private final String scanQRCodeHeader;
    private final String title;

    public DispatchRouteResources(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.title = str;
        this.scanQRCodeHeader = str2;
        this.scanQRCodeBody = str3;
        this.scanQRCodeGotItTitle = str4;
        this.markDispatchedTitle = str5;
        this.markNotDispatchedTitle = str6;
        this.primaryButtonTitle = str7;
    }

    public static /* synthetic */ DispatchRouteResources copy$default(DispatchRouteResources dispatchRouteResources, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dispatchRouteResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = dispatchRouteResources.scanQRCodeHeader;
        }
        if ((i2 & 4) != 0) {
            str3 = dispatchRouteResources.scanQRCodeBody;
        }
        if ((i2 & 8) != 0) {
            str4 = dispatchRouteResources.scanQRCodeGotItTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = dispatchRouteResources.markDispatchedTitle;
        }
        if ((i2 & 32) != 0) {
            str6 = dispatchRouteResources.markNotDispatchedTitle;
        }
        if ((i2 & 64) != 0) {
            str7 = dispatchRouteResources.primaryButtonTitle;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return dispatchRouteResources.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getScanQRCodeHeader() {
        return this.scanQRCodeHeader;
    }

    /* JADX INFO: renamed from: component3$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getScanQRCodeBody() {
        return this.scanQRCodeBody;
    }

    /* JADX INFO: renamed from: component4$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getScanQRCodeGotItTitle() {
        return this.scanQRCodeGotItTitle;
    }

    /* JADX INFO: renamed from: component5$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getMarkDispatchedTitle() {
        return this.markDispatchedTitle;
    }

    /* JADX INFO: renamed from: component6$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getMarkNotDispatchedTitle() {
        return this.markNotDispatchedTitle;
    }

    /* JADX INFO: renamed from: component7$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final DispatchRouteResources copy(String title, String scanQRCodeHeader, String scanQRCodeBody, String scanQRCodeGotItTitle, String markDispatchedTitle, String markNotDispatchedTitle, String primaryButtonTitle) {
        return new DispatchRouteResources(title, scanQRCodeHeader, scanQRCodeBody, scanQRCodeGotItTitle, markDispatchedTitle, markNotDispatchedTitle, primaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DispatchRouteResources)) {
            return false;
        }
        DispatchRouteResources dispatchRouteResources = (DispatchRouteResources) other;
        return Intrinsics.areEqual(this.title, dispatchRouteResources.title) && Intrinsics.areEqual(this.scanQRCodeHeader, dispatchRouteResources.scanQRCodeHeader) && Intrinsics.areEqual(this.scanQRCodeBody, dispatchRouteResources.scanQRCodeBody) && Intrinsics.areEqual(this.scanQRCodeGotItTitle, dispatchRouteResources.scanQRCodeGotItTitle) && Intrinsics.areEqual(this.markDispatchedTitle, dispatchRouteResources.markDispatchedTitle) && Intrinsics.areEqual(this.markNotDispatchedTitle, dispatchRouteResources.markNotDispatchedTitle) && Intrinsics.areEqual(this.primaryButtonTitle, dispatchRouteResources.primaryButtonTitle);
    }

    public final String getMarkDispatchedTitle$RabbitForwardNode_Kotlin_release() {
        return this.markDispatchedTitle;
    }

    public final String getMarkNotDispatchedTitle$RabbitForwardNode_Kotlin_release() {
        return this.markNotDispatchedTitle;
    }

    public final String getPrimaryButtonTitle$RabbitForwardNode_Kotlin_release() {
        return this.primaryButtonTitle;
    }

    public final String getScanQRCodeBody$RabbitForwardNode_Kotlin_release() {
        return this.scanQRCodeBody;
    }

    public final String getScanQRCodeGotItTitle$RabbitForwardNode_Kotlin_release() {
        return this.scanQRCodeGotItTitle;
    }

    public final String getScanQRCodeHeader$RabbitForwardNode_Kotlin_release() {
        return this.scanQRCodeHeader;
    }

    public final String getTitle$RabbitForwardNode_Kotlin_release() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scanQRCodeHeader;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scanQRCodeBody;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scanQRCodeGotItTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.markDispatchedTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.markNotDispatchedTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.primaryButtonTitle;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.scanQRCodeHeader;
        String str3 = this.scanQRCodeBody;
        String str4 = this.scanQRCodeGotItTitle;
        String str5 = this.markDispatchedTitle;
        String str6 = this.markNotDispatchedTitle;
        String str7 = this.primaryButtonTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DispatchRouteResources(title=", str, ", scanQRCodeHeader=", str2, ", scanQRCodeBody=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", scanQRCodeGotItTitle=", str4, ", markDispatchedTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", markNotDispatchedTitle=", str6, ", primaryButtonTitle=");
        return G$$ExternalSyntheticOutline0.m(sbM, str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
