package com.amazon.lastmile.mobile.time;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeProviderComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/time/TimeProviderComponent;", "", "provideSystemTimeSource", "Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TimeProviderComponent {

    /* JADX INFO: compiled from: TimeProviderComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static TimeProviderSource provideSystemTimeSource(TimeProviderComponent timeProviderComponent) {
            return TimeProviderComponent.super.provideSystemTimeSource();
        }
    }

    default TimeProviderSource provideSystemTimeSource() {
        return new SystemTimeSource();
    }
}
