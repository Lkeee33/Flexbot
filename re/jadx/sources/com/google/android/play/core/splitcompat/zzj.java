package com.google.android.play.core.splitcompat;

import android.util.Log;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzj implements zzl {
    public final /* synthetic */ HashSet zza;
    public final /* synthetic */ zzt zzb;
    public final /* synthetic */ ZipFile zzc;

    public zzj(HashSet hashSet, zzt zztVar, ZipFile zipFile) {
        this.zza = hashSet;
        this.zzb = zztVar;
        this.zzc = zipFile;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.play.core.splitcompat.zzl
    public final void zza(zzm zzmVar, File file, boolean z2) throws IllegalAccessException, IOException, InvocationTargetException {
        this.zza.add(file);
        if (z2) {
            return;
        }
        zzt zztVar = this.zzb;
        String strZzb = zztVar.zzb();
        String str = zzmVar.zza;
        ZipEntry zipEntry = zzmVar.zzb;
        String absolutePath = zztVar.zza().getAbsolutePath();
        String name = zipEntry.getName();
        String absolutePath2 = file.getAbsolutePath();
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NativeLibraryExtractor: split '", strZzb, "' has native library '", str, "' that does not exist; extracting from '");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, absolutePath, "!", name, "' to '");
        sbM.append(absolutePath2);
        sbM.append("'");
        Log.i("SplitCompat", sbM.toString());
        byte[] bArr = new byte[4096];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = this.zzc.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                zze.zzm(file);
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th4;
        }
    }
}
