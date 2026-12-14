package com.amazon.rabbit.android.presentation.inappreview;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class InAppReviewLifecycleObserver$$InjectAdapter extends Binding<InAppReviewLifecycleObserver> implements Provider<InAppReviewLifecycleObserver> {
    private Binding<InAppReviewManager> inAppReviewManager;

    public InAppReviewLifecycleObserver$$InjectAdapter() {
        super("com.amazon.rabbit.android.presentation.inappreview.InAppReviewLifecycleObserver", "members/com.amazon.rabbit.android.presentation.inappreview.InAppReviewLifecycleObserver", false, InAppReviewLifecycleObserver.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.inAppReviewManager = linker.requestBinding("com.amazon.rabbit.android.presentation.inappreview.InAppReviewManager", InAppReviewLifecycleObserver.class, InAppReviewLifecycleObserver$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public InAppReviewLifecycleObserver get() {
        return new InAppReviewLifecycleObserver(this.inAppReviewManager.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.inAppReviewManager);
    }
}
