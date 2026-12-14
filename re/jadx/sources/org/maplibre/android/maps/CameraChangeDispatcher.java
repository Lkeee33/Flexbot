package org.maplibre.android.maps;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes21.dex */
public class CameraChangeDispatcher implements MapLibreMap.OnCameraMoveStartedListener, MapLibreMap.OnCameraMoveListener, MapLibreMap.OnCameraMoveCanceledListener, MapLibreMap.OnCameraIdleListener {
    private static final int IDLE = 3;
    private static final int MOVE = 1;
    private static final int MOVE_CANCELED = 2;
    private static final int MOVE_STARTED = 0;
    public final CameraChangeHandler handler;
    public boolean idle;
    public int moveStartedReason;
    public final CopyOnWriteArrayList<MapLibreMap.OnCameraIdleListener> onCameraIdle;
    public final CopyOnWriteArrayList<MapLibreMap.OnCameraMoveListener> onCameraMove;
    public final CopyOnWriteArrayList<MapLibreMap.OnCameraMoveCanceledListener> onCameraMoveCanceled;
    public final CopyOnWriteArrayList<MapLibreMap.OnCameraMoveStartedListener> onCameraMoveStarted;

    public static class CameraChangeHandler extends Handler {
        public WeakReference<CameraChangeDispatcher> dispatcherWeakReference;

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            CameraChangeDispatcher cameraChangeDispatcher = this.dispatcherWeakReference.get();
            if (cameraChangeDispatcher != null) {
                int i2 = message.what;
                if (i2 == 0) {
                    CopyOnWriteArrayList<MapLibreMap.OnCameraMoveStartedListener> copyOnWriteArrayList = cameraChangeDispatcher.onCameraMoveStarted;
                    if (cameraChangeDispatcher.idle) {
                        cameraChangeDispatcher.idle = false;
                        if (copyOnWriteArrayList.isEmpty()) {
                            return;
                        }
                        Iterator<MapLibreMap.OnCameraMoveStartedListener> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onCameraMoveStarted(cameraChangeDispatcher.moveStartedReason);
                        }
                        return;
                    }
                    return;
                }
                if (i2 == 1) {
                    CopyOnWriteArrayList<MapLibreMap.OnCameraMoveListener> copyOnWriteArrayList2 = cameraChangeDispatcher.onCameraMove;
                    if (copyOnWriteArrayList2.isEmpty() || cameraChangeDispatcher.idle) {
                        return;
                    }
                    Iterator<MapLibreMap.OnCameraMoveListener> it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onCameraMove();
                    }
                    return;
                }
                if (i2 == 2) {
                    CopyOnWriteArrayList<MapLibreMap.OnCameraMoveCanceledListener> copyOnWriteArrayList3 = cameraChangeDispatcher.onCameraMoveCanceled;
                    if (copyOnWriteArrayList3.isEmpty() || cameraChangeDispatcher.idle) {
                        return;
                    }
                    Iterator<MapLibreMap.OnCameraMoveCanceledListener> it3 = copyOnWriteArrayList3.iterator();
                    while (it3.hasNext()) {
                        it3.next().onCameraMoveCanceled();
                    }
                    return;
                }
                if (i2 != 3) {
                    return;
                }
                CopyOnWriteArrayList<MapLibreMap.OnCameraIdleListener> copyOnWriteArrayList4 = cameraChangeDispatcher.onCameraIdle;
                if (cameraChangeDispatcher.idle) {
                    return;
                }
                cameraChangeDispatcher.idle = true;
                if (copyOnWriteArrayList4.isEmpty()) {
                    return;
                }
                Iterator<MapLibreMap.OnCameraIdleListener> it4 = copyOnWriteArrayList4.iterator();
                while (it4.hasNext()) {
                    it4.next().onCameraIdle();
                }
            }
        }

        public final void scheduleMessage(int i2) {
            CameraChangeDispatcher cameraChangeDispatcher = this.dispatcherWeakReference.get();
            if (cameraChangeDispatcher != null) {
                if (i2 == 0) {
                    boolean z2 = !cameraChangeDispatcher.idle && (hasMessages(3) || hasMessages(2));
                    removeMessages(3);
                    removeMessages(2);
                    if (z2) {
                        return;
                    }
                }
                Message message = new Message();
                message.what = i2;
                sendMessage(message);
            }
        }
    }

    public CameraChangeDispatcher() {
        CameraChangeHandler cameraChangeHandler = new CameraChangeHandler();
        cameraChangeHandler.dispatcherWeakReference = new WeakReference<>(this);
        this.handler = cameraChangeHandler;
        this.idle = true;
        this.onCameraMoveStarted = new CopyOnWriteArrayList<>();
        this.onCameraMoveCanceled = new CopyOnWriteArrayList<>();
        this.onCameraMove = new CopyOnWriteArrayList<>();
        this.onCameraIdle = new CopyOnWriteArrayList<>();
    }

    @Override // org.maplibre.android.maps.MapLibreMap.OnCameraIdleListener
    public final void onCameraIdle() {
        this.handler.scheduleMessage(3);
    }

    @Override // org.maplibre.android.maps.MapLibreMap.OnCameraMoveListener
    public final void onCameraMove() {
        this.handler.scheduleMessage(1);
    }

    @Override // org.maplibre.android.maps.MapLibreMap.OnCameraMoveCanceledListener
    public final void onCameraMoveCanceled() {
        this.handler.scheduleMessage(2);
    }

    @Override // org.maplibre.android.maps.MapLibreMap.OnCameraMoveStartedListener
    public final void onCameraMoveStarted(int i2) {
        this.moveStartedReason = i2;
        this.handler.scheduleMessage(0);
    }
}
