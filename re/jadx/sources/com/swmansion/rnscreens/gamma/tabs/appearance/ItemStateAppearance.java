package com.swmansion.rnscreens.gamma.tabs.appearance;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsAppearanceModel.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/ItemStateAppearance;", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ItemStateAppearance {
    public final Integer tabBarItemIconColor;
    public final Integer tabBarItemTitleFontColor;

    public ItemStateAppearance() {
        this(null, null);
    }

    public ItemStateAppearance(Integer num, Integer num2) {
        this.tabBarItemIconColor = num;
        this.tabBarItemTitleFontColor = num2;
    }

    public static ItemStateAppearance copy$default(ItemStateAppearance itemStateAppearance, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = itemStateAppearance.tabBarItemIconColor;
        }
        if ((i2 & 2) != 0) {
            num2 = itemStateAppearance.tabBarItemTitleFontColor;
        }
        itemStateAppearance.getClass();
        return new ItemStateAppearance(num, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemStateAppearance)) {
            return false;
        }
        ItemStateAppearance itemStateAppearance = (ItemStateAppearance) obj;
        return Intrinsics.areEqual(this.tabBarItemIconColor, itemStateAppearance.tabBarItemIconColor) && Intrinsics.areEqual(this.tabBarItemTitleFontColor, itemStateAppearance.tabBarItemTitleFontColor);
    }

    public final int hashCode() {
        Integer num = this.tabBarItemIconColor;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.tabBarItemTitleFontColor;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ItemStateAppearance(tabBarItemIconColor=" + this.tabBarItemIconColor + ", tabBarItemTitleFontColor=" + this.tabBarItemTitleFontColor + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
