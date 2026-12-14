package com.amazon.rabbit.android.presentation.displaymedia;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayMediaContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0019J5\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaymedia/SubtitleBanner;", "", ExtendedNewsfeedRow.ICON, "", "text", "alignment", "Lcom/amazon/rabbit/android/presentation/displaymedia/TextAlignment;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/android/presentation/displaymedia/SubtitleBannerSize;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/displaymedia/TextAlignment;Lcom/amazon/rabbit/android/presentation/displaymedia/SubtitleBannerSize;)V", "getIcon$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getText$RabbitAndroidCommon_release", "getAlignment$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displaymedia/TextAlignment;", "getSize$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displaymedia/SubtitleBannerSize;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "component4", "component4$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubtitleBanner {
    public static final int $stable = 0;
    private final TextAlignment alignment;
    private final String icon;
    private final SubtitleBannerSize size;
    private final String text;

    public SubtitleBanner(String str, String str2, TextAlignment alignment, SubtitleBannerSize size) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(size, "size");
        this.icon = str;
        this.text = str2;
        this.alignment = alignment;
        this.size = size;
    }

    public /* synthetic */ SubtitleBanner(String str, String str2, TextAlignment textAlignment, SubtitleBannerSize subtitleBannerSize, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? TextAlignment.START : textAlignment, (i2 & 8) != 0 ? SubtitleBannerSize.MEDIUM : subtitleBannerSize);
    }

    public static /* synthetic */ SubtitleBanner copy$default(SubtitleBanner subtitleBanner, String str, String str2, TextAlignment textAlignment, SubtitleBannerSize subtitleBannerSize, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subtitleBanner.icon;
        }
        if ((i2 & 2) != 0) {
            str2 = subtitleBanner.text;
        }
        if ((i2 & 4) != 0) {
            textAlignment = subtitleBanner.alignment;
        }
        if ((i2 & 8) != 0) {
            subtitleBannerSize = subtitleBanner.size;
        }
        return subtitleBanner.copy(str, str2, textAlignment, subtitleBannerSize);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
    public final TextAlignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidCommon_release, reason: from getter */
    public final SubtitleBannerSize getSize() {
        return this.size;
    }

    public final SubtitleBanner copy(String icon, String text, TextAlignment alignment, SubtitleBannerSize size) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(size, "size");
        return new SubtitleBanner(icon, text, alignment, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleBanner)) {
            return false;
        }
        SubtitleBanner subtitleBanner = (SubtitleBanner) other;
        return Intrinsics.areEqual(this.icon, subtitleBanner.icon) && Intrinsics.areEqual(this.text, subtitleBanner.text) && this.alignment == subtitleBanner.alignment && this.size == subtitleBanner.size;
    }

    public final TextAlignment getAlignment$RabbitAndroidCommon_release() {
        return this.alignment;
    }

    public final String getIcon$RabbitAndroidCommon_release() {
        return this.icon;
    }

    public final SubtitleBannerSize getSize$RabbitAndroidCommon_release() {
        return this.size;
    }

    public final String getText$RabbitAndroidCommon_release() {
        return this.text;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return this.size.hashCode() + ((this.alignment.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public String toString() {
        String str = this.icon;
        String str2 = this.text;
        TextAlignment textAlignment = this.alignment;
        SubtitleBannerSize subtitleBannerSize = this.size;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SubtitleBanner(icon=", str, ", text=", str2, ", alignment=");
        sbM.append(textAlignment);
        sbM.append(", size=");
        sbM.append(subtitleBannerSize);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
