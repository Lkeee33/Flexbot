package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzia extends zzhz {
    @Override // com.google.android.gms.internal.vision.zzhz
    public final void zzci() {
        if (!this.zztn) {
            for (int i2 = 0; i2 < this.zzaaf.size(); i2++) {
                Map.Entry entryZzbp = zzbp(i2);
                ((zzfr) entryZzbp.getKey()).getClass();
                entryZzbp.setValue(Collections.unmodifiableList((List) entryZzbp.getValue()));
            }
            for (Map.Entry entry : zzgv()) {
                ((zzfr) entry.getKey()).getClass();
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        super.zzci();
    }
}
