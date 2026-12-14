package com.amazon.lastmile.polaroid.models;

import com.amazon.lastmile.mobile.analytics.Event;
import kotlin.Metadata;

/* JADX INFO: compiled from: PolaroidEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class PolaroidEvent$PolaroidDownloadUrl$$serializer$annotationImpl$com_amazon_lastmile_mobile_analytics_Event$0 implements Event {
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
