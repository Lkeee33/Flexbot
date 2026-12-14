package com.swmansion.rnscreens.gamma.helpers;

import com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventHelpers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class EventHelpersKt {
    public static final Pair<String, HashMap<String, String>> makeEventRegistrationInfo(NamingAwareEventType event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return TuplesKt.to(event.getEventName(), MapsKt__MapsKt.hashMapOf(TuplesKt.to("registrationName", event.getEventRegistrationName())));
    }
}
