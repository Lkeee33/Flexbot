package com.amazon.rabbit.android.lasthundredyards.shared.map;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingMapFragment.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/map/HostFragmentInfo;", "", "tag", "", "containerResId", "", "hideSettingsButton", "", "<init>", "(Ljava/lang/String;IZ)V", "getTag", "()Ljava/lang/String;", "getContainerResId", "()I", "getHideSettingsButton", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HostFragmentInfo {
    private final int containerResId;
    private final boolean hideSettingsButton;
    private final String tag;

    public HostFragmentInfo(String tag, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.containerResId = i2;
        this.hideSettingsButton = z2;
    }

    public static /* synthetic */ HostFragmentInfo copy$default(HostFragmentInfo hostFragmentInfo, String str, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hostFragmentInfo.tag;
        }
        if ((i3 & 2) != 0) {
            i2 = hostFragmentInfo.containerResId;
        }
        if ((i3 & 4) != 0) {
            z2 = hostFragmentInfo.hideSettingsButton;
        }
        return hostFragmentInfo.copy(str, i2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContainerResId() {
        return this.containerResId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHideSettingsButton() {
        return this.hideSettingsButton;
    }

    public final HostFragmentInfo copy(String tag, int containerResId, boolean hideSettingsButton) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new HostFragmentInfo(tag, containerResId, hideSettingsButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HostFragmentInfo)) {
            return false;
        }
        HostFragmentInfo hostFragmentInfo = (HostFragmentInfo) other;
        return Intrinsics.areEqual(this.tag, hostFragmentInfo.tag) && this.containerResId == hostFragmentInfo.containerResId && this.hideSettingsButton == hostFragmentInfo.hideSettingsButton;
    }

    public final int getContainerResId() {
        return this.containerResId;
    }

    public final boolean getHideSettingsButton() {
        return this.hideSettingsButton;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hideSettingsButton) + F$$ExternalSyntheticOutline0.m(this.containerResId, this.tag.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.tag;
        int i2 = this.containerResId;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "HostFragmentInfo(tag=", str, ", containerResId=", ", hideSettingsButton="), this.hideSettingsButton, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
