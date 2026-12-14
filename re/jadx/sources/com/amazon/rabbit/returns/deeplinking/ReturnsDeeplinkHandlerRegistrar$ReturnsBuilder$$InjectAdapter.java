package com.amazon.rabbit.returns.deeplinking;

import com.amazon.rabbit.returns.business.interfaces.NewsfeedDeeplinkTargetActivity;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder$$InjectAdapter extends Binding<ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder> implements Provider<ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder> {
    private Binding<NewsfeedDeeplinkTargetActivity> targetActivity;

    public ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.returns.deeplinking.ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder", "members/com.amazon.rabbit.returns.deeplinking.ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder", false, ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.targetActivity = linker.requestBinding("com.amazon.rabbit.returns.business.interfaces.NewsfeedDeeplinkTargetActivity", ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder.class, ReturnsDeeplinkHandlerRegistrar$ReturnsBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder get() {
        return new ReturnsDeeplinkHandlerRegistrar.ReturnsBuilder(this.targetActivity.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.targetActivity);
    }
}
