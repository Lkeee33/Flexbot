package com.amazon.feedback.utils.persistence;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class DeliveryInstructionFeedbackStore$$InjectAdapter extends Binding<DeliveryInstructionFeedbackStore> implements Provider<DeliveryInstructionFeedbackStore> {
    private Binding<Context> context;

    public DeliveryInstructionFeedbackStore$$InjectAdapter() {
        super("com.amazon.feedback.utils.persistence.DeliveryInstructionFeedbackStore", "members/com.amazon.feedback.utils.persistence.DeliveryInstructionFeedbackStore", true, DeliveryInstructionFeedbackStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", DeliveryInstructionFeedbackStore.class, DeliveryInstructionFeedbackStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public DeliveryInstructionFeedbackStore get() {
        return new DeliveryInstructionFeedbackStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
