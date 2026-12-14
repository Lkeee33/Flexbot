package org.maplibre.android.http;

import androidx.annotation.Keep;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Call;
import org.maplibre.android.MapLibre;
import org.maplibre.android.ModuleProviderImpl;
import org.maplibre.android.module.http.HttpRequestImpl;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public class NativeHttpRequest implements HttpResponder {
    private final HttpRequest httpRequest;
    private final ReentrantLock lock;

    @Keep
    private long nativePtr;

    /* JADX INFO: renamed from: org.maplibre.android.http.NativeHttpRequest$1, reason: invalid class name */
    public class AnonymousClass1 {
        public AnonymousClass1() {
        }
    }

    @Keep
    private NativeHttpRequest(long j2, String str, String str2, String str3, String str4, boolean z2) {
        ((ModuleProviderImpl) MapLibre.getModuleProvider()).getClass();
        HttpRequestImpl httpRequestImpl = new HttpRequestImpl();
        this.httpRequest = httpRequestImpl;
        this.lock = new ReentrantLock();
        this.nativePtr = j2;
        if (str.startsWith("local://")) {
            executeLocalRequest(str);
        } else {
            httpRequestImpl.executeRequest(this, str, str2, str3, str4, z2);
        }
    }

    private void executeLocalRequest(String str) {
        new LocalRequestTask(MapLibre.getApplicationContext().getAssets(), new AnonymousClass1()).execute(str);
    }

    @Keep
    private native void nativeOnFailure(int i2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @Keep
    public native void nativeOnResponse(int i2, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr);

    public void cancel() {
        HttpRequestImpl httpRequestImpl = (HttpRequestImpl) this.httpRequest;
        Call call = httpRequestImpl.call;
        if (call != null) {
            HttpLogger.log(3, "[HTTP] This request was cancelled (" + call.request().url + "). This is expected for tiles that were being prefetched but are no longer needed for the map to render.");
            httpRequestImpl.call.cancel();
        }
        this.lock.lock();
        this.nativePtr = 0L;
        this.lock.unlock();
    }

    @Override // org.maplibre.android.http.HttpResponder
    public void handleFailure(int i2, String str) {
        this.lock.lock();
        if (this.nativePtr != 0) {
            nativeOnFailure(i2, str);
        }
        this.lock.unlock();
    }

    @Override // org.maplibre.android.http.HttpResponder
    public void onResponse(int i2, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr) {
        this.lock.lock();
        if (this.nativePtr != 0) {
            nativeOnResponse(i2, str, str2, str3, str4, str5, str6, bArr);
        }
        this.lock.unlock();
    }
}
