package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zaa implements Runnable {

    @Nullable
    public final ParcelFileDescriptor zac;

    public zaa(@Nullable ParcelFileDescriptor parcelFileDescriptor) {
        this.zac = parcelFileDescriptor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapDecodeFileDescriptor;
        Asserts.checkNotMainThread("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        ParcelFileDescriptor parcelFileDescriptor = this.zac;
        if (parcelFileDescriptor != null) {
            try {
                bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
            } catch (OutOfMemoryError e2) {
                Log.e("ImageManager", "OOM while loading bitmap for uri: ".concat("null"), e2);
                bitmapDecodeFileDescriptor = null;
            }
            try {
                parcelFileDescriptor.close();
            } catch (IOException e3) {
                Log.e("ImageManager", "closed failed", e3);
            }
        } else {
            bitmapDecodeFileDescriptor = null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        null.zae.post(new zac(bitmapDecodeFileDescriptor, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Log.w("ImageManager", "Latch interrupted while posting ".concat("null"));
        }
    }
}
