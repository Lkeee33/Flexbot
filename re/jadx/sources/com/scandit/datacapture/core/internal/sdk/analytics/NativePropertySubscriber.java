package com.scandit.datacapture.core.internal.sdk.analytics;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativePropertySubscriber {

    @DjinniGenerated
    public static final class CppProxy extends NativePropertySubscriber {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_onPropertyChanged(long j2, JSONObject jSONObject);

        @Override // com.scandit.datacapture.core.internal.sdk.analytics.NativePropertySubscriber
        public void onPropertyChanged(JSONObject jSONObject) {
            native_onPropertyChanged(this.nativeRef, jSONObject);
        }
    }

    public abstract void onPropertyChanged(JSONObject jSONObject);
}
