package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.nocertifyissues;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NoCertifyIssuesBuilder$$InjectAdapter extends Binding<NoCertifyIssuesBuilder> implements Provider<NoCertifyIssuesBuilder>, MembersInjector<NoCertifyIssuesBuilder> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public NoCertifyIssuesBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.dvic.presentation.certifyrepairs.nocertifyissues.NoCertifyIssuesBuilder", "members/com.amazon.rabbit.android.dvic.presentation.certifyrepairs.nocertifyissues.NoCertifyIssuesBuilder", false, NoCertifyIssuesBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", NoCertifyIssuesBuilder.class, NoCertifyIssuesBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NoCertifyIssuesBuilder get() {
        NoCertifyIssuesBuilder noCertifyIssuesBuilder = new NoCertifyIssuesBuilder();
        injectMembers(noCertifyIssuesBuilder);
        return noCertifyIssuesBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.mobileAnalyticsHelper);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(NoCertifyIssuesBuilder noCertifyIssuesBuilder) {
        noCertifyIssuesBuilder.mobileAnalyticsHelper = this.mobileAnalyticsHelper.get();
    }
}
