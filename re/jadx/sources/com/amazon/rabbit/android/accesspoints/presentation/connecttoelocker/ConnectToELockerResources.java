package com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/ConnectToELockerResources;", "", "title", "", "backgroundResource", "iconResource", "lockerName", "messageBody", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getBackgroundResource$RabbitAndroidAccessPoints_release", "getIconResource$RabbitAndroidAccessPoints_release", "getLockerName$RabbitAndroidAccessPoints_release", "getMessageBody$RabbitAndroidAccessPoints_release", "getButtonTitle$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConnectToELockerResources {
    private final String backgroundResource;
    private final String buttonTitle;
    private final String iconResource;
    private final String lockerName;
    private final String messageBody;
    private final String title;

    public ConnectToELockerResources(String title, String backgroundResource, String iconResource, String lockerName, String messageBody, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(backgroundResource, "backgroundResource");
        Intrinsics.checkNotNullParameter(iconResource, "iconResource");
        Intrinsics.checkNotNullParameter(lockerName, "lockerName");
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        this.title = title;
        this.backgroundResource = backgroundResource;
        this.iconResource = iconResource;
        this.lockerName = lockerName;
        this.messageBody = messageBody;
        this.buttonTitle = str;
    }

    public static /* synthetic */ ConnectToELockerResources copy$default(ConnectToELockerResources connectToELockerResources, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = connectToELockerResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = connectToELockerResources.backgroundResource;
        }
        if ((i2 & 4) != 0) {
            str3 = connectToELockerResources.iconResource;
        }
        if ((i2 & 8) != 0) {
            str4 = connectToELockerResources.lockerName;
        }
        if ((i2 & 16) != 0) {
            str5 = connectToELockerResources.messageBody;
        }
        if ((i2 & 32) != 0) {
            str6 = connectToELockerResources.buttonTitle;
        }
        String str7 = str5;
        String str8 = str6;
        return connectToELockerResources.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getBackgroundResource() {
        return this.backgroundResource;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getIconResource() {
        return this.iconResource;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getLockerName() {
        return this.lockerName;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getMessageBody() {
        return this.messageBody;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final ConnectToELockerResources copy(String title, String backgroundResource, String iconResource, String lockerName, String messageBody, String buttonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(backgroundResource, "backgroundResource");
        Intrinsics.checkNotNullParameter(iconResource, "iconResource");
        Intrinsics.checkNotNullParameter(lockerName, "lockerName");
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        return new ConnectToELockerResources(title, backgroundResource, iconResource, lockerName, messageBody, buttonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectToELockerResources)) {
            return false;
        }
        ConnectToELockerResources connectToELockerResources = (ConnectToELockerResources) other;
        return Intrinsics.areEqual(this.title, connectToELockerResources.title) && Intrinsics.areEqual(this.backgroundResource, connectToELockerResources.backgroundResource) && Intrinsics.areEqual(this.iconResource, connectToELockerResources.iconResource) && Intrinsics.areEqual(this.lockerName, connectToELockerResources.lockerName) && Intrinsics.areEqual(this.messageBody, connectToELockerResources.messageBody) && Intrinsics.areEqual(this.buttonTitle, connectToELockerResources.buttonTitle);
    }

    public final String getBackgroundResource$RabbitAndroidAccessPoints_release() {
        return this.backgroundResource;
    }

    public final String getButtonTitle$RabbitAndroidAccessPoints_release() {
        return this.buttonTitle;
    }

    public final String getIconResource$RabbitAndroidAccessPoints_release() {
        return this.iconResource;
    }

    public final String getLockerName$RabbitAndroidAccessPoints_release() {
        return this.lockerName;
    }

    public final String getMessageBody$RabbitAndroidAccessPoints_release() {
        return this.messageBody;
    }

    public final String getTitle$RabbitAndroidAccessPoints_release() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.backgroundResource), 31, this.iconResource), 31, this.lockerName), 31, this.messageBody);
        String str = this.buttonTitle;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.title;
        String str2 = this.backgroundResource;
        String str3 = this.iconResource;
        String str4 = this.lockerName;
        String str5 = this.messageBody;
        String str6 = this.buttonTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ConnectToELockerResources(title=", str, ", backgroundResource=", str2, ", iconResource=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", lockerName=", str4, ", messageBody=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str5, ", buttonTitle=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
