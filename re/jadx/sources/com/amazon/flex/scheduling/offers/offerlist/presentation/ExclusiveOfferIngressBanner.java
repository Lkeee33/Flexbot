package com.amazon.flex.scheduling.offers.offerlist.presentation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.flex.scheduling.data.offer.model.Offer;
import com.amazon.meridian.card.MeridianCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExclusiveOfferIngressBanner.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\b\u0010\u0013\u001a\u00020\fH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016H\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerlist/presentation/ExclusiveOfferIngressBanner;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "exclusiveOffers", "", "Lcom/amazon/flex/scheduling/data/offer/model/Offer;", "loadOffers", "", "offers", "", "setListener", "clickListener", "Landroid/view/View$OnClickListener;", "getOffers", "animateIn", "animateOut", "initLayout", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExclusiveOfferIngressBanner extends LinearLayout {
    private static final long ANIMATION_DURATION = 400;
    private final List<Offer> exclusiveOffers;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExclusiveOfferIngressBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.exclusiveOffers = new ArrayList();
        initLayout();
    }

    public /* synthetic */ ExclusiveOfferIngressBanner(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    private final void animateIn() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", -getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
    }

    private final void animateOut() {
        if (getVisibility() == 8) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", 0.0f, -getHeight());
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.amazon.flex.scheduling.offers.offerlist.presentation.ExclusiveOfferIngressBanner$animateOut$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.setVisibility(8);
            }
        });
    }

    private final View initLayout() {
        return LayoutInflater.from(getContext()).inflate(R.layout.offers_list_exclusive_offer_banner_view, this);
    }

    public final List<Offer> getOffers() {
        return this.exclusiveOffers;
    }

    public final void loadOffers(List<Offer> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        this.exclusiveOffers.clear();
        List<Offer> list = offers;
        this.exclusiveOffers.addAll(list);
        if (list.isEmpty()) {
            animateOut();
        } else {
            animateIn();
        }
    }

    public final void setListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        ((MeridianCard) findViewById(R.id.exclusive_offer_card)).setOnClickListener(clickListener);
    }
}
