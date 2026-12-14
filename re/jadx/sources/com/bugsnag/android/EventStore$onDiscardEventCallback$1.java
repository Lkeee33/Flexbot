package com.bugsnag.android;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: EventStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bugsnag/android/EventPayload;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class EventStore$onDiscardEventCallback$1 extends Lambda implements Function1<EventPayload, Unit> {
    public static final EventStore$onDiscardEventCallback$1 INSTANCE = new EventStore$onDiscardEventCallback$1();

    public EventStore$onDiscardEventCallback$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(EventPayload eventPayload) {
        return Unit.INSTANCE;
    }
}
