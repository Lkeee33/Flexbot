package com.amazon.rabbit.android.business.businesshours.photoreview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geo.mapsv2.internal.mapbox.LocationFinderButton$$ExternalSyntheticLambda2;
import com.amazon.rabbit.R;
import com.amazon.rabbit.activityhub.rewards.details.RewardsDetailsSummaryView$$ExternalSyntheticLambda4;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHoursPhotoReviewView.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewEvent;", "getDispatcher$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$app_StandaloneDefaultPermProdRelease", "(Lcom/amazon/simplex/EventDispatcher;)V", "imageView", "Landroid/widget/ImageView;", "retakeButton", "Landroid/widget/TextView;", "usePhotoButton", "render", "", "viewState", "Lcom/amazon/rabbit/android/business/businesshours/photoreview/BusinessHoursPhotoReviewViewState;", "render$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusinessHoursPhotoReviewView extends FrameLayout {
    public static final int $stable = 8;
    private EventDispatcher<? super BusinessHoursPhotoReviewEvent> dispatcher;
    private final ImageView imageView;
    private final TextView retakeButton;
    private final TextView usePhotoButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessHoursPhotoReviewView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_business_hours_photo_review, this);
        View viewFindViewById = findViewById(R.id.business_hours_review_imageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.business_hours_review_retake);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.retakeButton = textView;
        View viewFindViewById3 = findViewById(R.id.business_hours_review_use_photo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.usePhotoButton = textView2;
        textView.setOnClickListener(new LocationFinderButton$$ExternalSyntheticLambda2(this, 3));
        textView2.setOnClickListener(new RewardsDetailsSummaryView$$ExternalSyntheticLambda4(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BusinessHoursPhotoReviewView businessHoursPhotoReviewView, View view) {
        EventDispatcher<? super BusinessHoursPhotoReviewEvent> eventDispatcher = businessHoursPhotoReviewView.dispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(BusinessHoursPhotoReviewEvent.RetakeButtonClicked.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(BusinessHoursPhotoReviewView businessHoursPhotoReviewView, View view) {
        EventDispatcher<? super BusinessHoursPhotoReviewEvent> eventDispatcher = businessHoursPhotoReviewView.dispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(BusinessHoursPhotoReviewEvent.UsePhotoButtonClicked.INSTANCE);
        }
    }

    public final EventDispatcher<BusinessHoursPhotoReviewEvent> getDispatcher$app_StandaloneDefaultPermProdRelease() {
        return this.dispatcher;
    }

    public final void render$app_StandaloneDefaultPermProdRelease(BusinessHoursPhotoReviewViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof BusinessHoursPhotoReviewViewState.Loading) {
            this.imageView.setImageBitmap(null);
        } else {
            if (!(viewState instanceof BusinessHoursPhotoReviewViewState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            this.imageView.setImageBitmap(((BusinessHoursPhotoReviewViewState.Success) viewState).getBitmap());
        }
    }

    public final void setDispatcher$app_StandaloneDefaultPermProdRelease(EventDispatcher<? super BusinessHoursPhotoReviewEvent> eventDispatcher) {
        this.dispatcher = eventDispatcher;
    }
}
