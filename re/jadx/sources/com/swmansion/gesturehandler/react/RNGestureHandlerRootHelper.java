package com.swmansion.gesturehandler.react;

import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.RootView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.gesturehandler.core.GestureHandler;
import com.swmansion.gesturehandler.core.GestureHandlerOrchestrator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RNGestureHandlerRootHelper {
    public static final Companion Companion = new Companion(0);
    private static final float MIN_ALPHA_FOR_TOUCH = 0.1f;
    public final ReactContext context;
    public final RootViewGestureHandler jsGestureHandler;
    public final int moduleId;
    public final GestureHandlerOrchestrator orchestrator;
    public boolean passingTouch;
    public final ViewGroup rootView;
    public boolean shouldIntercept;

    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerRootHelper$Companion;", "", "<init>", "()V", "", "MIN_ALPHA_FOR_TOUCH", "F", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final ViewGroup access$findRootViewTag(Companion companion, ViewGroup viewGroup) {
            companion.getClass();
            UiThreadUtil.assertOnUiThread();
            ViewParent parent = viewGroup;
            while (parent != null && !(parent instanceof RootView)) {
                parent = parent.getParent();
            }
            if (parent != null) {
                return (ViewGroup) parent;
            }
            throw new IllegalStateException(("View " + viewGroup + " has not been mounted under ReactRootView").toString());
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerRootHelper.kt */
    public final class RootViewGestureHandler extends GestureHandler {
        public final boolean isContinuous = true;

        public RootViewGestureHandler(int i2) {
            this.tag = i2;
        }

        public final void handleEvent(MotionEvent motionEvent) {
            GestureHandlerOrchestrator gestureHandlerOrchestrator;
            ArrayList<GestureHandler> arrayList;
            if (this.state == 0) {
                RNGestureHandlerRootHelper rNGestureHandlerRootHelper = RNGestureHandlerRootHelper.this;
                if (rNGestureHandlerRootHelper.shouldIntercept && (gestureHandlerOrchestrator = this.orchestrator) != null && ((arrayList = gestureHandlerOrchestrator.gestureHandlers) == null || !arrayList.isEmpty())) {
                    Iterator<GestureHandler> it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            begin();
                            rNGestureHandlerRootHelper.shouldIntercept = false;
                            break;
                        }
                    } while (it.next().state != 4);
                } else {
                    begin();
                    rNGestureHandlerRootHelper.shouldIntercept = false;
                    break;
                }
            }
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
                end();
            }
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler
        /* JADX INFO: renamed from: isContinuous */
        public final boolean getIsContinuous() {
            return this.isContinuous;
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler
        public final void onCancel() {
            RNGestureHandlerRootHelper.this.shouldIntercept = true;
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler
        public final void onHandle(MotionEvent event, MotionEvent sourceEvent) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(sourceEvent, "sourceEvent");
            handleEvent(event);
        }

        @Override // com.swmansion.gesturehandler.core.GestureHandler
        public final void onHandleHover(MotionEvent event, MotionEvent sourceEvent) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(sourceEvent, "sourceEvent");
            handleEvent(event);
        }
    }

    public RNGestureHandlerRootHelper(ReactContext context, RNGestureHandlerRootView wrappedView, int i2) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrappedView, "wrappedView");
        this.context = context;
        this.moduleId = i2;
        RNGestureHandlerModule.INSTANCE.getClass();
        RNGestureHandlerRegistry rNGestureHandlerRegistry = (RNGestureHandlerRegistry) RNGestureHandlerModule.registries.get(Integer.valueOf(i2));
        if (rNGestureHandlerRegistry == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        UiThreadUtil.assertOnUiThread();
        int id = wrappedView.getId();
        NativeModule nativeModule = context.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        Intrinsics.checkNotNull(nativeModule);
        ViewGroup viewGroupAccess$findRootViewTag = Companion.access$findRootViewTag(Companion, wrappedView);
        this.rootView = viewGroupAccess$findRootViewTag;
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroupAccess$findRootViewTag);
        GestureHandlerOrchestrator gestureHandlerOrchestrator = new GestureHandlerOrchestrator(wrappedView, rNGestureHandlerRegistry, new RNViewConfigurationHelper(), viewGroupAccess$findRootViewTag, new RNGestureHandlerRootHelper$onJSResponderCancelListener$1(this));
        gestureHandlerOrchestrator.minimumAlphaForTraversal = 0.1f;
        this.orchestrator = gestureHandlerOrchestrator;
        RootViewGestureHandler rootViewGestureHandler = new RootViewGestureHandler(-id);
        this.jsGestureHandler = rootViewGestureHandler;
        rNGestureHandlerRegistry.registerHandler(rootViewGestureHandler);
        RNGestureHandlerRegistry.attachHandlerToView$default(rNGestureHandlerRegistry, rootViewGestureHandler.tag, id, 3, null, 8, null);
        ((RNGestureHandlerModule) nativeModule).registerRootHelper(this);
    }

    public final void tearDown() throws Exception {
        RNGestureHandlerModule.INSTANCE.getClass();
        RNGestureHandlerRegistry rNGestureHandlerRegistry = (RNGestureHandlerRegistry) RNGestureHandlerModule.registries.get(Integer.valueOf(this.moduleId));
        if (rNGestureHandlerRegistry == null) {
            throw new Exception("Tried to access a non-existent registry");
        }
        Log.i(ReactConstants.TAG, "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.rootView);
        ReactContext reactContext = this.context;
        Intrinsics.checkNotNull(reactContext, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        NativeModule nativeModule = ((ThemedReactContext) reactContext).getReactApplicationContext().getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        Intrinsics.checkNotNull(nativeModule);
        RootViewGestureHandler rootViewGestureHandler = this.jsGestureHandler;
        Intrinsics.checkNotNull(rootViewGestureHandler);
        rNGestureHandlerRegistry.dropHandler(rootViewGestureHandler.tag);
        ((RNGestureHandlerModule) nativeModule).unregisterRootHelper(this);
    }
}
