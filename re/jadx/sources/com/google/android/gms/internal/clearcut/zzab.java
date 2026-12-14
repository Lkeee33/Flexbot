package com.google.android.gms.internal.clearcut;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class zzab {
    private static final ConcurrentHashMap<Uri, zzab> zzde = new ConcurrentHashMap<>();
    private static final String[] zzdl = {"key", "value"};
    public final Uri uri;
    public final ContentResolver zzdf;
    public volatile HashMap zzdi;
    public final Object zzdh = new Object();
    public final Object zzdj = new Object();

    @GuardedBy("listenersLock")
    public final ArrayList zzdk = new ArrayList();
    public final zzac zzdg = new zzac(this);

    public zzab(ContentResolver contentResolver, Uri uri) {
        this.zzdf = contentResolver;
        this.uri = uri;
    }

    public static zzab zza(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, zzab> concurrentHashMap = zzde;
        zzab zzabVar = concurrentHashMap.get(uri);
        if (zzabVar != null) {
            return zzabVar;
        }
        zzab zzabVar2 = new zzab(contentResolver, uri);
        zzab zzabVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, zzabVar2);
        if (zzabVarPutIfAbsent != null) {
            return zzabVarPutIfAbsent;
        }
        zzabVar2.zzdf.registerContentObserver(zzabVar2.uri, false, zzabVar2.zzdg);
        return zzabVar2;
    }

    public static void zza(zzab zzabVar) {
        synchronized (zzabVar.zzdj) {
            try {
                Iterator it = zzabVar.zzdk.iterator();
                while (it.hasNext()) {
                    ((zzad) it.next()).zzk();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashMap zzi() {
        try {
            HashMap map = new HashMap();
            Cursor cursorQuery = this.zzdf.query(this.uri, zzdl, null, null, null);
            if (cursorQuery == null) {
                return map;
            }
            while (cursorQuery.moveToNext()) {
                try {
                    map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
            return map;
        } catch (SQLiteException | SecurityException unused) {
            Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
            return null;
        }
    }
}
