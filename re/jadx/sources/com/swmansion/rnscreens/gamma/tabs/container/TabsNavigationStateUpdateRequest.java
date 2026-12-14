package com.swmansion.rnscreens.gamma.tabs.container;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsNavigationState.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TabsNavigationStateUpdateRequest {
    public final TabsActionOrigin actionOrigin;
    public final int baseProvenance;
    public final String selectedScreenKey;

    public TabsNavigationStateUpdateRequest(String selectedScreenKey, int i2, TabsActionOrigin actionOrigin) {
        Intrinsics.checkNotNullParameter(selectedScreenKey, "selectedScreenKey");
        Intrinsics.checkNotNullParameter(actionOrigin, "actionOrigin");
        this.selectedScreenKey = selectedScreenKey;
        this.baseProvenance = i2;
        this.actionOrigin = actionOrigin;
    }

    public static TabsNavigationStateUpdateRequest copy$default(TabsNavigationStateUpdateRequest tabsNavigationStateUpdateRequest, String selectedScreenKey, int i2, TabsActionOrigin actionOrigin, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            selectedScreenKey = tabsNavigationStateUpdateRequest.selectedScreenKey;
        }
        if ((i3 & 2) != 0) {
            i2 = tabsNavigationStateUpdateRequest.baseProvenance;
        }
        if ((i3 & 4) != 0) {
            actionOrigin = tabsNavigationStateUpdateRequest.actionOrigin;
        }
        tabsNavigationStateUpdateRequest.getClass();
        Intrinsics.checkNotNullParameter(selectedScreenKey, "selectedScreenKey");
        Intrinsics.checkNotNullParameter(actionOrigin, "actionOrigin");
        return new TabsNavigationStateUpdateRequest(selectedScreenKey, i2, actionOrigin);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabsNavigationStateUpdateRequest)) {
            return false;
        }
        TabsNavigationStateUpdateRequest tabsNavigationStateUpdateRequest = (TabsNavigationStateUpdateRequest) obj;
        return Intrinsics.areEqual(this.selectedScreenKey, tabsNavigationStateUpdateRequest.selectedScreenKey) && this.baseProvenance == tabsNavigationStateUpdateRequest.baseProvenance && this.actionOrigin == tabsNavigationStateUpdateRequest.actionOrigin;
    }

    public final int hashCode() {
        return this.actionOrigin.hashCode() + F$$ExternalSyntheticOutline0.m(this.baseProvenance, this.selectedScreenKey.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(this.baseProvenance, "TabsNavigationStateUpdateRequest(selectedScreenKey=", this.selectedScreenKey, ", baseProvenance=", ", actionOrigin=");
        sbM.append(this.actionOrigin);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
