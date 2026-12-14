package com.amazon.flex.scheduling.offers.cards.presentation.badges;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestedBadge.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/offers/cards/presentation/badges/RequestedBadge;", "Lcom/amazon/flex/scheduling/offers/cards/presentation/badges/OfferHeaderBadge;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequestedBadge extends OfferHeaderBadge {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestedBadge(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.offer_badge_status_view, this);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.status_badge_icon);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(context.getDrawable(R.drawable.requested_offer_icon));
            appCompatImageView.setPadding(context.getResources().getDimensionPixelSize(R.dimen.meridianSpacingXsmall), 0, 0, 0);
            appCompatImageView.setVisibility(0);
        }
    }
}
