package com.swmansion.rnscreens;

import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerEventsBoxNoneImpl.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/PointerEventsBoxNoneImpl;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PointerEventsBoxNoneImpl implements ReactPointerEventsView {
    public final PointerEvents pointerEvents = PointerEvents.BOX_NONE;

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public final PointerEvents getPointerEvents() {
        return this.pointerEvents;
    }
}
