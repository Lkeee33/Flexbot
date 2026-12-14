package com.amazon.rabbit.android.onroad.startsearchingforbeacons.taskhandler.checkin;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StartSearchingForBeaconsTaskHandlerBuilder$$InjectAdapter extends Binding<StartSearchingForBeaconsTaskHandlerBuilder> implements Provider<StartSearchingForBeaconsTaskHandlerBuilder>, MembersInjector<StartSearchingForBeaconsTaskHandlerBuilder> {
    private Binding<MobileAnalyticsHelper> mobileAnalyticsHelper;

    public StartSearchingForBeaconsTaskHandlerBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.startsearchingforbeacons.taskhandler.checkin.StartSearchingForBeaconsTaskHandlerBuilder", "members/com.amazon.rabbit.android.onroad.startsearchingforbeacons.taskhandler.checkin.StartSearchingForBeaconsTaskHandlerBuilder", false, StartSearchingForBeaconsTaskHandlerBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.mobileAnalyticsHelper = linker.requestBinding("com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper", StartSearchingForBeaconsTaskHandlerBuilder.class, StartSearchingForBeaconsTaskHandlerBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public StartSearchingForBeaconsTaskHandlerBuilder get() {
        StartSearchingForBeaconsTaskHandlerBuilder startSearchingForBeaconsTaskHandlerBuilder = new StartSearchingForBeaconsTaskHandlerBuilder();
        injectMembers(startSearchingForBeaconsTaskHandlerBuilder);
        return startSearchingForBeaconsTaskHandlerBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.mobileAnalyticsHelper);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(StartSearchingForBeaconsTaskHandlerBuilder startSearchingForBeaconsTaskHandlerBuilder) {
        startSearchingForBeaconsTaskHandlerBuilder.mobileAnalyticsHelper = this.mobileAnalyticsHelper.get();
    }
}
