package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class PreviewRouteProvider {

    public static final class CppProxy extends PreviewRouteProvider {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_clearPreviews(long j2);

        private native void native_discardPreview(long j2, String str);

        private native void native_fetchBatchRoutes(long j2, BatchFetchRequest batchFetchRequest, BatchRoutesCallback batchRoutesCallback);

        private native String native_previewRoutes(long j2, RouteRequest routeRequest, PreviewRouteCallback previewRouteCallback);

        private native void native_promotePreview(long j2, String str);

        @Override // com.amazon.geo.client.navigation.PreviewRouteProvider
        public void clearPreviews() {
            native_clearPreviews(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.PreviewRouteProvider
        public void discardPreview(String str) {
            native_discardPreview(this.nativeRef, str);
        }

        @Override // com.amazon.geo.client.navigation.PreviewRouteProvider
        public void fetchBatchRoutes(BatchFetchRequest batchFetchRequest, BatchRoutesCallback batchRoutesCallback) {
            native_fetchBatchRoutes(this.nativeRef, batchFetchRequest, batchRoutesCallback);
        }

        @Override // com.amazon.geo.client.navigation.PreviewRouteProvider
        public String previewRoutes(RouteRequest routeRequest, PreviewRouteCallback previewRouteCallback) {
            return native_previewRoutes(this.nativeRef, routeRequest, previewRouteCallback);
        }

        @Override // com.amazon.geo.client.navigation.PreviewRouteProvider
        public void promotePreview(String str) {
            native_promotePreview(this.nativeRef, str);
        }
    }

    public abstract void clearPreviews();

    public abstract void discardPreview(String str);

    public abstract void fetchBatchRoutes(BatchFetchRequest batchFetchRequest, BatchRoutesCallback batchRoutesCallback);

    public abstract String previewRoutes(RouteRequest routeRequest, PreviewRouteCallback previewRouteCallback);

    public abstract void promotePreview(String str);
}
