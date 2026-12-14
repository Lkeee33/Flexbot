package com.swmansion.rnscreens.gamma.tabs.container;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsNavigationState.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TabsNavigationState {
    public static final Companion Companion = new Companion(0);
    private static final TabsNavigationState EMPTY = new TabsNavigationState("", Integer.MIN_VALUE);
    public final int provenance;
    public final String selectedScreenKey;

    /* JADX INFO: compiled from: TabsNavigationState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/container/TabsNavigationState$Companion;", "", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public TabsNavigationState(String selectedScreenKey, int i2) {
        Intrinsics.checkNotNullParameter(selectedScreenKey, "selectedScreenKey");
        this.selectedScreenKey = selectedScreenKey;
        this.provenance = i2;
    }

    public static TabsNavigationState copy$default(TabsNavigationState tabsNavigationState, String selectedScreenKey, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            selectedScreenKey = tabsNavigationState.selectedScreenKey;
        }
        if ((i3 & 2) != 0) {
            i2 = tabsNavigationState.provenance;
        }
        tabsNavigationState.getClass();
        Intrinsics.checkNotNullParameter(selectedScreenKey, "selectedScreenKey");
        return new TabsNavigationState(selectedScreenKey, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabsNavigationState)) {
            return false;
        }
        TabsNavigationState tabsNavigationState = (TabsNavigationState) obj;
        return Intrinsics.areEqual(this.selectedScreenKey, tabsNavigationState.selectedScreenKey) && this.provenance == tabsNavigationState.provenance;
    }

    public final int hashCode() {
        return Integer.hashCode(this.provenance) + (this.selectedScreenKey.hashCode() * 31);
    }

    public final boolean isEmpty$react_native_screens_release() {
        return this == EMPTY;
    }

    public final String toString() {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.provenance, "TabsNavigationState(selectedScreenKey=", this.selectedScreenKey, ", provenance=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
