package com.amazon.rabbit.android.pod.showphotocaptureftux;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class PhotoCaptureFTUXStopStore$$InjectAdapter extends Binding<PhotoCaptureFTUXStopStore> implements Provider<PhotoCaptureFTUXStopStore> {
    private Binding<Context> context;

    public PhotoCaptureFTUXStopStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXStopStore", "members/com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXStopStore", true, PhotoCaptureFTUXStopStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", PhotoCaptureFTUXStopStore.class, PhotoCaptureFTUXStopStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PhotoCaptureFTUXStopStore get() {
        return new PhotoCaptureFTUXStopStore(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
