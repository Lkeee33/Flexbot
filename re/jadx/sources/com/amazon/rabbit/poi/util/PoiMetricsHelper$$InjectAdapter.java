package com.amazon.rabbit.poi.util;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class PoiMetricsHelper$$InjectAdapter extends Binding<PoiMetricsHelper> implements Provider<PoiMetricsHelper> {
    private Binding<IRabbitEventClient> eventClient;

    public PoiMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.poi.util.PoiMetricsHelper", "members/com.amazon.rabbit.poi.util.PoiMetricsHelper", false, PoiMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", PoiMetricsHelper.class, PoiMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PoiMetricsHelper get() {
        return new PoiMetricsHelper(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
