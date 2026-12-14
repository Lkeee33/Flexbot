package com.swmansion.rnscreens.gamma.tabs.appearance;

import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabsAppearanceModel.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TabsAppearance {
    public final ItemStateAppearance disabled;
    public final ItemStateAppearance focused;
    public final ItemStateAppearance normal;
    public final ItemStateAppearance selected;
    public final Integer tabBarBackgroundColor;
    public final Integer tabBarItemActiveIndicatorColor;
    public final Boolean tabBarItemActiveIndicatorEnabled;
    public final Integer tabBarItemBadgeBackgroundColor;
    public final Integer tabBarItemBadgeTextColor;
    public final String tabBarItemLabelVisibilityMode;
    public final Integer tabBarItemRippleColor;
    public final String tabBarItemTitleFontFamily;
    public final String tabBarItemTitleFontStyle;
    public final String tabBarItemTitleFontWeight;
    public final Float tabBarItemTitleLargeLabelFontSize;
    public final Float tabBarItemTitleSmallLabelFontSize;

    public TabsAppearance() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public TabsAppearance(Integer num, Integer num2, String str, ItemStateAppearance itemStateAppearance, ItemStateAppearance itemStateAppearance2, ItemStateAppearance itemStateAppearance3, ItemStateAppearance itemStateAppearance4, Integer num3, Boolean bool, String str2, Float f2, Float f3, String str3, String str4, Integer num4, Integer num5) {
        this.tabBarBackgroundColor = num;
        this.tabBarItemRippleColor = num2;
        this.tabBarItemLabelVisibilityMode = str;
        this.normal = itemStateAppearance;
        this.selected = itemStateAppearance2;
        this.focused = itemStateAppearance3;
        this.disabled = itemStateAppearance4;
        this.tabBarItemActiveIndicatorColor = num3;
        this.tabBarItemActiveIndicatorEnabled = bool;
        this.tabBarItemTitleFontFamily = str2;
        this.tabBarItemTitleSmallLabelFontSize = f2;
        this.tabBarItemTitleLargeLabelFontSize = f3;
        this.tabBarItemTitleFontWeight = str3;
        this.tabBarItemTitleFontStyle = str4;
        this.tabBarItemBadgeBackgroundColor = num4;
        this.tabBarItemBadgeTextColor = num5;
    }

    public static TabsAppearance copy$default(TabsAppearance tabsAppearance, Integer num, Integer num2, String str, ItemStateAppearance itemStateAppearance, ItemStateAppearance itemStateAppearance2, ItemStateAppearance itemStateAppearance3, ItemStateAppearance itemStateAppearance4, Integer num3, Boolean bool, String str2, Float f2, Float f3, String str3, String str4, Integer num4, Integer num5, int i2, Object obj) {
        Integer num6 = (i2 & 1) != 0 ? tabsAppearance.tabBarBackgroundColor : num;
        Integer num7 = (i2 & 2) != 0 ? tabsAppearance.tabBarItemRippleColor : num2;
        String str5 = (i2 & 4) != 0 ? tabsAppearance.tabBarItemLabelVisibilityMode : str;
        ItemStateAppearance itemStateAppearance5 = (i2 & 8) != 0 ? tabsAppearance.normal : itemStateAppearance;
        ItemStateAppearance itemStateAppearance6 = (i2 & 16) != 0 ? tabsAppearance.selected : itemStateAppearance2;
        ItemStateAppearance itemStateAppearance7 = (i2 & 32) != 0 ? tabsAppearance.focused : itemStateAppearance3;
        ItemStateAppearance itemStateAppearance8 = (i2 & 64) != 0 ? tabsAppearance.disabled : itemStateAppearance4;
        Integer num8 = (i2 & 128) != 0 ? tabsAppearance.tabBarItemActiveIndicatorColor : num3;
        Boolean bool2 = (i2 & 256) != 0 ? tabsAppearance.tabBarItemActiveIndicatorEnabled : bool;
        String str6 = (i2 & 512) != 0 ? tabsAppearance.tabBarItemTitleFontFamily : str2;
        Float f4 = (i2 & 1024) != 0 ? tabsAppearance.tabBarItemTitleSmallLabelFontSize : f2;
        Float f5 = (i2 & 2048) != 0 ? tabsAppearance.tabBarItemTitleLargeLabelFontSize : f3;
        String str7 = (i2 & 4096) != 0 ? tabsAppearance.tabBarItemTitleFontWeight : str3;
        String str8 = (i2 & 8192) != 0 ? tabsAppearance.tabBarItemTitleFontStyle : str4;
        Integer num9 = num6;
        Integer num10 = (i2 & 16384) != 0 ? tabsAppearance.tabBarItemBadgeBackgroundColor : num4;
        Integer num11 = (i2 & 32768) != 0 ? tabsAppearance.tabBarItemBadgeTextColor : num5;
        tabsAppearance.getClass();
        return new TabsAppearance(num9, num7, str5, itemStateAppearance5, itemStateAppearance6, itemStateAppearance7, itemStateAppearance8, num8, bool2, str6, f4, f5, str7, str8, num10, num11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabsAppearance)) {
            return false;
        }
        TabsAppearance tabsAppearance = (TabsAppearance) obj;
        return Intrinsics.areEqual(this.tabBarBackgroundColor, tabsAppearance.tabBarBackgroundColor) && Intrinsics.areEqual(this.tabBarItemRippleColor, tabsAppearance.tabBarItemRippleColor) && Intrinsics.areEqual(this.tabBarItemLabelVisibilityMode, tabsAppearance.tabBarItemLabelVisibilityMode) && Intrinsics.areEqual(this.normal, tabsAppearance.normal) && Intrinsics.areEqual(this.selected, tabsAppearance.selected) && Intrinsics.areEqual(this.focused, tabsAppearance.focused) && Intrinsics.areEqual(this.disabled, tabsAppearance.disabled) && Intrinsics.areEqual(this.tabBarItemActiveIndicatorColor, tabsAppearance.tabBarItemActiveIndicatorColor) && Intrinsics.areEqual(this.tabBarItemActiveIndicatorEnabled, tabsAppearance.tabBarItemActiveIndicatorEnabled) && Intrinsics.areEqual(this.tabBarItemTitleFontFamily, tabsAppearance.tabBarItemTitleFontFamily) && Intrinsics.areEqual((Object) this.tabBarItemTitleSmallLabelFontSize, (Object) tabsAppearance.tabBarItemTitleSmallLabelFontSize) && Intrinsics.areEqual((Object) this.tabBarItemTitleLargeLabelFontSize, (Object) tabsAppearance.tabBarItemTitleLargeLabelFontSize) && Intrinsics.areEqual(this.tabBarItemTitleFontWeight, tabsAppearance.tabBarItemTitleFontWeight) && Intrinsics.areEqual(this.tabBarItemTitleFontStyle, tabsAppearance.tabBarItemTitleFontStyle) && Intrinsics.areEqual(this.tabBarItemBadgeBackgroundColor, tabsAppearance.tabBarItemBadgeBackgroundColor) && Intrinsics.areEqual(this.tabBarItemBadgeTextColor, tabsAppearance.tabBarItemBadgeTextColor);
    }

    public final int hashCode() {
        Integer num = this.tabBarBackgroundColor;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.tabBarItemRippleColor;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.tabBarItemLabelVisibilityMode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ItemStateAppearance itemStateAppearance = this.normal;
        int iHashCode4 = (iHashCode3 + (itemStateAppearance == null ? 0 : itemStateAppearance.hashCode())) * 31;
        ItemStateAppearance itemStateAppearance2 = this.selected;
        int iHashCode5 = (iHashCode4 + (itemStateAppearance2 == null ? 0 : itemStateAppearance2.hashCode())) * 31;
        ItemStateAppearance itemStateAppearance3 = this.focused;
        int iHashCode6 = (iHashCode5 + (itemStateAppearance3 == null ? 0 : itemStateAppearance3.hashCode())) * 31;
        ItemStateAppearance itemStateAppearance4 = this.disabled;
        int iHashCode7 = (iHashCode6 + (itemStateAppearance4 == null ? 0 : itemStateAppearance4.hashCode())) * 31;
        Integer num3 = this.tabBarItemActiveIndicatorColor;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.tabBarItemActiveIndicatorEnabled;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.tabBarItemTitleFontFamily;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f2 = this.tabBarItemTitleSmallLabelFontSize;
        int iHashCode11 = (iHashCode10 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.tabBarItemTitleLargeLabelFontSize;
        int iHashCode12 = (iHashCode11 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str3 = this.tabBarItemTitleFontWeight;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tabBarItemTitleFontStyle;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.tabBarItemBadgeBackgroundColor;
        int iHashCode15 = (iHashCode14 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.tabBarItemBadgeTextColor;
        return iHashCode15 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabsAppearance(tabBarBackgroundColor=");
        sb.append(this.tabBarBackgroundColor);
        sb.append(", tabBarItemRippleColor=");
        sb.append(this.tabBarItemRippleColor);
        sb.append(", tabBarItemLabelVisibilityMode=");
        sb.append(this.tabBarItemLabelVisibilityMode);
        sb.append(", normal=");
        sb.append(this.normal);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(", focused=");
        sb.append(this.focused);
        sb.append(", disabled=");
        sb.append(this.disabled);
        sb.append(", tabBarItemActiveIndicatorColor=");
        sb.append(this.tabBarItemActiveIndicatorColor);
        sb.append(", tabBarItemActiveIndicatorEnabled=");
        CLElement$$ExternalSyntheticOutline0.m(this.tabBarItemActiveIndicatorEnabled, ", tabBarItemTitleFontFamily=", this.tabBarItemTitleFontFamily, ", tabBarItemTitleSmallLabelFontSize=", sb);
        sb.append(this.tabBarItemTitleSmallLabelFontSize);
        sb.append(", tabBarItemTitleLargeLabelFontSize=");
        sb.append(this.tabBarItemTitleLargeLabelFontSize);
        sb.append(", tabBarItemTitleFontWeight=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.tabBarItemTitleFontWeight, ", tabBarItemTitleFontStyle=", this.tabBarItemTitleFontStyle, ", tabBarItemBadgeBackgroundColor=");
        sb.append(this.tabBarItemBadgeBackgroundColor);
        sb.append(", tabBarItemBadgeTextColor=");
        sb.append(this.tabBarItemBadgeTextColor);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
