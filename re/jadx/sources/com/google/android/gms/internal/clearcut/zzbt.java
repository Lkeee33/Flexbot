package com.google.android.gms.internal.clearcut;

import com.google.protobuf.Extension;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class zzbt {
    private static volatile boolean zzgm = false;
    private static final Class<?> zzgn = zzam();
    static final zzbt zzgo = new zzbt(0);
    public final Map<Object, zzcg.zzf<?, ?>> zzgp;

    public zzbt() {
        new HashMap();
    }

    public zzbt(int i2) {
        this.zzgp = Collections.EMPTY_MAP;
    }

    private static Class<?> zzam() {
        return Extension.class;
    }

    public static zzbt zzan() {
        return zzbs.zzal();
    }
}
