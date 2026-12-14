package com.swmansion.rnscreens.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import kotlin.Metadata;

/* JADX INFO: compiled from: SheetDetentChangedEvent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SheetDetentChangedEvent extends Event<SheetDetentChangedEvent> {
    public static final Companion Companion = new Companion(0);
    public static final String EVENT_NAME = "topSheetDetentChanged";
    public final int index;
    public final boolean isStable;

    /* JADX INFO: compiled from: SheetDetentChangedEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/events/SheetDetentChangedEvent$Companion;", "", "<init>", "()V", "EVENT_NAME", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SheetDetentChangedEvent(int i2, int i3, int i4, boolean z2) {
        super(i2, i3);
        this.index = i4;
        this.isStable = z2;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("index", this.index);
        writableMapCreateMap.putBoolean("isStable", this.isStable);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public final String getEventName() {
        return EVENT_NAME;
    }
}
