package com.swmansion.gesturehandler.react.events.eventbuilders;

import com.facebook.react.bridge.WritableMap;
import com.swmansion.gesturehandler.core.GestureHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GestureHandlerEventDataBuilder.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class GestureHandlerEventDataBuilder<T extends GestureHandler> {
    public final int handlerTag;
    public final int numberOfPointers;
    public final int pointerType;
    public final int state;

    public GestureHandlerEventDataBuilder(T handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handlerTag = handler.tag;
        this.state = handler.state;
        this.pointerType = handler.pointerType;
        this.numberOfPointers = handler.numberOfPointers;
    }

    public void buildEventData(WritableMap eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        eventData.putInt("numberOfPointers", this.numberOfPointers);
        eventData.putInt("pointerType", this.pointerType);
    }
}
