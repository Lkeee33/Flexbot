package com.swmansion.rnscreens.gamma.tabs.screen;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.rnscreens.gamma.common.FragmentProviding;
import com.swmansion.rnscreens.gamma.helpers.SystemDrawableKt;
import com.swmansion.rnscreens.gamma.tabs.appearance.TabsAppearance;
import com.swmansion.rnscreens.utils.RNSLog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: TabsScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QJ\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u00020\t8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R/\u0010\u001d\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R/\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R/\u0010(\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R/\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R/\u00100\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R/\u00104\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u001a\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R/\u00108\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u001a\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u0010\u0017R/\u0010?\u001a\u0004\u0018\u0001092\b\u0010\u0018\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010\u001a\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R/\u0010C\u001a\u0004\u0018\u0001092\b\u0010\u0018\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u001a\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010F\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR\"\u0010N\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010F\u001a\u0004\bO\u0010H\"\u0004\bP\u0010J¨\u0006R"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "Landroid/view/ViewGroup;", "Lcom/swmansion/rnscreens/gamma/common/FragmentProviding;", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenDelegate;", "delegate", "", "setTabsScreenDelegate$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenDelegate;)V", "setTabsScreenDelegate", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;", "eventEmitter", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;", "getEventEmitter$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;", "setEventEmitter$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;)V", "", "value", "screenKey", "Ljava/lang/String;", "getScreenKey", "()Ljava/lang/String;", "setScreenKey", "(Ljava/lang/String;)V", "<set-?>", "tabTitle$delegate", "Lkotlin/properties/ReadWriteProperty;", "getTabTitle", "setTabTitle", "tabTitle", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "appearance$delegate", "getAppearance$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "setAppearance$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;)V", "appearance", "badgeValue$delegate", "getBadgeValue", "setBadgeValue", "badgeValue", "tabBarItemTestID$delegate", "getTabBarItemTestID", "setTabBarItemTestID", "tabBarItemTestID", "tabBarItemAccessibilityLabel$delegate", "getTabBarItemAccessibilityLabel", "setTabBarItemAccessibilityLabel", "tabBarItemAccessibilityLabel", "drawableIconResourceName$delegate", "getDrawableIconResourceName", "setDrawableIconResourceName", "drawableIconResourceName", "selectedDrawableIconResourceName$delegate", "getSelectedDrawableIconResourceName", "setSelectedDrawableIconResourceName", "selectedDrawableIconResourceName", "Landroid/graphics/drawable/Drawable;", "icon$delegate", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", ExtendedNewsfeedRow.ICON, "selectedIcon$delegate", "getSelectedIcon", "setSelectedIcon", "selectedIcon", "", "shouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "Z", "getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "()Z", "setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "(Z)V", "shouldUseRepeatedTabSelectionPopToRootSpecialEffect", "getShouldUseRepeatedTabSelectionPopToRootSpecialEffect", "setShouldUseRepeatedTabSelectionPopToRootSpecialEffect", "preventNativeSelection", "getPreventNativeSelection", "setPreventNativeSelection", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreen extends ViewGroup implements FragmentProviding {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "appearance", "getAppearance$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "tabBarItemTestID", "getTabBarItemTestID()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "drawableIconResourceName", "getDrawableIconResourceName()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "selectedDrawableIconResourceName", "getSelectedDrawableIconResourceName()Ljava/lang/String;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, ExtendedNewsfeedRow.ICON, "getIcon()Landroid/graphics/drawable/Drawable;", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(TabsScreen.class, "selectedIcon", "getSelectedIcon()Landroid/graphics/drawable/Drawable;", 0)};
    public static final String TAG = "TabsScreen";
    public final TabsScreen$special$$inlined$observable$2 appearance$delegate;
    public final TabsScreen$special$$inlined$observable$3 badgeValue$delegate;
    public final TabsScreen$special$$inlined$observable$6 drawableIconResourceName$delegate;
    public TabsScreenEventEmitter eventEmitter;
    public final TabsScreen$special$$inlined$observable$8 icon$delegate;
    public boolean preventNativeSelection;
    public final ThemedReactContext reactContext;
    public String screenKey;
    public final TabsScreen$special$$inlined$observable$7 selectedDrawableIconResourceName$delegate;
    public final TabsScreen$special$$inlined$observable$9 selectedIcon$delegate;
    public boolean shouldUseRepeatedTabSelectionPopToRootSpecialEffect;
    public boolean shouldUseRepeatedTabSelectionScrollToTopSpecialEffect;
    public final TabsScreen$special$$inlined$observable$5 tabBarItemAccessibilityLabel$delegate;
    public final TabsScreen$special$$inlined$observable$4 tabBarItemTestID$delegate;
    public final TabsScreen$special$$inlined$observable$1 tabTitle$delegate;
    public WeakReference<TabsScreenDelegate> tabsScreenDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$8] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$9] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$2] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$3] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$4] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$5] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$6] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$7] */
    public TabsScreen(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.tabsScreenDelegate = new WeakReference<>(null);
        Delegates delegates = Delegates.INSTANCE;
        this.tabTitle$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$1
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, str, str2);
            }
        };
        this.appearance$delegate = new ObservableProperty<TabsAppearance>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$2
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, TabsAppearance tabsAppearance, TabsAppearance tabsAppearance2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (Intrinsics.areEqual(tabsAppearance, tabsAppearance2)) {
                    return;
                }
                TabsScreen tabsScreen = this.this$0;
                TabsScreenDelegate tabsScreenDelegate = (TabsScreenDelegate) tabsScreen.tabsScreenDelegate.get();
                if (tabsScreenDelegate != null) {
                    tabsScreenDelegate.onAppearanceChanged(tabsScreen);
                }
            }
        };
        this.badgeValue$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$3
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, str, str2);
            }
        };
        this.tabBarItemTestID$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$4
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, str, str2);
            }
        };
        this.tabBarItemAccessibilityLabel$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$5
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, str, str2);
            }
        };
        this.drawableIconResourceName$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$6
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                String str3 = str2;
                if (Intrinsics.areEqual(str3, str)) {
                    return;
                }
                TabsScreen tabsScreen = this.this$0;
                tabsScreen.setIcon(SystemDrawableKt.getSystemDrawableResource(tabsScreen.reactContext, str3));
            }
        };
        this.selectedDrawableIconResourceName$delegate = new ObservableProperty<String>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$7
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                String str3 = str2;
                if (Intrinsics.areEqual(str3, str)) {
                    return;
                }
                TabsScreen tabsScreen = this.this$0;
                tabsScreen.setSelectedIcon(SystemDrawableKt.getSystemDrawableResource(tabsScreen.reactContext, str3));
            }
        };
        this.icon$delegate = new ObservableProperty<Drawable>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$8
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Drawable drawable, Drawable drawable2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, drawable, drawable2);
            }
        };
        this.selectedIcon$delegate = new ObservableProperty<Drawable>() { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$9
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Drawable drawable, Drawable drawable2) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this.this$0;
                TabsScreen.access$updateMenuItemAttributesIfNeeded(tabsScreen, drawable, drawable2);
            }
        };
        this.shouldUseRepeatedTabSelectionScrollToTopSpecialEffect = true;
        this.shouldUseRepeatedTabSelectionPopToRootSpecialEffect = true;
    }

    public static final void access$updateMenuItemAttributesIfNeeded(TabsScreen tabsScreen, Object obj, Object obj2) {
        TabsScreenDelegate tabsScreenDelegate;
        tabsScreen.getClass();
        if (Intrinsics.areEqual(obj2, obj) || (tabsScreenDelegate = tabsScreen.tabsScreenDelegate.get()) == null) {
            return;
        }
        tabsScreenDelegate.onMenuItemAttributesChange(tabsScreen);
    }

    public final TabsAppearance getAppearance$react_native_screens_release() {
        return getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.swmansion.rnscreens.gamma.common.FragmentProviding
    public final Fragment getAssociatedFragment() {
        TabsScreenDelegate tabsScreenDelegate = this.tabsScreenDelegate.get();
        if (tabsScreenDelegate != null) {
            return tabsScreenDelegate.getFragmentForTabsScreen(this);
        }
        return null;
    }

    public final String getBadgeValue() {
        return getValue(this, $$delegatedProperties[2]);
    }

    public final Drawable getIcon() {
        return getValue(this, $$delegatedProperties[7]);
    }

    public final Drawable getSelectedIcon() {
        return getValue(this, $$delegatedProperties[8]);
    }

    public final String getTabBarItemAccessibilityLabel() {
        return getValue(this, $$delegatedProperties[4]);
    }

    public final String getTabBarItemTestID() {
        return getValue(this, $$delegatedProperties[3]);
    }

    public final String getTabTitle() {
        return getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        RNSLog rNSLog = RNSLog.INSTANCE;
        String str = "TabsScreen [" + getId() + "] attached to window";
        rNSLog.getClass();
        RNSLog.d(TAG, str);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    public final void setAppearance$react_native_screens_release(TabsAppearance tabsAppearance) {
        setValue(this, $$delegatedProperties[1], tabsAppearance);
    }

    public final void setBadgeValue(String str) {
        setValue(this, $$delegatedProperties[2], str);
    }

    public final void setDrawableIconResourceName(String str) {
        setValue(this, $$delegatedProperties[5], str);
    }

    public final void setEventEmitter$react_native_screens_release(TabsScreenEventEmitter tabsScreenEventEmitter) {
        Intrinsics.checkNotNullParameter(tabsScreenEventEmitter, "<set-?>");
        this.eventEmitter = tabsScreenEventEmitter;
    }

    public final void setIcon(Drawable drawable) {
        setValue(this, $$delegatedProperties[7], drawable);
    }

    public final void setPreventNativeSelection(boolean z2) {
        this.preventNativeSelection = z2;
    }

    public final void setScreenKey(String str) {
        if (str != null && StringsKt__StringsKt.isBlank(str)) {
            str = null;
        }
        this.screenKey = str;
    }

    public final void setSelectedDrawableIconResourceName(String str) {
        setValue(this, $$delegatedProperties[6], str);
    }

    public final void setSelectedIcon(Drawable drawable) {
        setValue(this, $$delegatedProperties[8], drawable);
    }

    public final void setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(boolean z2) {
        this.shouldUseRepeatedTabSelectionPopToRootSpecialEffect = z2;
    }

    public final void setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(boolean z2) {
        this.shouldUseRepeatedTabSelectionScrollToTopSpecialEffect = z2;
    }

    public final void setTabBarItemAccessibilityLabel(String str) {
        setValue(this, $$delegatedProperties[4], str);
    }

    public final void setTabBarItemTestID(String str) {
        setValue(this, $$delegatedProperties[3], str);
    }

    public final void setTabTitle(String str) {
        setValue(this, $$delegatedProperties[0], str);
    }

    public final void setTabsScreenDelegate$react_native_screens_release(TabsScreenDelegate delegate) {
        this.tabsScreenDelegate = new WeakReference<>(delegate);
    }
}
