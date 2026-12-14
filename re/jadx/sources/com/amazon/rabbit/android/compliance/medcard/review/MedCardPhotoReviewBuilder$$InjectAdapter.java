package com.amazon.rabbit.android.compliance.medcard.review;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class MedCardPhotoReviewBuilder$$InjectAdapter extends Binding<MedCardPhotoReviewBuilder> implements Provider<MedCardPhotoReviewBuilder> {
    public MedCardPhotoReviewBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.compliance.medcard.review.MedCardPhotoReviewBuilder", "members/com.amazon.rabbit.android.compliance.medcard.review.MedCardPhotoReviewBuilder", false, MedCardPhotoReviewBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MedCardPhotoReviewBuilder get() {
        return new MedCardPhotoReviewBuilder();
    }
}
