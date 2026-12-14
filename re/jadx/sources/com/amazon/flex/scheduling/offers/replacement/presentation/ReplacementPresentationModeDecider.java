package com.amazon.flex.scheduling.offers.replacement.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementPresentationModeDecider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationModeDecider;", "", "<init>", "()V", "decide", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision;", "context", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationContext;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReplacementPresentationModeDecider {
    public static final int $stable = 0;
    public static final ReplacementPresentationModeDecider INSTANCE = new ReplacementPresentationModeDecider();

    private ReplacementPresentationModeDecider() {
    }

    public final ReplacementPresentationDecision decide(ReplacementPresentationContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isGatedOff() || context.isSuppressed()) {
            return ReplacementPresentationDecision.Suppressed.INSTANCE;
        }
        return new ReplacementPresentationDecision.Present((context.isAppInForeground() && (context.isFirstPartyNavForeground() || context.getForceBottomSheet())) ? ReplacementPresentationMode.BOTTOM_SHEET : ReplacementPresentationMode.FULL_SCREEN);
    }
}
