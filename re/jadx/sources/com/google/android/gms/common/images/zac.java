package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zam;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zac implements Runnable {

    @Nullable
    public final Bitmap zac;
    public final CountDownLatch zad;

    public zac(@Nullable Bitmap bitmap, CountDownLatch countDownLatch) {
        this.zac = bitmap;
        this.zad = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("OnBitmapLoadedRunnable must be executed in the main thread");
        Bitmap bitmap = this.zac;
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) null.zai.remove(null);
        if (imageReceiver != null) {
            ArrayList arrayListZaa = ImageManager.ImageReceiver.zaa(imageReceiver);
            int size = arrayListZaa.size();
            for (int i2 = 0; i2 < size; i2++) {
                zag zagVar = (zag) arrayListZaa.get(i2);
                Bitmap bitmap2 = this.zac;
                if (bitmap2 == null || bitmap == null) {
                    null.zaj.put(null, Long.valueOf(SystemClock.elapsedRealtime()));
                    Context unused = null.zad;
                    zam unused2 = null.zag;
                    zagVar.zaa();
                } else {
                    Context context = null.zad;
                    zagVar.getClass();
                    Asserts.checkNotNull(bitmap2);
                    new BitmapDrawable(context.getResources(), bitmap2);
                    zagVar.zaa();
                }
                null.zah.remove(zagVar);
            }
        }
        this.zad.countDown();
        synchronized (ImageManager.zaa) {
            ImageManager.zab.remove(null);
        }
    }
}
