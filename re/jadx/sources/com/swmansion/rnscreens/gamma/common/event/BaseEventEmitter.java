package com.swmansion.rnscreens.gamma.common.event;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseEventEmitter.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class BaseEventEmitter {
    public static final Companion Companion = new Companion(0);
    public static final String TAG = "BaseEventEmitter";
    public final ReactContext reactContext;
    public final EventDispatcher reactEventDispatcher;
    public final int viewTag;

    /* JADX INFO: compiled from: BaseEventEmitter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/gamma/common/event/BaseEventEmitter$Companion;", "", "<init>", "()V", "TAG", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public BaseEventEmitter(ReactContext reactContext, int i2) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.viewTag = i2;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, i2);
        if (eventDispatcherForReactTag == null) {
            throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(i2, "[RNScreens] Nullish event dispatcher for view with tag: ").toString());
        }
        this.reactEventDispatcher = eventDispatcherForReactTag;
    }
}
