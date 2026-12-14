package com.amazon.rabbit.blackbox.impl.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class BlackboxTestingMetricsHelper$$InjectAdapter extends Binding<BlackboxTestingMetricsHelper> implements Provider<BlackboxTestingMetricsHelper> {
    private Binding<IRabbitEventClient> eventClient;

    public BlackboxTestingMetricsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.blackbox.impl.metrics.BlackboxTestingMetricsHelper", "members/com.amazon.rabbit.blackbox.impl.metrics.BlackboxTestingMetricsHelper", true, BlackboxTestingMetricsHelper.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eventClient = linker.requestBinding("com.amazon.rabbit.android.metrics.IRabbitEventClient", BlackboxTestingMetricsHelper.class, BlackboxTestingMetricsHelper$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BlackboxTestingMetricsHelper get() {
        return new BlackboxTestingMetricsHelper(this.eventClient.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eventClient);
    }
}
