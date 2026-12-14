package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerBannerResources;", "", "bannerText", "", "bannerIcon", "", "bannerColor", "<init>", "(Ljava/lang/String;II)V", "getBannerText", "()Ljava/lang/String;", "getBannerIcon", "()I", "getBannerColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MonitorELockerBannerResources {
    private final int bannerColor;
    private final int bannerIcon;
    private final String bannerText;

    public MonitorELockerBannerResources(String bannerText, @DrawableRes int i2, @ColorRes int i3) {
        Intrinsics.checkNotNullParameter(bannerText, "bannerText");
        this.bannerText = bannerText;
        this.bannerIcon = i2;
        this.bannerColor = i3;
    }

    public static /* synthetic */ MonitorELockerBannerResources copy$default(MonitorELockerBannerResources monitorELockerBannerResources, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = monitorELockerBannerResources.bannerText;
        }
        if ((i4 & 2) != 0) {
            i2 = monitorELockerBannerResources.bannerIcon;
        }
        if ((i4 & 4) != 0) {
            i3 = monitorELockerBannerResources.bannerColor;
        }
        return monitorELockerBannerResources.copy(str, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerText() {
        return this.bannerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBannerIcon() {
        return this.bannerIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBannerColor() {
        return this.bannerColor;
    }

    public final MonitorELockerBannerResources copy(String bannerText, @DrawableRes int bannerIcon, @ColorRes int bannerColor) {
        Intrinsics.checkNotNullParameter(bannerText, "bannerText");
        return new MonitorELockerBannerResources(bannerText, bannerIcon, bannerColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonitorELockerBannerResources)) {
            return false;
        }
        MonitorELockerBannerResources monitorELockerBannerResources = (MonitorELockerBannerResources) other;
        return Intrinsics.areEqual(this.bannerText, monitorELockerBannerResources.bannerText) && this.bannerIcon == monitorELockerBannerResources.bannerIcon && this.bannerColor == monitorELockerBannerResources.bannerColor;
    }

    public final int getBannerColor() {
        return this.bannerColor;
    }

    public final int getBannerIcon() {
        return this.bannerIcon;
    }

    public final String getBannerText() {
        return this.bannerText;
    }

    public int hashCode() {
        return Integer.hashCode(this.bannerColor) + F$$ExternalSyntheticOutline0.m(this.bannerIcon, this.bannerText.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.bannerText;
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.bannerColor, AudioConfigUtil$$ExternalSyntheticOutline1.m(this.bannerIcon, "MonitorELockerBannerResources(bannerText=", str, ", bannerIcon=", ", bannerColor="));
    }
}
