package com.swmansion.rnscreens.gamma.tabs.container;

import kotlin.Metadata;

/* JADX INFO: compiled from: TabsContainer.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/container/TabsContainerInvalidationFlags;", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsContainerInvalidationFlags {
    public boolean isNavigationMenuAppearanceInvalidated;
    public boolean isNavigationMenuStructureInvalidated;
    public boolean isSelectedTabInvalidated;

    public TabsContainerInvalidationFlags() {
        this(0);
    }

    public TabsContainerInvalidationFlags(int i2) {
        this.isSelectedTabInvalidated = false;
        this.isNavigationMenuAppearanceInvalidated = false;
        this.isNavigationMenuStructureInvalidated = false;
    }
}
