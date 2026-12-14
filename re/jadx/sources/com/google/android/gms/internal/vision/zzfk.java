package com.google.android.gms.internal.vision;

import com.google.protobuf.Extension;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class zzfk {
    private static volatile boolean zztf = false;
    private static volatile zzfk zzth;
    public final Map<zza, zzfy.zzf<?, ?>> zztj;
    private static final Class<?> zztg = zzei();
    static final zzfk zzti = new zzfk(0);

    public static final class zza {
        public final int number;
        public final Object object;

        public zza(int i2, zzhf zzhfVar) {
            this.object = zzhfVar;
            this.number = i2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.object == zzaVar.object && this.number == zzaVar.number;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }
    }

    public zzfk() {
        this.zztj = new HashMap();
    }

    public zzfk(int i2) {
        this.zztj = Collections.EMPTY_MAP;
    }

    public static zzfk zzeh() {
        return zzfw.zza(zzfk.class);
    }

    private static Class<?> zzei() {
        return Extension.class;
    }

    public static zzfk zzej() {
        return zzfj.zzef();
    }

    public static zzfk zzek() {
        return zzfj.zzeg();
    }

    public static zzfk zzel() {
        zzfk zzfkVarZzeh;
        zzfk zzfkVar = zzth;
        if (zzfkVar != null) {
            return zzfkVar;
        }
        synchronized (zzfk.class) {
            try {
                zzfkVarZzeh = zzth;
                if (zzfkVarZzeh == null) {
                    zzfkVarZzeh = zzfj.zzeh();
                    zzth = zzfkVarZzeh;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzfkVarZzeh;
    }
}
