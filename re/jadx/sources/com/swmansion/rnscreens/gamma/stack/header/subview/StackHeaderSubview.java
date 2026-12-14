package com.swmansion.rnscreens.gamma.stack.header.subview;

import android.annotation.SuppressLint;
import android.view.View;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.rnscreens.ext.ViewExtKt;
import com.swmansion.rnscreens.gamma.common.ShadowStateProxy;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: StackHeaderSubview.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002R*\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR/\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010\f\u001a\u0004\u0018\u00010\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 *\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewProviding;", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewType;", "value", "type", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewType;", "getType", "()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewType;", "setType$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewType;)V", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;", "<set-?>", "collapseMode$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCollapseMode", "()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;", "setCollapseMode$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;)V", "collapseMode", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/rnscreens/gamma/stack/header/subview/OnStackHeaderSubviewChangeListener;", "onStackHeaderSubviewChangeListener", "Ljava/lang/ref/WeakReference;", "getOnStackHeaderSubviewChangeListener$react_native_screens_release", "()Ljava/lang/ref/WeakReference;", "setOnStackHeaderSubviewChangeListener$react_native_screens_release", "(Ljava/lang/ref/WeakReference;)V", "Lcom/facebook/react/uimanager/StateWrapper;", "getStateWrapper$react_native_screens_release", "()Lcom/facebook/react/uimanager/StateWrapper;", "setStateWrapper$react_native_screens_release", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "getStateWrapper$react_native_screens_release$delegate", "(Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubview;)Ljava/lang/Object;", "stateWrapper", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class StackHeaderSubview extends ReactViewGroup implements StackHeaderSubviewProviding {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(StackHeaderSubview.class, "collapseMode", "getCollapseMode()Lcom/swmansion/rnscreens/gamma/stack/header/subview/StackHeaderSubviewCollapseMode;", 0)};
    public final StackHeaderSubview$special$$inlined$observable$1 collapseMode$delegate;
    public WeakReference<OnStackHeaderSubviewChangeListener> onStackHeaderSubviewChangeListener;
    public final ShadowStateProxy shadowStateProxy;
    public StackHeaderSubviewType type;
    public final StackHeaderSubview view;
    public int yogaHeight;
    public int yogaWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubview$special$$inlined$observable$1] */
    public StackHeaderSubview(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.type = StackHeaderSubviewType.CENTER;
        Delegates delegates = Delegates.INSTANCE;
        final StackHeaderSubviewCollapseMode stackHeaderSubviewCollapseMode = StackHeaderSubviewCollapseMode.OFF;
        this.collapseMode$delegate = new ObservableProperty<StackHeaderSubviewCollapseMode>(stackHeaderSubviewCollapseMode) { // from class: com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubview$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, StackHeaderSubviewCollapseMode stackHeaderSubviewCollapseMode2, StackHeaderSubviewCollapseMode stackHeaderSubviewCollapseMode3) {
                WeakReference<OnStackHeaderSubviewChangeListener> weakReference;
                OnStackHeaderSubviewChangeListener onStackHeaderSubviewChangeListener;
                Intrinsics.checkNotNullParameter(property, "property");
                if (stackHeaderSubviewCollapseMode2 == stackHeaderSubviewCollapseMode3 || (weakReference = this.onStackHeaderSubviewChangeListener) == null || (onStackHeaderSubviewChangeListener = weakReference.get()) == null) {
                    return;
                }
                onStackHeaderSubviewChangeListener.onStackHeaderSubviewChange();
            }
        };
        this.view = this;
        this.shadowStateProxy = new ShadowStateProxy(false);
    }

    public final StackHeaderSubviewCollapseMode getCollapseMode() {
        return getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewProviding
    public final View getView() {
        return this.view;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int size;
        int size2;
        boolean z3 = true;
        if (View.MeasureSpec.getMode(i2) != 1073741824 || (size2 = View.MeasureSpec.getSize(i2)) == this.yogaWidth) {
            z2 = false;
        } else {
            this.yogaWidth = size2;
            z2 = true;
        }
        if (View.MeasureSpec.getMode(i3) != 1073741824 || (size = View.MeasureSpec.getSize(i3)) == this.yogaHeight) {
            z3 = z2;
        } else {
            this.yogaHeight = size;
        }
        setMeasuredDimension(this.yogaWidth, this.yogaHeight);
        if (!z3 || isInLayout()) {
            return;
        }
        requestLayout();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        forceLayout();
        View viewParentAsView = ViewExtKt.parentAsView(this);
        if (viewParentAsView != null) {
            viewParentAsView.requestLayout();
        }
    }

    public void setCollapseMode$react_native_screens_release(StackHeaderSubviewCollapseMode stackHeaderSubviewCollapseMode) {
        Intrinsics.checkNotNullParameter(stackHeaderSubviewCollapseMode, "<set-?>");
        setValue(this, $$delegatedProperties[0], stackHeaderSubviewCollapseMode);
    }

    public final void setOnStackHeaderSubviewChangeListener$react_native_screens_release(WeakReference<OnStackHeaderSubviewChangeListener> weakReference) {
        this.onStackHeaderSubviewChangeListener = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(StateWrapper stateWrapper) {
        this.shadowStateProxy.stateWrapper = stateWrapper;
    }

    public void setType$react_native_screens_release(StackHeaderSubviewType stackHeaderSubviewType) {
        Intrinsics.checkNotNullParameter(stackHeaderSubviewType, "<set-?>");
        this.type = stackHeaderSubviewType;
    }

    @Override // com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewProviding
    public final void updateContentOriginOffset(int i2, int i3) {
        ShadowStateProxy.updateStateIfNeeded$default(this.shadowStateProxy, null, null, Integer.valueOf(i2), Integer.valueOf(i3), 3, null);
    }
}
