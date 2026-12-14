package com.amazon.rabbit.android.compliance.medcard.review;

import android.content.Context;
import android.view.ViewGroup;
import com.amazon.rabbit.brics.ViewBuilder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedCardPhotoReviewBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewView;", "<init>", "()V", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewRouter;", "contract", "Lcom/amazon/rabbit/android/compliance/medcard/review/MedCardPhotoReviewContract;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedCardPhotoReviewBuilder implements ViewBuilder<MedCardPhotoReviewView> {
    @Inject
    public MedCardPhotoReviewBuilder() {
    }

    public final MedCardPhotoReviewRouter build(MedCardPhotoReviewContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        return new MedCardPhotoReviewRouter(new MedCardPhotoReviewInteractor(contract), this);
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public MedCardPhotoReviewView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MedCardPhotoReviewView(context);
    }
}
