package com.mrousavy.camera.frameprocessors;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.UIManagerHelper;
import com.mrousavy.camera.core.ViewNotFoundError;
import com.mrousavy.camera.react.CameraView;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisionCameraProxy.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dJ(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mrousavy/camera/frameprocessors/VisionCameraProxy;", "", "", "jsContext", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsCallInvokerHolder", "Lcom/mrousavy/camera/frameprocessors/VisionCameraScheduler;", "scheduler", "Lcom/facebook/jni/HybridData;", "initHybrid", "(JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;Lcom/mrousavy/camera/frameprocessors/VisionCameraScheduler;)Lcom/facebook/jni/HybridData;", "", "viewId", "Lcom/mrousavy/camera/frameprocessors/FrameProcessor;", "frameProcessor", "", "setFrameProcessor", "(ILcom/mrousavy/camera/frameprocessors/FrameProcessor;)V", "removeFrameProcessor", "(I)V", "", "name", "", "options", "Lcom/mrousavy/camera/frameprocessors/FrameProcessorPlugin;", "initFrameProcessorPlugin", "(Ljava/lang/String;Ljava/util/Map;)Lcom/mrousavy/camera/frameprocessors/FrameProcessorPlugin;", "mHybridData", "Lcom/facebook/jni/HybridData;", "Companion", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VisionCameraProxy {
    public static final String TAG = "VisionCameraProxy";
    public final WeakReference<ReactApplicationContext> mContext;

    @DoNotStrip
    @Keep
    private HybridData mHybridData;

    public VisionCameraProxy(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        CallInvokerHolder jSCallInvokerHolder = reactContext.getCatalystInstance().getJSCallInvokerHolder();
        Intrinsics.checkNotNull(jSCallInvokerHolder, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.CallInvokerHolderImpl");
        CallInvokerHolderImpl callInvokerHolderImpl = (CallInvokerHolderImpl) jSCallInvokerHolder;
        JavaScriptContextHolder javaScriptContextHolder = reactContext.getJavaScriptContextHolder();
        if (javaScriptContextHolder == null) {
            throw new Error("JSI Runtime is null! VisionCamera does not yet support bridgeless mode..");
        }
        long context = javaScriptContextHolder.getContext();
        VisionCameraScheduler visionCameraScheduler = new VisionCameraScheduler();
        this.mContext = new WeakReference<>(reactContext);
        this.mHybridData = initHybrid(context, callInvokerHolderImpl, visionCameraScheduler);
    }

    private final native HybridData initHybrid(long jsContext, CallInvokerHolderImpl jsCallInvokerHolder, VisionCameraScheduler scheduler);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeFrameProcessor$lambda$0(VisionCameraProxy visionCameraProxy, int i2) {
        visionCameraProxy.findCameraViewById(i2).setFrameProcessor$react_native_vision_camera_release(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFrameProcessor$lambda$0(VisionCameraProxy visionCameraProxy, int i2, FrameProcessor frameProcessor) {
        visionCameraProxy.findCameraViewById(i2).setFrameProcessor$react_native_vision_camera_release(frameProcessor);
    }

    @UiThread
    public final CameraView findCameraViewById(int i2) throws ViewNotFoundError {
        ReactApplicationContext reactApplicationContext = this.mContext.get();
        CameraView cameraView = null;
        if (reactApplicationContext != null) {
            UIManager uIManager = UIManagerHelper.getUIManager(reactApplicationContext, i2);
            cameraView = (CameraView) (uIManager != null ? uIManager.resolveView(i2) : null);
        }
        if (cameraView != null) {
            return cameraView;
        }
        throw new ViewNotFoundError(i2);
    }

    @DoNotStrip
    @Keep
    public final FrameProcessorPlugin initFrameProcessorPlugin(String name, Map<String, ? extends Object> options) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(options, "options");
        return FrameProcessorPluginRegistry.getPlugin(name, this, options);
    }

    @DoNotStrip
    @Keep
    public final void removeFrameProcessor(final int viewId) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mrousavy.camera.frameprocessors.VisionCameraProxy$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VisionCameraProxy.removeFrameProcessor$lambda$0(this.f$0, viewId);
            }
        });
    }

    @DoNotStrip
    @Keep
    public final void setFrameProcessor(final int viewId, final FrameProcessor frameProcessor) {
        Intrinsics.checkNotNullParameter(frameProcessor, "frameProcessor");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.mrousavy.camera.frameprocessors.VisionCameraProxy$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VisionCameraProxy.setFrameProcessor$lambda$0(this.f$0, viewId, frameProcessor);
            }
        });
    }
}
