package com.amazon.rabbit.android.presentation.itinerary;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PillBadgeInfo.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/PillBadgeInfo;", "", "text", "", "backgroundColorId", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getBackgroundColorId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PillBadgeInfo {
    private final int backgroundColorId;
    private final String text;

    public PillBadgeInfo(String text, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.backgroundColorId = i2;
    }

    public static /* synthetic */ PillBadgeInfo copy$default(PillBadgeInfo pillBadgeInfo, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = pillBadgeInfo.text;
        }
        if ((i3 & 2) != 0) {
            i2 = pillBadgeInfo.backgroundColorId;
        }
        return pillBadgeInfo.copy(str, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBackgroundColorId() {
        return this.backgroundColorId;
    }

    public final PillBadgeInfo copy(String text, int backgroundColorId) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new PillBadgeInfo(text, backgroundColorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillBadgeInfo)) {
            return false;
        }
        PillBadgeInfo pillBadgeInfo = (PillBadgeInfo) other;
        return Intrinsics.areEqual(this.text, pillBadgeInfo.text) && this.backgroundColorId == pillBadgeInfo.backgroundColorId;
    }

    public final int getBackgroundColorId() {
        return this.backgroundColorId;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Integer.hashCode(this.backgroundColorId) + (this.text.hashCode() * 31);
    }

    public String toString() {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.backgroundColorId, "PillBadgeInfo(text=", this.text, ", backgroundColorId=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
