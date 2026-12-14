package com.swmansion.worklets;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.proguard.annotations.DoNotStripAny;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes19.dex */
@DoNotStripAny
@SuppressLint({"MissingNativeLoadLibrary"})
public class ScriptBufferWrapper {

    @DoNotStrip
    private final HybridData mHybridData;

    public ScriptBufferWrapper(String str, AssetManager assetManager) {
        if (str.startsWith("file://")) {
            this.mHybridData = initHybridFromFile(str.substring(7));
        } else {
            if (str.startsWith("assets://")) {
                this.mHybridData = initHybridFromAssets(assetManager, str.substring(9));
                return;
            }
            try {
                this.mHybridData = initHybridFromString(downloadScript(str), str);
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    private static String downloadScript(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        try {
            return new String(httpURLConnection.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    private native HybridData initHybridFromAssets(AssetManager assetManager, String str);

    private native HybridData initHybridFromFile(String str);

    private native HybridData initHybridFromString(String str, String str2);

    private static byte[] readBytes(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }
}
