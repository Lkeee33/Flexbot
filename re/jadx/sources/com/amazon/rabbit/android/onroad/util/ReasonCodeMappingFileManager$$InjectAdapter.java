package com.amazon.rabbit.android.onroad.util;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ReasonCodeMappingFileManager$$InjectAdapter extends Binding<ReasonCodeMappingFileManager> implements Provider<ReasonCodeMappingFileManager> {
    private Binding<Context> context;

    public ReasonCodeMappingFileManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.util.ReasonCodeMappingFileManager", "members/com.amazon.rabbit.android.onroad.util.ReasonCodeMappingFileManager", false, ReasonCodeMappingFileManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", ReasonCodeMappingFileManager.class, ReasonCodeMappingFileManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReasonCodeMappingFileManager get() {
        return new ReasonCodeMappingFileManager(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
