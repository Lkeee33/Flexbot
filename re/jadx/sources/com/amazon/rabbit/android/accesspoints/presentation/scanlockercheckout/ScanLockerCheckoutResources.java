package com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanLockerCheckoutContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001dJE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;", "", "title", "", "subtitle", "startOverlayTitle", "inProgressOverlayTitle", "duplicateFeedbackMessage", "invalidFeedbackMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getSubtitle$RabbitAndroidAccessPoints_release", "getStartOverlayTitle$RabbitAndroidAccessPoints_release", "getInProgressOverlayTitle$RabbitAndroidAccessPoints_release", "getDuplicateFeedbackMessage$RabbitAndroidAccessPoints_release", "getInvalidFeedbackMessage$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanLockerCheckoutResources {
    private final String duplicateFeedbackMessage;
    private final String inProgressOverlayTitle;
    private final String invalidFeedbackMessage;
    private final String startOverlayTitle;
    private final String subtitle;
    private final String title;

    public ScanLockerCheckoutResources(String title, String subtitle, String startOverlayTitle, String inProgressOverlayTitle, String duplicateFeedbackMessage, String invalidFeedbackMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(startOverlayTitle, "startOverlayTitle");
        Intrinsics.checkNotNullParameter(inProgressOverlayTitle, "inProgressOverlayTitle");
        Intrinsics.checkNotNullParameter(duplicateFeedbackMessage, "duplicateFeedbackMessage");
        Intrinsics.checkNotNullParameter(invalidFeedbackMessage, "invalidFeedbackMessage");
        this.title = title;
        this.subtitle = subtitle;
        this.startOverlayTitle = startOverlayTitle;
        this.inProgressOverlayTitle = inProgressOverlayTitle;
        this.duplicateFeedbackMessage = duplicateFeedbackMessage;
        this.invalidFeedbackMessage = invalidFeedbackMessage;
    }

    public static /* synthetic */ ScanLockerCheckoutResources copy$default(ScanLockerCheckoutResources scanLockerCheckoutResources, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanLockerCheckoutResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = scanLockerCheckoutResources.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = scanLockerCheckoutResources.startOverlayTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = scanLockerCheckoutResources.inProgressOverlayTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = scanLockerCheckoutResources.duplicateFeedbackMessage;
        }
        if ((i2 & 32) != 0) {
            str6 = scanLockerCheckoutResources.invalidFeedbackMessage;
        }
        String str7 = str5;
        String str8 = str6;
        return scanLockerCheckoutResources.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getStartOverlayTitle() {
        return this.startOverlayTitle;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getInProgressOverlayTitle() {
        return this.inProgressOverlayTitle;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getDuplicateFeedbackMessage() {
        return this.duplicateFeedbackMessage;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getInvalidFeedbackMessage() {
        return this.invalidFeedbackMessage;
    }

    public final ScanLockerCheckoutResources copy(String title, String subtitle, String startOverlayTitle, String inProgressOverlayTitle, String duplicateFeedbackMessage, String invalidFeedbackMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(startOverlayTitle, "startOverlayTitle");
        Intrinsics.checkNotNullParameter(inProgressOverlayTitle, "inProgressOverlayTitle");
        Intrinsics.checkNotNullParameter(duplicateFeedbackMessage, "duplicateFeedbackMessage");
        Intrinsics.checkNotNullParameter(invalidFeedbackMessage, "invalidFeedbackMessage");
        return new ScanLockerCheckoutResources(title, subtitle, startOverlayTitle, inProgressOverlayTitle, duplicateFeedbackMessage, invalidFeedbackMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanLockerCheckoutResources)) {
            return false;
        }
        ScanLockerCheckoutResources scanLockerCheckoutResources = (ScanLockerCheckoutResources) other;
        return Intrinsics.areEqual(this.title, scanLockerCheckoutResources.title) && Intrinsics.areEqual(this.subtitle, scanLockerCheckoutResources.subtitle) && Intrinsics.areEqual(this.startOverlayTitle, scanLockerCheckoutResources.startOverlayTitle) && Intrinsics.areEqual(this.inProgressOverlayTitle, scanLockerCheckoutResources.inProgressOverlayTitle) && Intrinsics.areEqual(this.duplicateFeedbackMessage, scanLockerCheckoutResources.duplicateFeedbackMessage) && Intrinsics.areEqual(this.invalidFeedbackMessage, scanLockerCheckoutResources.invalidFeedbackMessage);
    }

    public final String getDuplicateFeedbackMessage$RabbitAndroidAccessPoints_release() {
        return this.duplicateFeedbackMessage;
    }

    public final String getInProgressOverlayTitle$RabbitAndroidAccessPoints_release() {
        return this.inProgressOverlayTitle;
    }

    public final String getInvalidFeedbackMessage$RabbitAndroidAccessPoints_release() {
        return this.invalidFeedbackMessage;
    }

    public final String getStartOverlayTitle$RabbitAndroidAccessPoints_release() {
        return this.startOverlayTitle;
    }

    public final String getSubtitle$RabbitAndroidAccessPoints_release() {
        return this.subtitle;
    }

    public final String getTitle$RabbitAndroidAccessPoints_release() {
        return this.title;
    }

    public int hashCode() {
        return this.invalidFeedbackMessage.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subtitle), 31, this.startOverlayTitle), 31, this.inProgressOverlayTitle), 31, this.duplicateFeedbackMessage);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.startOverlayTitle;
        String str4 = this.inProgressOverlayTitle;
        String str5 = this.duplicateFeedbackMessage;
        String str6 = this.invalidFeedbackMessage;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScanLockerCheckoutResources(title=", str, ", subtitle=", str2, ", startOverlayTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", inProgressOverlayTitle=", str4, ", duplicateFeedbackMessage=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", invalidFeedbackMessage=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
