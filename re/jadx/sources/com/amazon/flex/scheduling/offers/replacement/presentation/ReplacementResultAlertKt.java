package com.amazon.flex.scheduling.offers.replacement.presentation;

import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.offers.replacement.mvi.ReplacementNavigationEvent;
import com.amazon.flex.scheduling.ui.alerts.InAppAlertType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementResultAlert.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toResultAlert", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementResultAlert;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ResultAlertKind;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReplacementResultAlertKt {

    /* JADX INFO: compiled from: ReplacementResultAlert.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReplacementNavigationEvent.ResultAlertKind.values().length];
            try {
                iArr[ReplacementNavigationEvent.ResultAlertKind.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReplacementNavigationEvent.ResultAlertKind.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReplacementNavigationEvent.ResultAlertKind.FAILURE_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReplacementNavigationEvent.ResultAlertKind.NO_CHANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ReplacementResultAlert toResultAlert(ReplacementNavigationEvent.ResultAlertKind resultAlertKind) {
        Intrinsics.checkNotNullParameter(resultAlertKind, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[resultAlertKind.ordinal()];
        if (i2 == 1) {
            return new ReplacementResultAlert(R.string.offer_block_updated, InAppAlertType.SUCCESS);
        }
        if (i2 == 2) {
            return new ReplacementResultAlert(R.string.offer_add_stop_failed, InAppAlertType.ERROR);
        }
        if (i2 == 3) {
            return new ReplacementResultAlert(R.string.offer_generic_problem, InAppAlertType.ERROR);
        }
        if (i2 == 4) {
            return new ReplacementResultAlert(R.string.offer_no_change_to_current_block, InAppAlertType.THEME);
        }
        throw new NoWhenBranchMatchedException();
    }
}
