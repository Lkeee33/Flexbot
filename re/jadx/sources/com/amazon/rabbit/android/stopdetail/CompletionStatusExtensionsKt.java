package com.amazon.rabbit.android.stopdetail;

import androidx.annotation.DrawableRes;
import com.amazon.rabbit.lasthundredyards.models.SubstopState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompletionStatusExtensions.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"badgeDrawableRes", "", "Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "getBadgeDrawableRes", "(Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;)I", "LastHundredYardsStopDetailAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CompletionStatusExtensionsKt {

    /* JADX INFO: compiled from: CompletionStatusExtensions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubstopState.values().length];
            try {
                iArr[SubstopState.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubstopState.REATTEMPTABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubstopState.SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubstopState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @DrawableRes
    public static final int getBadgeDrawableRes(SubstopState substopState) {
        Intrinsics.checkNotNullParameter(substopState, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[substopState.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return 0;
        }
        if (i2 == 3) {
            return R.drawable.badge_check;
        }
        if (i2 == 4) {
            return R.drawable.badge_x;
        }
        throw new NoWhenBranchMatchedException();
    }
}
