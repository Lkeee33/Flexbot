package com.swmansion.rnscreens.gamma.stack.screen;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.rnscreens.ext.ViewExtKt;
import com.swmansion.rnscreens.gamma.common.FragmentProviding;
import com.swmansion.rnscreens.gamma.common.ShadowStateProxy;
import com.swmansion.rnscreens.gamma.stack.header.config.OnHeaderConfigAttachListener;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfig;
import com.swmansion.rnscreens.gamma.stack.host.PopOperation;
import com.swmansion.rnscreens.gamma.stack.host.PushOperation;
import com.swmansion.rnscreens.gamma.stack.host.StackContainerUpdateCoordinator;
import com.swmansion.rnscreens.gamma.stack.host.StackHost;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: StackScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001AR+\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00038\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR*\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\f\u001a\u0004\u0018\u00010 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0014\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010@\u001a\u0004\u0018\u0001092\b\u0010\u0004\u001a\u0004\u0018\u0001098@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=*\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;", "Landroid/view/ViewGroup;", "Lcom/swmansion/rnscreens/gamma/common/FragmentProviding;", "", "<set-?>", "isPreventNativeDismissEnabled$delegate", "Lkotlin/properties/ReadWriteProperty;", "isPreventNativeDismissEnabled$react_native_screens_release", "()Z", "setPreventNativeDismissEnabled$react_native_screens_release", "(Z)V", "isPreventNativeDismissEnabled", "value", "isNativelyDismissed", "Z", "isNativelyDismissed$react_native_screens_release", "setNativelyDismissed$react_native_screens_release", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/rnscreens/gamma/stack/host/StackHost;", "stackHost", "Ljava/lang/ref/WeakReference;", "getStackHost$react_native_screens_release", "()Ljava/lang/ref/WeakReference;", "setStackHost$react_native_screens_release", "(Ljava/lang/ref/WeakReference;)V", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", "activityMode$delegate", "getActivityMode", "()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", "setActivityMode", "(Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;)V", "activityMode", "", "screenKey", "Ljava/lang/String;", "getScreenKey", "()Ljava/lang/String;", "setScreenKey", "(Ljava/lang/String;)V", "Lcom/swmansion/rnscreens/gamma/stack/header/config/OnHeaderConfigAttachListener;", "onHeaderConfigAttachListener", "getOnHeaderConfigAttachListener$react_native_screens_release", "setOnHeaderConfigAttachListener$react_native_screens_release", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenEventEmitter;", "eventEmitter", "Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenEventEmitter;", "getEventEmitter$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenEventEmitter;", "setEventEmitter$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenEventEmitter;)V", "Lcom/swmansion/rnscreens/gamma/stack/screen/PreventNativeDismissChangeObserver;", "preventNativeDismissChangeObserver", "Lcom/swmansion/rnscreens/gamma/stack/screen/PreventNativeDismissChangeObserver;", "getPreventNativeDismissChangeObserver$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/stack/screen/PreventNativeDismissChangeObserver;", "setPreventNativeDismissChangeObserver$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/stack/screen/PreventNativeDismissChangeObserver;)V", "Lcom/facebook/react/uimanager/StateWrapper;", "getStateWrapper$react_native_screens_release", "()Lcom/facebook/react/uimanager/StateWrapper;", "setStateWrapper$react_native_screens_release", "(Lcom/facebook/react/uimanager/StateWrapper;)V", "getStateWrapper$react_native_screens_release$delegate", "(Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen;)Ljava/lang/Object;", "stateWrapper", "ActivityMode", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class StackScreen extends ViewGroup implements FragmentProviding {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(StackScreen.class, "isPreventNativeDismissEnabled", "isPreventNativeDismissEnabled$react_native_screens_release()Z", 0), IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(StackScreen.class, "activityMode", "getActivityMode()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", 0)};
    public final StackScreen$special$$inlined$observable$2 activityMode$delegate;
    public StackScreenEventEmitter eventEmitter;
    public StackHeaderConfig headerConfig;
    public boolean isNativelyDismissed;
    public final StackScreen$special$$inlined$observable$1 isPreventNativeDismissEnabled$delegate;
    public WeakReference<OnHeaderConfigAttachListener> onHeaderConfigAttachListener;
    public PreventNativeDismissChangeObserver preventNativeDismissChangeObserver;
    public final ThemedReactContext reactContext;
    public String screenKey;
    public final ShadowStateProxy shadowStateProxy;
    public WeakReference<StackHost> stackHost;

    /* JADX INFO: compiled from: StackScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", "", "<init>", "(Ljava/lang/String;I)V", "DETACHED", "ATTACHED", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ActivityMode {
        DETACHED,
        ATTACHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ActivityMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.swmansion.rnscreens.gamma.stack.screen.StackScreen$special$$inlined$observable$2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.swmansion.rnscreens.gamma.stack.screen.StackScreen$special$$inlined$observable$1] */
    public StackScreen(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        Delegates delegates = Delegates.INSTANCE;
        this.isPreventNativeDismissEnabled$delegate = new ObservableProperty<Boolean>(this) { // from class: com.swmansion.rnscreens.gamma.stack.screen.StackScreen$special$$inlined$observable$1
            public final /* synthetic */ StackScreen this$0;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Boolean bool = Boolean.FALSE;
                this.this$0 = this;
                super(bool);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool, Boolean bool2) {
                PreventNativeDismissChangeObserver preventNativeDismissChangeObserver;
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool.booleanValue() == bool2.booleanValue() || (preventNativeDismissChangeObserver = this.this$0.preventNativeDismissChangeObserver) == null) {
                    return;
                }
                preventNativeDismissChangeObserver.preventNativeDismissChanged();
            }
        };
        this.stackHost = new WeakReference<>(null);
        final ActivityMode activityMode = ActivityMode.DETACHED;
        this.activityMode$delegate = new ObservableProperty<ActivityMode>(activityMode) { // from class: com.swmansion.rnscreens.gamma.stack.screen.StackScreen$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, StackScreen.ActivityMode activityMode2, StackScreen.ActivityMode activityMode3) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (activityMode2 != activityMode3) {
                    StackScreen stackScreen = this;
                    StackHost stackHost = stackScreen.stackHost.get();
                    if (stackHost != null) {
                        StackContainerUpdateCoordinator stackContainerUpdateCoordinator = stackHost.containerUpdateCoordinator;
                        Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
                        int i2 = StackHost.WhenMappings.$EnumSwitchMapping$0[stackScreen.getActivityMode().ordinal()];
                        if (i2 == 1) {
                            stackContainerUpdateCoordinator.getClass();
                            Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
                            stackContainerUpdateCoordinator.pendingPopOperations.add(new PopOperation(stackScreen));
                        } else {
                            if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            stackContainerUpdateCoordinator.getClass();
                            Intrinsics.checkNotNullParameter(stackScreen, "stackScreen");
                            stackContainerUpdateCoordinator.pendingPushOperations.add(new PushOperation(stackScreen));
                        }
                    }
                }
            }
        };
        this.shadowStateProxy = new ShadowStateProxy(true);
    }

    public static void updateStateIfNeeded$default(StackScreen stackScreen, Integer num, Integer num2, Integer num3, Integer num4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            num2 = null;
        }
        if ((i2 & 4) != 0) {
            num3 = null;
        }
        if ((i2 & 8) != 0) {
            num4 = null;
        }
        stackScreen.shadowStateProxy.updateStateIfNeeded(num3, num4, num, num2);
    }

    public final ActivityMode getActivityMode() {
        return getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.swmansion.rnscreens.gamma.common.FragmentProviding
    public final Fragment getAssociatedFragment() {
        Fragment fragmentFindFragmentOrNull = ViewExtKt.findFragmentOrNull(this);
        if (fragmentFindFragmentOrNull == null) {
            return null;
        }
        if (fragmentFindFragmentOrNull instanceof StackScreenFragment) {
            return fragmentFindFragmentOrNull;
        }
        throw new IllegalStateException("[RNScreens] Unexpected fragment type: ".concat(fragmentFindFragmentOrNull.getClass().getSimpleName()).toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        ShadowStateProxy.updateStateIfNeeded$default(this.shadowStateProxy, Integer.valueOf(i4 - i2), Integer.valueOf(i5 - i3), null, null, 12, null);
    }

    public final void setActivityMode(ActivityMode activityMode) {
        Intrinsics.checkNotNullParameter(activityMode, "<set-?>");
        setValue(this, $$delegatedProperties[1], activityMode);
    }

    public final void setEventEmitter$react_native_screens_release(StackScreenEventEmitter stackScreenEventEmitter) {
        Intrinsics.checkNotNullParameter(stackScreenEventEmitter, "<set-?>");
        this.eventEmitter = stackScreenEventEmitter;
    }

    public final void setNativelyDismissed$react_native_screens_release(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException("[RNScreens] Natively dismissed StackScreen must remain dismissed.");
        }
        this.isNativelyDismissed = true;
    }

    public final void setOnHeaderConfigAttachListener$react_native_screens_release(WeakReference<OnHeaderConfigAttachListener> weakReference) {
        this.onHeaderConfigAttachListener = weakReference;
    }

    public final void setPreventNativeDismissChangeObserver$react_native_screens_release(PreventNativeDismissChangeObserver preventNativeDismissChangeObserver) {
        this.preventNativeDismissChangeObserver = preventNativeDismissChangeObserver;
    }

    public final void setPreventNativeDismissEnabled$react_native_screens_release(boolean z2) {
        setValue(this, $$delegatedProperties[0], Boolean.valueOf(z2));
    }

    public final void setScreenKey(String str) {
        if (this.screenKey != null) {
            throw new IllegalArgumentException("[RNScreens] StackScreen can't change its screenKey.");
        }
        this.screenKey = str;
    }

    public final void setStackHost$react_native_screens_release(WeakReference<StackHost> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.stackHost = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(StateWrapper stateWrapper) {
        this.shadowStateProxy.stateWrapper = stateWrapper;
    }
}
