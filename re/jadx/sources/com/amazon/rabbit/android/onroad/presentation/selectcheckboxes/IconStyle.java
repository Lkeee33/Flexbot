package com.amazon.rabbit.android.onroad.presentation.selectcheckboxes;

import androidx.annotation.ColorRes;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectCheckboxRow.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/IconStyle;", "", ExtendedNewsfeedRow.ICON, "Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "tintColorRes", "", "<init>", "(Lcom/amazon/meridian/icon/MeridianIcon$Icon;I)V", "getIcon", "()Lcom/amazon/meridian/icon/MeridianIcon$Icon;", "getTintColorRes", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IconStyle {
    private final MeridianIcon.Icon icon;
    private final int tintColorRes;

    public IconStyle(MeridianIcon.Icon icon, @ColorRes int i2) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.tintColorRes = i2;
    }

    public static /* synthetic */ IconStyle copy$default(IconStyle iconStyle, MeridianIcon.Icon icon, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            icon = iconStyle.icon;
        }
        if ((i3 & 2) != 0) {
            i2 = iconStyle.tintColorRes;
        }
        return iconStyle.copy(icon, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTintColorRes() {
        return this.tintColorRes;
    }

    public final IconStyle copy(MeridianIcon.Icon icon, @ColorRes int tintColorRes) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new IconStyle(icon, tintColorRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconStyle)) {
            return false;
        }
        IconStyle iconStyle = (IconStyle) other;
        return this.icon == iconStyle.icon && this.tintColorRes == iconStyle.tintColorRes;
    }

    public final MeridianIcon.Icon getIcon() {
        return this.icon;
    }

    public final int getTintColorRes() {
        return this.tintColorRes;
    }

    public int hashCode() {
        return Integer.hashCode(this.tintColorRes) + (this.icon.hashCode() * 31);
    }

    public String toString() {
        return "IconStyle(icon=" + this.icon + ", tintColorRes=" + this.tintColorRes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
