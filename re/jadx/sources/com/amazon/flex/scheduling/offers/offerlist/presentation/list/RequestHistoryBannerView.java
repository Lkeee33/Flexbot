package com.amazon.flex.scheduling.offers.offerlist.presentation.list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.offers.offerlist.presentation.OffersListRecyclerAdapter;
import com.amazon.flex.scheduling.shared.ui.FlexSchedulingModal$$ExternalSyntheticLambda1;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestHistoryBannerView.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/presentation/list/RequestHistoryBannerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "offerListCallbacks", "Lcom/amazon/flex/scheduling/offers/offerlist/presentation/OffersListRecyclerAdapter$OfferListCallbacks;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Lcom/amazon/flex/scheduling/offers/offerlist/presentation/OffersListRecyclerAdapter$OfferListCallbacks;Landroid/util/AttributeSet;)V", "getOfferListCallbacks", "()Lcom/amazon/flex/scheduling/offers/offerlist/presentation/OffersListRecyclerAdapter$OfferListCallbacks;", "containerView", "Landroid/view/View;", "bindData", "", "hasRequestHistory", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequestHistoryBannerView extends LinearLayout {
    public static final int $stable = 8;
    private final View containerView;
    private final OffersListRecyclerAdapter.OfferListCallbacks offerListCallbacks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestHistoryBannerView(Context context, OffersListRecyclerAdapter.OfferListCallbacks offerListCallbacks, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.offerListCallbacks = offerListCallbacks;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.offers_list_offer_history_banner_view, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.containerView = viewInflate;
        ((MeridianCard) viewInflate.findViewById(R.id.offer_history_card)).setOnClickListener(new FlexSchedulingModal$$ExternalSyntheticLambda1(this, 1));
    }

    public /* synthetic */ RequestHistoryBannerView(Context context, OffersListRecyclerAdapter.OfferListCallbacks offerListCallbacks, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, offerListCallbacks, (i2 & 4) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(RequestHistoryBannerView requestHistoryBannerView, View view) {
        OffersListRecyclerAdapter.OfferListCallbacks offerListCallbacks = requestHistoryBannerView.offerListCallbacks;
        if (offerListCallbacks != null) {
            offerListCallbacks.onCurrentRequestsClick();
        }
    }

    public static /* synthetic */ void bindData$default(RequestHistoryBannerView requestHistoryBannerView, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        requestHistoryBannerView.bindData(z2);
    }

    public final void bindData(boolean hasRequestHistory) {
        ((MeridianText) this.containerView.findViewById(R.id.history_text_view)).setText(hasRequestHistory ? getContext().getString(R.string.request_history_banner_message) : getContext().getString(R.string.history_banner_message));
    }

    public final OffersListRecyclerAdapter.OfferListCallbacks getOfferListCallbacks() {
        return this.offerListCallbacks;
    }
}
