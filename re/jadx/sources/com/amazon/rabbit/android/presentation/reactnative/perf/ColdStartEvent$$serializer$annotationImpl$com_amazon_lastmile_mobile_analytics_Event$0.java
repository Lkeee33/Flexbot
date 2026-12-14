package com.amazon.rabbit.android.presentation.reactnative.perf;

import com.amazon.lastmile.mobile.analytics.Event;
import kotlin.Metadata;

/* JADX INFO: compiled from: StartupAnalyticsEvents.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class ColdStartEvent$$serializer$annotationImpl$com_amazon_lastmile_mobile_analytics_Event$0 implements Event {
    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        return Event.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        return obj instanceof Event;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.amazon.lastmile.mobile.analytics.Event()";
    }
}
