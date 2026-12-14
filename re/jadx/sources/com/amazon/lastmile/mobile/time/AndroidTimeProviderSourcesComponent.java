package com.amazon.lastmile.mobile.time;

import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTimeProviderSourcesComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/time/AndroidTimeProviderSourcesComponent;", "", "provideNetworkTimeClockSource", "Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "provideGnssTimeClockSource", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AndroidTimeProviderSourcesComponent {

    /* JADX INFO: compiled from: AndroidTimeProviderSourcesComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static TimeProviderSource provideGnssTimeClockSource(AndroidTimeProviderSourcesComponent androidTimeProviderSourcesComponent) {
            return AndroidTimeProviderSourcesComponent.super.provideGnssTimeClockSource();
        }

        @Deprecated
        public static TimeProviderSource provideNetworkTimeClockSource(AndroidTimeProviderSourcesComponent androidTimeProviderSourcesComponent) {
            return AndroidTimeProviderSourcesComponent.super.provideNetworkTimeClockSource();
        }
    }

    default TimeProviderSource provideGnssTimeClockSource() {
        return new GnssTimeClockSource();
    }

    default TimeProviderSource provideNetworkTimeClockSource() {
        return new NetworkTimeClockSource();
    }
}
