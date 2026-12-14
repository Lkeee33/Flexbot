package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class NavigationBarMenuBuilder {
    public final MenuBuilder menuBuilder;
    public int contentItemCount = 0;
    public int visibleContentItemCount = 0;
    public int visibleMainItemCount = 0;
    public final ArrayList items = new ArrayList();

    public NavigationBarMenuBuilder(MenuBuilder menuBuilder) {
        this.menuBuilder = menuBuilder;
        refreshItems();
    }

    @NonNull
    public final MenuItem getItemAt(int i2) {
        return (MenuItem) this.items.get(i2);
    }

    public final void refreshItems() {
        ArrayList arrayList = this.items;
        arrayList.clear();
        this.contentItemCount = 0;
        this.visibleContentItemCount = 0;
        this.visibleMainItemCount = 0;
        int i2 = 0;
        while (true) {
            MenuBuilder menuBuilder = this.menuBuilder;
            if (i2 >= menuBuilder.size()) {
                break;
            }
            MenuItem item = menuBuilder.getItem(i2);
            if (item.hasSubMenu()) {
                if (!arrayList.isEmpty() && !(Transition$$ExternalSyntheticLambda3.m(1, arrayList) instanceof DividerMenuItem) && item.isVisible()) {
                    arrayList.add(new DividerMenuItem());
                }
                arrayList.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i3 = 0; i3 < subMenu.size(); i3++) {
                    MenuItem item2 = subMenu.getItem(i3);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    arrayList.add(item2);
                    this.contentItemCount++;
                    if (item2.isVisible()) {
                        this.visibleContentItemCount++;
                    }
                }
                arrayList.add(new DividerMenuItem());
            } else {
                arrayList.add(item);
                this.contentItemCount++;
                if (item.isVisible()) {
                    this.visibleContentItemCount++;
                    this.visibleMainItemCount++;
                }
            }
            i2++;
        }
        if (arrayList.isEmpty() || !(Transition$$ExternalSyntheticLambda3.m(1, arrayList) instanceof DividerMenuItem)) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }
}
