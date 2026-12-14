package com.mrousavy.camera.frameprocessors;

import androidx.annotation.Keep;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.mrousavy.camera.core.CameraQueues;

/* JADX INFO: loaded from: classes17.dex */
public class VisionCameraScheduler {

    @DoNotStrip
    @Keep
    private final HybridData mHybridData = initHybrid();

    private native HybridData initHybrid();

    @DoNotStrip
    private void scheduleTrigger() {
        CameraQueues.INSTANCE.getClass();
        CameraQueues.videoQueue.handler.post(new VisionCameraScheduler$$ExternalSyntheticLambda0(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void trigger();
}
