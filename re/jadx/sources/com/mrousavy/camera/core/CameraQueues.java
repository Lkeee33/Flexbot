package com.mrousavy.camera.core;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* JADX INFO: compiled from: CameraQueues.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/core/CameraQueues;", "", "<init>", "()V", "Companion", "CameraQueue", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraQueues {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final ExecutorService analyzerExecutor;
    private static final ExecutorService cameraExecutor;
    private static final CameraQueue videoQueue;

    /* JADX INFO: compiled from: CameraQueues.kt */
    public static final class CameraQueue {
        public final Executor executor;
        public final Handler handler;
        public final HandlerThread thread;

        public CameraQueue() {
            Intrinsics.checkNotNullParameter("mrousavy/VisionCamera.video", "name");
            HandlerThread handlerThread = new HandlerThread("mrousavy/VisionCamera.video");
            this.thread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.handler = handler;
            this.executor = ExecutorsKt.asExecutor(HandlerDispatcherKt.from(handler, "mrousavy/VisionCamera.video"));
        }

        public final void finalize() {
            this.thread.quitSafely();
        }
    }

    /* JADX INFO: compiled from: CameraQueues.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/CameraQueues$Companion;", "", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        analyzerExecutor = executorServiceNewCachedThreadPool;
        ExecutorService executorServiceNewCachedThreadPool2 = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool2, "newCachedThreadPool(...)");
        cameraExecutor = executorServiceNewCachedThreadPool2;
        videoQueue = new CameraQueue();
    }
}
