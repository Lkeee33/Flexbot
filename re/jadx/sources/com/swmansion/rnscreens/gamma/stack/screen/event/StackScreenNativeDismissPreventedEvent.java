package com.swmansion.rnscreens.gamma.stack.screen.event;

import com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType;
import kotlin.Metadata;

/* JADX INFO: compiled from: StackScreenNativeDismissPreventedEvent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StackScreenNativeDismissPreventedEvent extends StackScreenLifecycleEvent<StackScreenNativeDismissPreventedEvent> {
    public static final Companion Companion = new Companion(0);
    public static final String EVENT_NAME = "topNativeDismissPrevented";
    public static final String EVENT_REGISTRATION_NAME = "onNativeDismissPrevented";

    /* JADX INFO: compiled from: StackScreenNativeDismissPreventedEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/event/StackScreenNativeDismissPreventedEvent$Companion;", "Lcom/swmansion/rnscreens/gamma/common/event/NamingAwareEventType;", "<init>", "()V", "", "EVENT_NAME", "Ljava/lang/String;", "EVENT_REGISTRATION_NAME", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements NamingAwareEventType {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
        public final String getEventName() {
            return StackScreenNativeDismissPreventedEvent.EVENT_NAME;
        }

        @Override // com.swmansion.rnscreens.gamma.common.event.NamingAwareEventType
        public final String getEventRegistrationName() {
            return StackScreenNativeDismissPreventedEvent.EVENT_REGISTRATION_NAME;
        }
    }
}
