package com.amazon.rabbit.android.thirdpartylockers.business.gating;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class GuidedNonAmazonLockerDeliveryReasonCodeGate$$InjectAdapter extends Binding<GuidedNonAmazonLockerDeliveryReasonCodeGate> implements Provider<GuidedNonAmazonLockerDeliveryReasonCodeGate> {
    private Binding<WeblabManager> weblabManager;

    public GuidedNonAmazonLockerDeliveryReasonCodeGate$$InjectAdapter() {
        super("com.amazon.rabbit.android.thirdpartylockers.business.gating.GuidedNonAmazonLockerDeliveryReasonCodeGate", "members/com.amazon.rabbit.android.thirdpartylockers.business.gating.GuidedNonAmazonLockerDeliveryReasonCodeGate", false, GuidedNonAmazonLockerDeliveryReasonCodeGate.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.weblabManager = linker.requestBinding("com.amazon.rabbit.android.business.weblabs.WeblabManager", GuidedNonAmazonLockerDeliveryReasonCodeGate.class, GuidedNonAmazonLockerDeliveryReasonCodeGate$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GuidedNonAmazonLockerDeliveryReasonCodeGate get() {
        return new GuidedNonAmazonLockerDeliveryReasonCodeGate(this.weblabManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.weblabManager);
    }
}
