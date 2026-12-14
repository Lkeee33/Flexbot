package com.swmansion.rnscreens.gamma.stack.screen.event;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackScreenLifecycleEvent.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class StackScreenLifecycleEvent<T extends Event<T>> extends Event<T> implements NamingAwareEventType {
    public final String name;
    public final String registrationName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackScreenLifecycleEvent(int i2, int i3, String name, String registrationName) {
        super(i2, i3);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(registrationName, "registrationName");
        this.name = name;
        this.registrationName = registrationName;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return this.name;
    }

    @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
    public final String getEventRegistrationName() {
        return this.registrationName;
    }
}
