package com.withpersona.sdk2.camera.feed;

import android.graphics.Rect;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewfinderInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ViewfinderInfo {
    public final Rect region;
    public final Rect viewport;

    public ViewfinderInfo(Rect region, Rect viewport) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(viewport, "viewport");
        this.region = region;
        this.viewport = viewport;
    }

    public static ViewfinderInfo copy$default(ViewfinderInfo viewfinderInfo, Rect region, Rect viewport, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            region = viewfinderInfo.region;
        }
        if ((i2 & 2) != 0) {
            viewport = viewfinderInfo.viewport;
        }
        viewfinderInfo.getClass();
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(viewport, "viewport");
        return new ViewfinderInfo(region, viewport);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewfinderInfo)) {
            return false;
        }
        ViewfinderInfo viewfinderInfo = (ViewfinderInfo) obj;
        return Intrinsics.areEqual(this.region, viewfinderInfo.region) && Intrinsics.areEqual(this.viewport, viewfinderInfo.viewport);
    }

    public final int hashCode() {
        return this.viewport.hashCode() + (this.region.hashCode() * 31);
    }

    public final String toString() {
        return "ViewfinderInfo(region=" + this.region + ", viewport=" + this.viewport + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
