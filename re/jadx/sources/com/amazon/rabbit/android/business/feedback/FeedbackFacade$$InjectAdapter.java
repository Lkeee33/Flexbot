package com.amazon.rabbit.android.business.feedback;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class FeedbackFacade$$InjectAdapter extends Binding<FeedbackFacade> implements Provider<FeedbackFacade> {
    private Binding<Executor> threadPool;

    public FeedbackFacade$$InjectAdapter() {
        super("com.amazon.rabbit.android.business.feedback.FeedbackFacade", "members/com.amazon.rabbit.android.business.feedback.FeedbackFacade", true, FeedbackFacade.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.threadPool = linker.requestBinding("java.util.concurrent.Executor", FeedbackFacade.class, FeedbackFacade$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FeedbackFacade get() {
        return new FeedbackFacade(this.threadPool.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.threadPool);
    }
}
