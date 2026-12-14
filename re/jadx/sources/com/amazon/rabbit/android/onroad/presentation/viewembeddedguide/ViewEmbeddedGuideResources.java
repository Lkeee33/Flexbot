package com.amazon.rabbit.android.onroad.presentation.viewembeddedguide;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewEmbeddedGuideContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/viewembeddedguide/ViewEmbeddedGuideResources;", "", "title", "", "bubbleTitle", "resourceURL", "primaryButtonTitle", "secondaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getBubbleTitle$RabbitAndroidOnRoad_release", "getResourceURL$RabbitAndroidOnRoad_release", "getPrimaryButtonTitle$RabbitAndroidOnRoad_release", "getSecondaryButtonTitle$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "component5", "component5$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewEmbeddedGuideResources {
    private final String bubbleTitle;
    private final String primaryButtonTitle;
    private final String resourceURL;
    private final String secondaryButtonTitle;
    private final String title;

    public ViewEmbeddedGuideResources(String title, String bubbleTitle, String resourceURL, String primaryButtonTitle, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bubbleTitle, "bubbleTitle");
        Intrinsics.checkNotNullParameter(resourceURL, "resourceURL");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.bubbleTitle = bubbleTitle;
        this.resourceURL = resourceURL;
        this.primaryButtonTitle = primaryButtonTitle;
        this.secondaryButtonTitle = str;
    }

    public /* synthetic */ ViewEmbeddedGuideResources(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ ViewEmbeddedGuideResources copy$default(ViewEmbeddedGuideResources viewEmbeddedGuideResources, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewEmbeddedGuideResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = viewEmbeddedGuideResources.bubbleTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = viewEmbeddedGuideResources.resourceURL;
        }
        if ((i2 & 8) != 0) {
            str4 = viewEmbeddedGuideResources.primaryButtonTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = viewEmbeddedGuideResources.secondaryButtonTitle;
        }
        String str6 = str5;
        String str7 = str3;
        return viewEmbeddedGuideResources.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getBubbleTitle() {
        return this.bubbleTitle;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getResourceURL() {
        return this.resourceURL;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final ViewEmbeddedGuideResources copy(String title, String bubbleTitle, String resourceURL, String primaryButtonTitle, String secondaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bubbleTitle, "bubbleTitle");
        Intrinsics.checkNotNullParameter(resourceURL, "resourceURL");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new ViewEmbeddedGuideResources(title, bubbleTitle, resourceURL, primaryButtonTitle, secondaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewEmbeddedGuideResources)) {
            return false;
        }
        ViewEmbeddedGuideResources viewEmbeddedGuideResources = (ViewEmbeddedGuideResources) other;
        return Intrinsics.areEqual(this.title, viewEmbeddedGuideResources.title) && Intrinsics.areEqual(this.bubbleTitle, viewEmbeddedGuideResources.bubbleTitle) && Intrinsics.areEqual(this.resourceURL, viewEmbeddedGuideResources.resourceURL) && Intrinsics.areEqual(this.primaryButtonTitle, viewEmbeddedGuideResources.primaryButtonTitle) && Intrinsics.areEqual(this.secondaryButtonTitle, viewEmbeddedGuideResources.secondaryButtonTitle);
    }

    public final String getBubbleTitle$RabbitAndroidOnRoad_release() {
        return this.bubbleTitle;
    }

    public final String getPrimaryButtonTitle$RabbitAndroidOnRoad_release() {
        return this.primaryButtonTitle;
    }

    public final String getResourceURL$RabbitAndroidOnRoad_release() {
        return this.resourceURL;
    }

    public final String getSecondaryButtonTitle$RabbitAndroidOnRoad_release() {
        return this.secondaryButtonTitle;
    }

    public final String getTitle$RabbitAndroidOnRoad_release() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.bubbleTitle), 31, this.resourceURL), 31, this.primaryButtonTitle);
        String str = this.secondaryButtonTitle;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.title;
        String str2 = this.bubbleTitle;
        String str3 = this.resourceURL;
        String str4 = this.primaryButtonTitle;
        String str5 = this.secondaryButtonTitle;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ViewEmbeddedGuideResources(title=", str, ", bubbleTitle=", str2, ", resourceURL=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", primaryButtonTitle=", str4, ", secondaryButtonTitle=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
