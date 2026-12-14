package com.amazon.rabbit.android.business.businesshours.photoreview;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class BusinessHoursPhotoReviewBuilder$$InjectAdapter extends Binding<BusinessHoursPhotoReviewBuilder> implements Provider<BusinessHoursPhotoReviewBuilder> {
    public BusinessHoursPhotoReviewBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.businesshours.photoreview.BusinessHoursPhotoReviewBuilder", "members/com.amazon.rabbit.android.business.businesshours.photoreview.BusinessHoursPhotoReviewBuilder", false, BusinessHoursPhotoReviewBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BusinessHoursPhotoReviewBuilder get() {
        return new BusinessHoursPhotoReviewBuilder();
    }
}
