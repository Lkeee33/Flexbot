package com.swmansion.rnscreens.gamma.tabs.container;

import android.view.Menu;
import android.view.MenuItem;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuHelpers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MenuHelpersKt {
    public static final int fragmentIndexForMenuItemId(int i2) {
        if (i2 >= 1) {
            return i2 - 1;
        }
        throw new IllegalStateException("[RNScreens] MenuItem id must not be less than 1");
    }

    public static final MenuItem getOrCreateMenuItemForFragmentAt(Menu menu, int i2, TabsScreen tabsScreen) {
        Intrinsics.checkNotNullParameter(menu, "<this>");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        MenuItem menuItemFindItem = menu.findItem(menuItemIdForFragmentAtIndex(i2));
        if (menuItemFindItem != null) {
            return menuItemFindItem;
        }
        MenuItem menuItemAdd = menu.add(0, menuItemIdForFragmentAtIndex(i2), 0, tabsScreen.getTabTitle());
        Intrinsics.checkNotNullExpressionValue(menuItemAdd, "add(...)");
        return menuItemAdd;
    }

    public static final int menuItemIdForFragmentAtIndex(int i2) {
        return i2 + 1;
    }
}
