package com.amazon.meridian.compose.icon;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.painter.Painter;
import com.amazon.meridian.compose.tokens.fundamental.MeridianIcon;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianIcon.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/meridian/compose/icon/MeridianIconDetails;", "", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "artboardSize", "Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;)V", "getPainter", "()Landroidx/compose/ui/graphics/painter/Painter;", "getArtboardSize", "()Lcom/amazon/meridian/compose/tokens/fundamental/MeridianIcon$Size;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MeridianIconDetails {
    public static final int $stable = 8;
    private final MeridianIcon.Size artboardSize;
    private final Painter painter;

    public MeridianIconDetails(Painter painter, MeridianIcon.Size artboardSize) {
        Intrinsics.checkNotNullParameter(painter, "painter");
        Intrinsics.checkNotNullParameter(artboardSize, "artboardSize");
        this.painter = painter;
        this.artboardSize = artboardSize;
    }

    public static /* synthetic */ MeridianIconDetails copy$default(MeridianIconDetails meridianIconDetails, Painter painter, MeridianIcon.Size size, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            painter = meridianIconDetails.painter;
        }
        if ((i2 & 2) != 0) {
            size = meridianIconDetails.artboardSize;
        }
        return meridianIconDetails.copy(painter, size);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Painter getPainter() {
        return this.painter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianIcon.Size getArtboardSize() {
        return this.artboardSize;
    }

    public final MeridianIconDetails copy(Painter painter, MeridianIcon.Size artboardSize) {
        Intrinsics.checkNotNullParameter(painter, "painter");
        Intrinsics.checkNotNullParameter(artboardSize, "artboardSize");
        return new MeridianIconDetails(painter, artboardSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeridianIconDetails)) {
            return false;
        }
        MeridianIconDetails meridianIconDetails = (MeridianIconDetails) other;
        return Intrinsics.areEqual(this.painter, meridianIconDetails.painter) && this.artboardSize == meridianIconDetails.artboardSize;
    }

    public final MeridianIcon.Size getArtboardSize() {
        return this.artboardSize;
    }

    public final Painter getPainter() {
        return this.painter;
    }

    public int hashCode() {
        return this.artboardSize.hashCode() + (this.painter.hashCode() * 31);
    }

    public String toString() {
        return "MeridianIconDetails(painter=" + this.painter + ", artboardSize=" + this.artboardSize + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
