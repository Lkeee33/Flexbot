package org.maplibre.android.http;

import android.content.res.AssetManager;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import org.maplibre.android.MapStrictMode;
import org.maplibre.android.log.Logger;

/* JADX INFO: loaded from: classes21.dex */
public final class LocalRequestTask extends AsyncTask<String, Void, byte[]> {
    private static final String TAG = "Mbgl-LocalRequestTask";
    public final AssetManager assets;
    public final NativeHttpRequest.AnonymousClass1 requestResponse;

    public LocalRequestTask(@NonNull AssetManager assetManager, NativeHttpRequest.AnonymousClass1 anonymousClass1) {
        this.assets = assetManager;
        this.requestResponse = anonymousClass1;
    }

    @Nullable
    private static byte[] loadFile(AssetManager assetManager, @NonNull String str) throws Throwable {
        byte[] bArr;
        InputStream inputStream = null;
        byte[] bArr2 = null;
        inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = assetManager.open(str);
                try {
                    bArr2 = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr2);
                    try {
                        inputStreamOpen.close();
                        return bArr2;
                    } catch (IOException e2) {
                        logFileError(e2);
                        return bArr2;
                    }
                } catch (IOException e3) {
                    e = e3;
                    byte[] bArr3 = bArr2;
                    inputStream = inputStreamOpen;
                    bArr = bArr3;
                    logFileError(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            logFileError(e4);
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            logFileError(e5);
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
                bArr = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void logFileError(Exception exc) {
        Logger.e(TAG, "Load file failed", exc);
        MapStrictMode.strictModeViolation("Load file failed", exc);
    }

    @Override // android.os.AsyncTask
    @Nullable
    public final byte[] doInBackground(String[] strArr) {
        return loadFile(this.assets, "integration/" + strArr[0].substring(8).replaceAll("%20", " ").replaceAll("%2c", ","));
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(@Nullable byte[] bArr) {
        NativeHttpRequest.AnonymousClass1 anonymousClass1;
        byte[] bArr2 = bArr;
        super.onPostExecute(bArr2);
        if (bArr2 == null || (anonymousClass1 = this.requestResponse) == null) {
            return;
        }
        NativeHttpRequest nativeHttpRequest = NativeHttpRequest.this;
        nativeHttpRequest.lock.lock();
        if (nativeHttpRequest.nativePtr != 0) {
            nativeHttpRequest.nativeOnResponse(200, null, null, null, null, null, null, bArr2);
        }
        nativeHttpRequest.lock.unlock();
    }
}
