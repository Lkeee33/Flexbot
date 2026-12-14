package com.google.android.play.core.splitcompat;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzn {
    private static final Pattern zza = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    public final zze zzb;

    public zzn(zze zzeVar) throws IOException {
        this.zzb = zzeVar;
    }

    public static /* bridge */ /* synthetic */ Set zza(zzn zznVar, Set set, zzt zztVar, ZipFile zipFile) throws IOException {
        HashSet hashSet = new HashSet();
        zznVar.zzf(zztVar, set, new zzj(hashSet, zztVar, zipFile));
        return hashSet;
    }

    @RequiresApi(21)
    private static void zze(zzt zztVar, zzk zzkVar) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(zztVar.zza());
            try {
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = zza.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new zzm(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        for (zzm zzmVar : (Set) map.get(str)) {
                            String str2 = zzmVar.zza;
                            if (!map2.containsKey(str2)) {
                                map2.put(str2, zzmVar);
                            }
                        }
                    }
                }
                zzkVar.zza(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e2) {
                e = e2;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                    }
                }
                throw e;
            }
        } catch (IOException e4) {
            e = e4;
            zipFile = null;
        }
    }

    @Nullable
    @RequiresApi(21)
    public final HashSet zzb(zzt zztVar) throws IllegalAccessException, IOException, InvocationTargetException {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        HashSet hashSet = new HashSet();
        zze(zztVar, new zzh(this, zztVar, hashSet, atomicBoolean));
        if (atomicBoolean.get()) {
            return hashSet;
        }
        return null;
    }

    @RequiresApi(21)
    public final HashSet zzc() throws IllegalAccessException, IOException, InvocationTargetException {
        zze zzeVar = this.zzb;
        HashSet<zzt> hashSetZzj = zzeVar.zzj();
        ArrayList<String> arrayList = new ArrayList();
        File[] fileArrListFiles = zzeVar.zzr().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        for (String str : arrayList) {
            Iterator it = hashSetZzj.iterator();
            do {
                if (!it.hasNext()) {
                    Log.i("SplitCompat", "NativeLibraryExtractor: extracted split '" + str + "' has no corresponding split; deleting");
                    zze.zzl(zzeVar.zzs(str));
                    break;
                }
            } while (!((zzt) it.next()).zzb().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (zzt zztVar : hashSetZzj) {
            HashSet hashSet2 = new HashSet();
            zze(zztVar, new zzi(this, hashSet2, zztVar));
            String strZzb = zztVar.zzb();
            HashSet<File> hashSet3 = new HashSet();
            File[] fileArrListFiles2 = zzeVar.zzs(strZzb).listFiles();
            if (fileArrListFiles2 != null) {
                for (File file2 : fileArrListFiles2) {
                    if (file2.isFile()) {
                        hashSet3.add(file2);
                    }
                }
            }
            for (File file3 : hashSet3) {
                if (!hashSet2.contains(file3)) {
                    String absolutePath = file3.getAbsolutePath();
                    String strZzb2 = zztVar.zzb();
                    String absolutePath2 = zztVar.zza().getAbsolutePath();
                    StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NativeLibraryExtractor: file '", absolutePath, "' found in split '", strZzb2, "' that is not in the split file '");
                    sbM.append(absolutePath2);
                    sbM.append("'; removing");
                    Log.i("SplitCompat", sbM.toString());
                    if (!file3.getParentFile().getParentFile().equals(zzeVar.zzr())) {
                        throw new IllegalStateException("File to remove is not a native library");
                    }
                    zze.zzl(file3);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public final void zzf(zzt zztVar, Set set, zzl zzlVar) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzm zzmVar = (zzm) it.next();
            File fileZzc = this.zzb.zzc(zztVar.zzb(), zzmVar.zza);
            boolean z2 = false;
            if (fileZzc.exists() && fileZzc.length() == zzmVar.zzb.getSize() && zze.zzp(fileZzc)) {
                z2 = true;
            }
            zzlVar.zza(zzmVar, fileZzc, z2);
        }
    }
}
