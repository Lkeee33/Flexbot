package com.amazon.visualnav.internal.ui.util;

import android.text.SpannableString;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationFooterUtil.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/visualnav/internal/ui/util/NavigationFooterViewInfo;", "", "headerTitle", "", "captionParts", "Landroid/text/SpannableString;", "routeOverViewButtonStatus", "Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;", "cancelNavButtonStatus", "deliveryNotesButtonStatus", "<init>", "(Ljava/lang/String;Landroid/text/SpannableString;Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;)V", "getHeaderTitle", "()Ljava/lang/String;", "getCaptionParts", "()Landroid/text/SpannableString;", "getRouteOverViewButtonStatus", "()Lcom/amazon/visualnav/internal/ui/util/NavFooterButtonStatus;", "getCancelNavButtonStatus", "getDeliveryNotesButtonStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationFooterViewInfo {
    private final NavFooterButtonStatus cancelNavButtonStatus;
    private final SpannableString captionParts;
    private final NavFooterButtonStatus deliveryNotesButtonStatus;
    private final String headerTitle;
    private final NavFooterButtonStatus routeOverViewButtonStatus;

    public NavigationFooterViewInfo(String headerTitle, SpannableString captionParts, NavFooterButtonStatus routeOverViewButtonStatus, NavFooterButtonStatus cancelNavButtonStatus, NavFooterButtonStatus deliveryNotesButtonStatus) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(captionParts, "captionParts");
        Intrinsics.checkNotNullParameter(routeOverViewButtonStatus, "routeOverViewButtonStatus");
        Intrinsics.checkNotNullParameter(cancelNavButtonStatus, "cancelNavButtonStatus");
        Intrinsics.checkNotNullParameter(deliveryNotesButtonStatus, "deliveryNotesButtonStatus");
        this.headerTitle = headerTitle;
        this.captionParts = captionParts;
        this.routeOverViewButtonStatus = routeOverViewButtonStatus;
        this.cancelNavButtonStatus = cancelNavButtonStatus;
        this.deliveryNotesButtonStatus = deliveryNotesButtonStatus;
    }

    public static /* synthetic */ NavigationFooterViewInfo copy$default(NavigationFooterViewInfo navigationFooterViewInfo, String str, SpannableString spannableString, NavFooterButtonStatus navFooterButtonStatus, NavFooterButtonStatus navFooterButtonStatus2, NavFooterButtonStatus navFooterButtonStatus3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navigationFooterViewInfo.headerTitle;
        }
        if ((i2 & 2) != 0) {
            spannableString = navigationFooterViewInfo.captionParts;
        }
        if ((i2 & 4) != 0) {
            navFooterButtonStatus = navigationFooterViewInfo.routeOverViewButtonStatus;
        }
        if ((i2 & 8) != 0) {
            navFooterButtonStatus2 = navigationFooterViewInfo.cancelNavButtonStatus;
        }
        if ((i2 & 16) != 0) {
            navFooterButtonStatus3 = navigationFooterViewInfo.deliveryNotesButtonStatus;
        }
        NavFooterButtonStatus navFooterButtonStatus4 = navFooterButtonStatus3;
        NavFooterButtonStatus navFooterButtonStatus5 = navFooterButtonStatus;
        return navigationFooterViewInfo.copy(str, spannableString, navFooterButtonStatus5, navFooterButtonStatus2, navFooterButtonStatus4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpannableString getCaptionParts() {
        return this.captionParts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NavFooterButtonStatus getRouteOverViewButtonStatus() {
        return this.routeOverViewButtonStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NavFooterButtonStatus getCancelNavButtonStatus() {
        return this.cancelNavButtonStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NavFooterButtonStatus getDeliveryNotesButtonStatus() {
        return this.deliveryNotesButtonStatus;
    }

    public final NavigationFooterViewInfo copy(String headerTitle, SpannableString captionParts, NavFooterButtonStatus routeOverViewButtonStatus, NavFooterButtonStatus cancelNavButtonStatus, NavFooterButtonStatus deliveryNotesButtonStatus) {
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(captionParts, "captionParts");
        Intrinsics.checkNotNullParameter(routeOverViewButtonStatus, "routeOverViewButtonStatus");
        Intrinsics.checkNotNullParameter(cancelNavButtonStatus, "cancelNavButtonStatus");
        Intrinsics.checkNotNullParameter(deliveryNotesButtonStatus, "deliveryNotesButtonStatus");
        return new NavigationFooterViewInfo(headerTitle, captionParts, routeOverViewButtonStatus, cancelNavButtonStatus, deliveryNotesButtonStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationFooterViewInfo)) {
            return false;
        }
        NavigationFooterViewInfo navigationFooterViewInfo = (NavigationFooterViewInfo) other;
        return Intrinsics.areEqual(this.headerTitle, navigationFooterViewInfo.headerTitle) && Intrinsics.areEqual(this.captionParts, navigationFooterViewInfo.captionParts) && this.routeOverViewButtonStatus == navigationFooterViewInfo.routeOverViewButtonStatus && this.cancelNavButtonStatus == navigationFooterViewInfo.cancelNavButtonStatus && this.deliveryNotesButtonStatus == navigationFooterViewInfo.deliveryNotesButtonStatus;
    }

    public final NavFooterButtonStatus getCancelNavButtonStatus() {
        return this.cancelNavButtonStatus;
    }

    public final SpannableString getCaptionParts() {
        return this.captionParts;
    }

    public final NavFooterButtonStatus getDeliveryNotesButtonStatus() {
        return this.deliveryNotesButtonStatus;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final NavFooterButtonStatus getRouteOverViewButtonStatus() {
        return this.routeOverViewButtonStatus;
    }

    public int hashCode() {
        return this.deliveryNotesButtonStatus.hashCode() + ((this.cancelNavButtonStatus.hashCode() + ((this.routeOverViewButtonStatus.hashCode() + ((this.captionParts.hashCode() + (this.headerTitle.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str = this.headerTitle;
        SpannableString spannableString = this.captionParts;
        return "NavigationFooterViewInfo(headerTitle=" + str + ", captionParts=" + ((Object) spannableString) + ", routeOverViewButtonStatus=" + this.routeOverViewButtonStatus + ", cancelNavButtonStatus=" + this.cancelNavButtonStatus + ", deliveryNotesButtonStatus=" + this.deliveryNotesButtonStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
