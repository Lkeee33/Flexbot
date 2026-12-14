package com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class NoDamagedUpdateBehavior$$InjectAdapter extends Binding<NoDamagedUpdateBehavior> implements Provider<NoDamagedUpdateBehavior> {
    public NoDamagedUpdateBehavior$$InjectAdapter() {
        super("com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors.NoDamagedUpdateBehavior", "members/com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors.NoDamagedUpdateBehavior", true, NoDamagedUpdateBehavior.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NoDamagedUpdateBehavior get() {
        return new NoDamagedUpdateBehavior();
    }
}
