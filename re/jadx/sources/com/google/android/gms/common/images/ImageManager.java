package com.google.android.gms.common.images;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.internal.base.zam;
import com.google.android.gms.internal.base.zas;
import com.google.android.gms.internal.base.zat;
import com.google.android.gms.internal.base.zau;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class ImageManager {
    private static final Object zaa = new Object();
    private static HashSet zab = new HashSet();
    private static ImageManager zac;
    public final Context zad;
    public final zau zae = new zau(Looper.getMainLooper());
    public final ExecutorService zaf;
    public final zam zag;
    public final HashMap zah;
    public final HashMap zai;
    public final HashMap zaj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    @KeepName
    public final class ImageReceiver extends ResultReceiver {
        public static /* bridge */ /* synthetic */ ArrayList zaa(ImageReceiver imageReceiver) {
            imageReceiver.getClass();
            return null;
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i2, Bundle bundle) {
            null.zaf.execute(new zaa((ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }
    }

    public ImageManager(Context context) {
        this.zad = context.getApplicationContext();
        ((zas) zat.zaa()).getClass();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.zaf = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.zag = new zam();
        this.zah = new HashMap();
        this.zai = new HashMap();
        this.zaj = new HashMap();
    }

    @NonNull
    public static ImageManager create(@NonNull Context context) {
        if (zac == null) {
            zac = new ImageManager(context);
        }
        return zac;
    }
}
