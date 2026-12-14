package com.swmansion.rnscreens.gamma.tabs.screen.event;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabsScreenWillDisappearEvent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TabsScreenWillDisappearEvent extends Event<TabsScreenWillDisappearEvent> implements NamingAwareEventType {
    public static final Companion Companion = new Companion(0);
    public static final String EVENT_NAME = "topWillDisappear";
    public static final String EVENT_REGISTRATION_NAME = "onWillDisappear";

    /* JADX INFO: compiled from: TabsScreenWillDisappearEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/event/TabsScreenWillDisappearEvent$Companion;", "Lcom/swmansion/rnscreens/gamma/common/event/NamingAwareEventType;", "<init>", "()V", "", "EVENT_NAME", "Ljava/lang/String;", "EVENT_REGISTRATION_NAME", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements NamingAwareEventType {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
        public final String getEventName() {
            return "topWillDisappear";
        }

        @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
        public final String getEventRegistrationName() {
            return "onWillDisappear";
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return "topWillDisappear";
    }

    @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
    public final String getEventRegistrationName() {
        return "onWillDisappear";
    }
}
