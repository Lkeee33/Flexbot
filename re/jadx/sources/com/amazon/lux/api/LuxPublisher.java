package com.amazon.lux.api;

import com.amazon.lux.api.model.LuxSession;
import com.amazon.lux.api.model.events.LuxEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxPublisher.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\fH$¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J%\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0017R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/amazon/lux/api/LuxPublisher;", "ATTRIBUTES", "", "envelopeCollector", "Lcom/amazon/lux/api/LuxEnvelopeCollector;", "<init>", "(Lcom/amazon/lux/api/LuxEnvelopeCollector;)V", "getEnvelopeCollector", "()Lcom/amazon/lux/api/LuxEnvelopeCollector;", "publish", "", "event", "Lcom/amazon/lux/api/model/events/LuxEvent;", "luxComponent", "Lcom/amazon/lux/api/LuxComponent;", "session", "Lcom/amazon/lux/api/model/LuxSession;", "retrieveAttributeSet", "byEvent", "(Lcom/amazon/lux/api/model/events/LuxEvent;)Ljava/lang/Object;", "runPublish", "doPublish", "attributeSet", "(Lcom/amazon/lux/api/model/events/LuxEvent;Lcom/amazon/lux/api/LuxComponent;Ljava/lang/Object;)V", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LuxPublisher<ATTRIBUTES> {
    private final LuxEnvelopeCollector<ATTRIBUTES> envelopeCollector;

    public LuxPublisher(LuxEnvelopeCollector<ATTRIBUTES> envelopeCollector) {
        Intrinsics.checkNotNullParameter(envelopeCollector, "envelopeCollector");
        this.envelopeCollector = envelopeCollector;
    }

    public abstract void doPublish(LuxEvent event, LuxComponent luxComponent, ATTRIBUTES attributeSet);

    public final LuxEnvelopeCollector<ATTRIBUTES> getEnvelopeCollector() {
        return this.envelopeCollector;
    }

    public final void publish(LuxEvent event, LuxComponent luxComponent, LuxSession session) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(luxComponent, "luxComponent");
        Intrinsics.checkNotNullParameter(session, "session");
        runPublish(event, luxComponent, session);
    }

    public abstract ATTRIBUTES retrieveAttributeSet(LuxEvent byEvent);

    public void runPublish(LuxEvent event, LuxComponent luxComponent, LuxSession session) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(luxComponent, "luxComponent");
        Intrinsics.checkNotNullParameter(session, "session");
        if (Lux.INSTANCE.isEventAllowed$LuxAndroidMobileAnalytics_release(session.getSessionType(), event)) {
            ATTRIBUTES attributesRetrieveAttributeSet = retrieveAttributeSet(event);
            this.envelopeCollector.collect(attributesRetrieveAttributeSet);
            this.envelopeCollector.collectSessionId(session.getSessionId(), attributesRetrieveAttributeSet);
            this.envelopeCollector.collectRootSessionId(session.getRootSessionId(), attributesRetrieveAttributeSet);
            doPublish(event, luxComponent, attributesRetrieveAttributeSet);
        }
    }
}
