package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.ULong;

/* JADX INFO: compiled from: AndroidColor.android.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"toColorLong", "", "Landroidx/compose/ui/graphics/Color;", "toColorLong-8_81llA", "(J)J", "fromColorLong", "Landroidx/compose/ui/graphics/Color$Companion;", "colorLong", "(Landroidx/compose/ui/graphics/Color$Companion;J)J", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidColor_androidKt {
    public static final long fromColorLong(Color.Companion companion, long j2) {
        long j3 = 63 & j2;
        if (j3 >= 16) {
            j2 = (j2 & (-64)) | (j3 + 1);
        }
        return Color.m6600constructorimpl(ULong.m21696constructorimpl(j2));
    }

    /* JADX INFO: renamed from: toColorLong-8_81llA, reason: not valid java name */
    public static final long m6467toColorLong8_81llA(long j2) {
        long j3 = 63 & j2;
        return Long.compareUnsigned(ULong.m21696constructorimpl(j3), 16L) < 0 ? j2 : ULong.m21696constructorimpl(ULong.m21696constructorimpl(j2 & ULong.m21696constructorimpl(-64L)) | ULong.m21696constructorimpl(ULong.m21696constructorimpl(j3) - 1));
    }
}
