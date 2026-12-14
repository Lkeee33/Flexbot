package com.amazon.rabbit.android.compliance.medcard.review;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.rabbit.android.compliance.databinding.ViewDocComplianceMedcardPhotoReviewBinding;
import com.amazon.rabbit.android.geofence.geofencemap.GeofenceMapView$$ExternalSyntheticLambda6;
import com.amazon.simplex.EventDispatcher;
import com.swmansion.rnscreens.CustomSearchView$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedCardPhotoReviewView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewEvent;", "getDispatcher$RabbitDriverDocumentVerification_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverDocumentVerification_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "imageView", "Landroid/widget/ImageView;", "retakeButton", "Landroid/widget/TextView;", "usePhotoButton", "render", "", "viewState", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewViewState;", "render$RabbitDriverDocumentVerification_Android_release", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedCardPhotoReviewView extends FrameLayout {
    public EventDispatcher<? super MedCardPhotoReviewEvent> dispatcher;
    private final ImageView imageView;
    private final TextView retakeButton;
    private final TextView usePhotoButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MedCardPhotoReviewView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewDocComplianceMedcardPhotoReviewBinding viewDocComplianceMedcardPhotoReviewBindingInflate = ViewDocComplianceMedcardPhotoReviewBinding.inflate(LayoutInflater.from(context), this, true);
        ImageView medcardReviewImageView = viewDocComplianceMedcardPhotoReviewBindingInflate.medcardReviewImageView;
        Intrinsics.checkNotNullExpressionValue(medcardReviewImageView, "medcardReviewImageView");
        this.imageView = medcardReviewImageView;
        TextView medcardReviewRetake = viewDocComplianceMedcardPhotoReviewBindingInflate.medcardReviewRetake;
        Intrinsics.checkNotNullExpressionValue(medcardReviewRetake, "medcardReviewRetake");
        this.retakeButton = medcardReviewRetake;
        TextView medcardReviewUse = viewDocComplianceMedcardPhotoReviewBindingInflate.medcardReviewUse;
        Intrinsics.checkNotNullExpressionValue(medcardReviewUse, "medcardReviewUse");
        this.usePhotoButton = medcardReviewUse;
        medcardReviewRetake.setOnClickListener(new GeofenceMapView$$ExternalSyntheticLambda6(this, 2));
        medcardReviewUse.setOnClickListener(new CustomSearchView$$ExternalSyntheticLambda0(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(MedCardPhotoReviewView medCardPhotoReviewView, View view) {
        medCardPhotoReviewView.getDispatcher$RabbitDriverDocumentVerification_Android_release().dispatchEvent(MedCardPhotoReviewEvent.RetakeButtonClicked.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(MedCardPhotoReviewView medCardPhotoReviewView, View view) {
        medCardPhotoReviewView.getDispatcher$RabbitDriverDocumentVerification_Android_release().dispatchEvent(MedCardPhotoReviewEvent.UseButtonClicked.INSTANCE);
    }

    public final EventDispatcher<MedCardPhotoReviewEvent> getDispatcher$RabbitDriverDocumentVerification_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void render$RabbitDriverDocumentVerification_Android_release(MedCardPhotoReviewViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        if (viewState instanceof MedCardPhotoReviewViewState.Loading) {
            this.imageView.setImageBitmap(null);
        } else {
            if (!(viewState instanceof MedCardPhotoReviewViewState.ReviewingImage)) {
                throw new NoWhenBranchMatchedException();
            }
            this.imageView.setImageBitmap(((MedCardPhotoReviewViewState.ReviewingImage) viewState).getBitmap());
        }
    }

    public final void setDispatcher$RabbitDriverDocumentVerification_Android_release(EventDispatcher<? super MedCardPhotoReviewEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
