package com.swmansion.rnscreens.safearea;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.ReactViewGroup;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeAreaView.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0011J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Lcom/facebook/react/uimanager/StateWrapper;", "stateWrapper", "", "setStateWrapper", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "Lcom/swmansion/rnscreens/safearea/SafeAreaViewEdges;", "edges", "setEdges", "(Lcom/swmansion/rnscreens/safearea/SafeAreaViewEdges;)V", "Lcom/swmansion/rnscreens/safearea/InsetType;", "insetType", "setInsetType", "(Lcom/swmansion/rnscreens/safearea/InsetType;)V", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class SafeAreaView extends ReactViewGroup implements OnApplyWindowInsetsListener, ViewTreeObserver.OnPreDrawListener {
    public static final String TAG = "SafeAreaView";
    public EdgeInsets currentInterfaceInsets;
    public EdgeInsets currentSystemInsets;
    public SafeAreaViewEdges edges;
    public InsetType insetType;
    public boolean needsInsetsUpdate;
    public WeakReference<SafeAreaProvider> provider;
    public StateWrapper stateWrapper;

    public final Insets getConsumedInsetsFromSelectedEdges(Insets insets) {
        SafeAreaViewEdges safeAreaViewEdges = this.edges;
        Insets insetsOf = Insets.of(safeAreaViewEdges != null ? safeAreaViewEdges.left : false ? 0 : insets.left, safeAreaViewEdges != null ? safeAreaViewEdges.top : false ? 0 : insets.top, safeAreaViewEdges != null ? safeAreaViewEdges.right : false ? 0 : insets.right, safeAreaViewEdges != null ? safeAreaViewEdges.bottom : false ? 0 : insets.bottom);
        Intrinsics.checkNotNullExpressionValue(insetsOf, "of(...)");
        return insetsOf;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (!Intrinsics.areEqual(insets2, this.currentSystemInsets)) {
            EdgeInsets.Companion.getClass();
            Intrinsics.checkNotNullParameter(insets2, "insets");
            this.currentSystemInsets = new EdgeInsets(insets2.left, insets2.top, insets2.right, insets2.bottom);
            if (this.insetType.containsSystem()) {
                this.needsInsetsUpdate = true;
            }
        }
        WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(insets);
        if (this.insetType.containsSystem()) {
            Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
            Insets consumedInsetsFromSelectedEdges = getConsumedInsetsFromSelectedEdges(insets3);
            Insets insets4 = insets.getInsets(WindowInsetsCompat.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets4, "getInsets(...)");
            Insets consumedInsetsFromSelectedEdges2 = getConsumedInsetsFromSelectedEdges(insets4);
            Intrinsics.areEqual(consumedInsetsFromSelectedEdges2, Insets.NONE);
            builder.setInsets(WindowInsetsCompat.Type.systemBars(), consumedInsetsFromSelectedEdges);
            builder.setInsets(WindowInsetsCompat.Type.displayCutout(), consumedInsetsFromSelectedEdges2);
        }
        WindowInsetsCompat windowInsetsCompatBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompatBuild, "build(...)");
        return windowInsetsCompatBuild;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof SafeAreaProvider)) {
            parent = parent.getParent();
        }
        SafeAreaProvider safeAreaProvider = parent instanceof SafeAreaProvider ? (SafeAreaProvider) parent : null;
        if (safeAreaProvider == null) {
            super.onAttachedToWindow();
            return;
        }
        safeAreaProvider.setOnInterfaceInsetsChangeListener(this);
        this.provider = new WeakReference<>(safeAreaProvider);
        this.currentInterfaceInsets = safeAreaProvider.getInterfaceInsets();
        updateInsets();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SafeAreaProvider safeAreaProvider = this.provider.get();
        if (safeAreaProvider != null) {
            safeAreaProvider.removeOnInterfaceInsetsChangeListener(this);
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z2 = false;
        if (this.needsInsetsUpdate) {
            this.needsInsetsUpdate = false;
            updateInsets();
            z2 = true;
        }
        if (z2) {
            requestLayout();
        }
        return !z2;
    }

    public final void setEdges(SafeAreaViewEdges edges) {
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.edges = edges;
        requestApplyInsets();
        this.needsInsetsUpdate = true;
    }

    public final void setInsetType(InsetType insetType) {
        Intrinsics.checkNotNullParameter(insetType, "insetType");
        this.insetType = insetType;
        requestApplyInsets();
        this.needsInsetsUpdate = true;
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.stateWrapper = stateWrapper;
    }

    public final void updateInsets() {
        EdgeInsets i1;
        EdgeInsets i2;
        EdgeInsets.Companion companion = EdgeInsets.Companion;
        if (this.insetType.containsInterface()) {
            i1 = this.currentInterfaceInsets;
        } else {
            companion.getClass();
            i1 = EdgeInsets.ZERO;
        }
        if (this.insetType.containsSystem()) {
            i2 = this.currentSystemInsets;
        } else {
            companion.getClass();
            i2 = EdgeInsets.ZERO;
        }
        companion.getClass();
        Intrinsics.checkNotNullParameter(i1, "i1");
        Intrinsics.checkNotNullParameter(i2, "i2");
        float fMax = Math.max(i1.left, i2.left);
        float fMax2 = Math.max(i1.top, i2.top);
        float fMax3 = Math.max(i1.right, i2.right);
        float fMax4 = Math.max(i1.bottom, i2.bottom);
        StateWrapper stateWrapper = this.stateWrapper;
        if (stateWrapper != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble(ViewProps.LEFT, PixelUtil.toDIPFromPixel(fMax));
            writableMapCreateMap.putDouble(ViewProps.TOP, PixelUtil.toDIPFromPixel(fMax2));
            writableMapCreateMap.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(fMax3));
            writableMapCreateMap.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(fMax4));
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putMap("insets", writableMapCreateMap);
            stateWrapper.updateState(writableMapCreateMap2);
        }
    }
}
