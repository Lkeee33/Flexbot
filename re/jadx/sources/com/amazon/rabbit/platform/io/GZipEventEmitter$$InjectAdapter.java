package com.amazon.rabbit.platform.io;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class GZipEventEmitter$$InjectAdapter extends Binding<GZipEventEmitter> implements Provider<GZipEventEmitter> {
    private Binding<IRabbitEventClient> eventClient;

    public GZipEventEmitter$$InjectAdapter() {
        super("com.amazon.rabbit.platform.io.GZipEventEmitter", "members/com.amazon.rabbit.platform.io.GZipEventEmitter", false, GZipEventEmitter.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", GZipEventEmitter.class, GZipEventEmitter$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GZipEventEmitter get() {
        return new GZipEventEmitter(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
