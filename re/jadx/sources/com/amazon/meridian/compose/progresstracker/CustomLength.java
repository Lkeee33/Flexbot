package com.amazon.meridian.compose.progresstracker;

import androidx.compose.ui.unit.Dp;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Previews.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/meridian/compose/progresstracker/CustomLength;", "", Length.TOKEN_NAME, "Landroidx/compose/ui/unit/Dp;", "<init>", "(Ljava/lang/String;ILandroidx/compose/ui/unit/Dp;)V", "getLength-lTKBWiU", "()Landroidx/compose/ui/unit/Dp;", StandardDeliveryMetrics.NONE, "Minimum", "ExtraLong", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum CustomLength {
    None(null, 1, null),
    Minimum(Dp.m9503boximpl(Dp.m9505constructorimpl(1))),
    ExtraLong(Dp.m9503boximpl(Dp.m9505constructorimpl(100)));

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final Dp length;

    CustomLength(Dp dp) {
        this.length = dp;
    }

    /* synthetic */ CustomLength(Dp dp, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dp);
    }

    public static EnumEntries<CustomLength> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getLength-lTKBWiU, reason: not valid java name and from getter */
    public final Dp getLength() {
        return this.length;
    }
}
