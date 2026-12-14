package com.amazon.rabbit.android.reporting;

import com.amazon.lastmile.error.reporting.api.ReportingService;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class MapsReportingAdapter$$InjectAdapter extends Binding<MapsReportingAdapter> implements Provider<MapsReportingAdapter> {
    private Binding<ReportingService> reportingService;

    public MapsReportingAdapter$$InjectAdapter() {
        super("com.amazon.rabbit.android.reporting.MapsReportingAdapter", "members/com.amazon.rabbit.android.reporting.MapsReportingAdapter", false, MapsReportingAdapter.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.reportingService = linker.requestBinding("com.amazon.lastmile.error.reporting.api.ReportingService", MapsReportingAdapter.class, MapsReportingAdapter$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MapsReportingAdapter get() {
        return new MapsReportingAdapter(this.reportingService.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.reportingService);
    }
}
