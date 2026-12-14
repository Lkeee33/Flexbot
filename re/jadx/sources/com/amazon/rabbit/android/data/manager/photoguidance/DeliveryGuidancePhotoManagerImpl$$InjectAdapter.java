package com.amazon.rabbit.android.data.manager.photoguidance;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DeliveryGuidancePhotoManagerImpl$$InjectAdapter extends Binding<DeliveryGuidancePhotoManagerImpl> implements Provider<DeliveryGuidancePhotoManagerImpl> {
    public DeliveryGuidancePhotoManagerImpl$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManagerImpl", "members/com.amazon.rabbit.android.data.manager.photoguidance.DeliveryGuidancePhotoManagerImpl", false, DeliveryGuidancePhotoManagerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryGuidancePhotoManagerImpl get() {
        return new DeliveryGuidancePhotoManagerImpl();
    }
}
