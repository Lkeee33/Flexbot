package com.amazon.flex.scheduling.offers.cards.presentation.badges;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferHeaderBadge.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/offers/cards/presentation/badges/OfferHeaderBadge;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OfferHeaderBadge extends ConstraintLayout {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferHeaderBadge(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
