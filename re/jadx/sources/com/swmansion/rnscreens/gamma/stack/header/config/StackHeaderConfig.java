package com.swmansion.rnscreens.gamma.stack.header.config;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.rnscreens.gamma.common.ShadowStateProxy;
import com.swmansion.rnscreens.gamma.stack.header.subview.OnStackHeaderSubviewChangeListener;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubview;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewType;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackHeaderConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00118\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR*\u0010\"\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\n\u001a\u0004\u0018\u00010%8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\n\u001a\u0004\u0018\u00010,8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00103\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001a\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR*\u00106\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001a\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR*\u00109\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010\u001a\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010\u001eR*\u0010<\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001a\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010\u001eR*\u0010?\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u00188\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001a\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010\u001eR$\u0010B\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0013\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u0010\u0017R$\u0010E\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0013\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010\u0017R/\u0010P\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M*\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfig;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfigProviding;", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/OnStackHeaderSubviewChangeListener;", "Lcom/swmansion/rnscreens/gamma/stack/header/config/OnHeaderConfigChangeListener;", "listener", "", "setOnConfigChangeListener", "(Lcom/swmansion/rnscreens/gamma/stack/header/config/OnHeaderConfigChangeListener;)V", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "value", "type", "Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "getType", "()Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;", "setType$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderType;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle$react_native_screens_release", "(Ljava/lang/String;)V", "", ViewProps.HIDDEN, "Z", "getHidden", "()Z", "setHidden$react_native_screens_release", "(Z)V", "transparent", "getTransparent", "setTransparent$react_native_screens_release", "backButtonHidden", "getBackButtonHidden", "setBackButtonHidden$react_native_screens_release", "", "backButtonTintColor", "Ljava/lang/Integer;", "getBackButtonTintColor", "()Ljava/lang/Integer;", "setBackButtonTintColor$react_native_screens_release", "(Ljava/lang/Integer;)V", "Landroid/graphics/drawable/Drawable;", "backButtonIcon", "Landroid/graphics/drawable/Drawable;", "getBackButtonIcon", "()Landroid/graphics/drawable/Drawable;", "setBackButtonIcon$react_native_screens_release", "(Landroid/graphics/drawable/Drawable;)V", "scrollFlagScroll", "getScrollFlagScroll", "setScrollFlagScroll$react_native_screens_release", "scrollFlagEnterAlways", "getScrollFlagEnterAlways", "setScrollFlagEnterAlways$react_native_screens_release", "scrollFlagEnterAlwaysCollapsed", "getScrollFlagEnterAlwaysCollapsed", "setScrollFlagEnterAlwaysCollapsed$react_native_screens_release", "scrollFlagExitUntilCollapsed", "getScrollFlagExitUntilCollapsed", "setScrollFlagExitUntilCollapsed$react_native_screens_release", "scrollFlagSnap", "getScrollFlagSnap", "setScrollFlagSnap$react_native_screens_release", "backButtonDrawableIconResourceName", "getBackButtonDrawableIconResourceName$react_native_screens_release", "setBackButtonDrawableIconResourceName$react_native_screens_release", "backButtonImageIconUri", "getBackButtonImageIconUri$react_native_screens_release", "setBackButtonImageIconUri$react_native_screens_release", "Lcom/facebook/react/uimanager/StateWrapper;", "<set-?>", "getStateWrapper$react_native_screens_release", "()Lcom/facebook/react/uimanager/StateWrapper;", "setStateWrapper$react_native_screens_release", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "getStateWrapper$react_native_screens_release$delegate", "(Lcom/swmansion/rnscreens/gamma/stack/header/config/StackHeaderConfig;)Ljava/lang/Object;", "stateWrapper", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class StackHeaderConfig extends ReactViewGroup implements StackHeaderConfigProviding, OnStackHeaderSubviewChangeListener {
    public String backButtonDrawableIconResourceName;
    public boolean backButtonHidden;
    public Drawable backButtonIcon;
    public String backButtonImageIconUri;
    public Integer backButtonTintColor;
    public StackHeaderSubview backgroundSubview;
    public StackHeaderSubview centerSubview;
    public boolean hidden;
    public String lastResolvedDrawableIconResourceName;
    public String lastResolvedImageIconUri;
    public StackHeaderSubview leadingSubview;
    public WeakReference<OnHeaderConfigChangeListener> onConfigChangeListener;
    public boolean scrollFlagEnterAlways;
    public boolean scrollFlagEnterAlwaysCollapsed;
    public boolean scrollFlagExitUntilCollapsed;
    public boolean scrollFlagScroll;
    public boolean scrollFlagSnap;
    public final ShadowStateProxy shadowStateProxy;
    public String title;
    public StackHeaderSubview trailingSubview;
    public boolean transparent;
    public StackHeaderType type;

    /* JADX INFO: compiled from: StackHeaderConfig.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StackHeaderSubviewType.values().length];
            try {
                iArr[StackHeaderSubviewType.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StackHeaderSubviewType.LEADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StackHeaderSubviewType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StackHeaderSubviewType.TRAILING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHeaderConfig(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.type = StackHeaderType.SMALL;
        this.title = "";
        this.shadowStateProxy = new ShadowStateProxy(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolveBackButtonIconIfNeeded$lambda$0(String str, StackHeaderConfig stackHeaderConfig, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (Intrinsics.areEqual(str, stackHeaderConfig.lastResolvedImageIconUri)) {
            stackHeaderConfig.setBackButtonIcon$react_native_screens_release(drawable);
            stackHeaderConfig.notifyConfigChanged$react_native_screens_release();
        }
        return Unit.INSTANCE;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getBackButtonHidden() {
        return this.backButtonHidden;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final Drawable getBackButtonIcon() {
        return this.backButtonIcon;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final Integer getBackButtonTintColor() {
        return this.backButtonTintColor;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    /* JADX INFO: renamed from: getBackgroundSubview$1, reason: from getter */
    public final StackHeaderSubview getBackgroundSubview() {
        return this.backgroundSubview;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    /* JADX INFO: renamed from: getCenterSubview$1, reason: from getter */
    public final StackHeaderSubview getCenterSubview() {
        return this.centerSubview;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getHidden() {
        return this.hidden;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    /* JADX INFO: renamed from: getLeadingSubview$1, reason: from getter */
    public final StackHeaderSubview getLeadingSubview() {
        return this.leadingSubview;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getScrollFlagEnterAlways() {
        return this.scrollFlagEnterAlways;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getScrollFlagEnterAlwaysCollapsed() {
        return this.scrollFlagEnterAlwaysCollapsed;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getScrollFlagExitUntilCollapsed() {
        return this.scrollFlagExitUntilCollapsed;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getScrollFlagScroll() {
        return this.scrollFlagScroll;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getScrollFlagSnap() {
        return this.scrollFlagSnap;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final String getTitle() {
        return this.title;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    /* JADX INFO: renamed from: getTrailingSubview$1, reason: from getter */
    public final StackHeaderSubview getTrailingSubview() {
        return this.trailingSubview;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean getTransparent() {
        return this.transparent;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final StackHeaderType getType() {
        return this.type;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final boolean isRTL() {
        return getLayoutDirection() == 1;
    }

    public final void notifyConfigChanged$react_native_screens_release() {
        OnHeaderConfigChangeListener onHeaderConfigChangeListener;
        WeakReference<OnHeaderConfigChangeListener> weakReference = this.onConfigChangeListener;
        if (weakReference == null || (onHeaderConfigChangeListener = weakReference.get()) == null) {
            return;
        }
        onHeaderConfigChangeListener.onHeaderConfigChange(this);
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.subview.OnStackHeaderSubviewChangeListener
    public final void onStackHeaderSubviewChange() {
        notifyConfigChanged$react_native_screens_release();
    }

    public final void removeConfigSubview$react_native_screens_release(StackHeaderSubview headerSubview) {
        Intrinsics.checkNotNullParameter(headerSubview, "headerSubview");
        headerSubview.setOnStackHeaderSubviewChangeListener$react_native_screens_release(null);
        int i2 = WhenMappings.$EnumSwitchMapping$0[headerSubview.type.ordinal()];
        if (i2 == 1) {
            this.backgroundSubview = null;
        } else if (i2 == 2) {
            this.leadingSubview = null;
        } else if (i2 == 3) {
            this.centerSubview = null;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.trailingSubview = null;
        }
        notifyConfigChanged$react_native_screens_release();
    }

    public final void setBackButtonDrawableIconResourceName$react_native_screens_release(String str) {
        this.backButtonDrawableIconResourceName = str;
    }

    public void setBackButtonHidden$react_native_screens_release(boolean z2) {
        this.backButtonHidden = z2;
    }

    public void setBackButtonIcon$react_native_screens_release(Drawable drawable) {
        this.backButtonIcon = drawable;
    }

    public final void setBackButtonImageIconUri$react_native_screens_release(String str) {
        this.backButtonImageIconUri = str;
    }

    public void setBackButtonTintColor$react_native_screens_release(Integer num) {
        this.backButtonTintColor = num;
    }

    public void setHidden$react_native_screens_release(boolean z2) {
        this.hidden = z2;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public void setOnConfigChangeListener(OnHeaderConfigChangeListener listener) {
        this.onConfigChangeListener = listener != null ? new WeakReference<>(listener) : null;
    }

    public void setScrollFlagEnterAlways$react_native_screens_release(boolean z2) {
        this.scrollFlagEnterAlways = z2;
    }

    public void setScrollFlagEnterAlwaysCollapsed$react_native_screens_release(boolean z2) {
        this.scrollFlagEnterAlwaysCollapsed = z2;
    }

    public void setScrollFlagExitUntilCollapsed$react_native_screens_release(boolean z2) {
        this.scrollFlagExitUntilCollapsed = z2;
    }

    public void setScrollFlagScroll$react_native_screens_release(boolean z2) {
        this.scrollFlagScroll = z2;
    }

    public void setScrollFlagSnap$react_native_screens_release(boolean z2) {
        this.scrollFlagSnap = z2;
    }

    public final void setStateWrapper$react_native_screens_release(StateWrapper stateWrapper) {
        this.shadowStateProxy.stateWrapper = stateWrapper;
    }

    public void setTitle$react_native_screens_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public void setTransparent$react_native_screens_release(boolean z2) {
        this.transparent = z2;
    }

    public void setType$react_native_screens_release(StackHeaderType stackHeaderType) {
        Intrinsics.checkNotNullParameter(stackHeaderType, "<set-?>");
        this.type = stackHeaderType;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigProviding
    public final void updateHeaderFrame(int i2, int i3, int i4) {
        ShadowStateProxy.updateStateIfNeeded$default(this.shadowStateProxy, Integer.valueOf(i2), Integer.valueOf(i3), null, Integer.valueOf(i4), 4, null);
    }
}
