package com.amazon.lux.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxEnvelopeCollector.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\b¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lux/api/LuxEnvelopeCollector;", "ATTRIBUTE_SET", "Lcom/amazon/lux/api/LuxCollector;", "collectSessionId", "", "sessionId", "", "attributeSet", "(Ljava/lang/String;Ljava/lang/Object;)V", "collectRootSessionId", "rootSessionId", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxEnvelopeCollector<ATTRIBUTE_SET> extends LuxCollector<ATTRIBUTE_SET> {

    /* JADX INFO: compiled from: LuxEnvelopeCollector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <ATTRIBUTE_SET> void collectRootSessionId(LuxEnvelopeCollector<ATTRIBUTE_SET> luxEnvelopeCollector, String rootSessionId, ATTRIBUTE_SET attribute_set) {
            Intrinsics.checkNotNullParameter(rootSessionId, "rootSessionId");
            LuxEnvelopeCollector.super.collectRootSessionId(rootSessionId, attribute_set);
        }
    }

    default void collectRootSessionId(String rootSessionId, ATTRIBUTE_SET attributeSet) {
        Intrinsics.checkNotNullParameter(rootSessionId, "rootSessionId");
    }

    void collectSessionId(String sessionId, ATTRIBUTE_SET attributeSet);
}
