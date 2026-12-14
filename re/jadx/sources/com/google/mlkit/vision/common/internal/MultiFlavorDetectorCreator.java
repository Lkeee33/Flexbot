package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class MultiFlavorDetectorCreator {
    public final HashMap zza = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
    public static class Registration {
    }

    public MultiFlavorDetectorCreator(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((Registration) it.next()).getClass();
            if (!this.zza.containsKey(null) || ((Integer) Preconditions.checkNotNull((Integer) map.get(null))).intValue() <= 0) {
                this.zza.put(null, null);
                map.put(null, 0);
            }
        }
    }

    @NonNull
    public static synchronized MultiFlavorDetectorCreator getInstance() {
        return (MultiFlavorDetectorCreator) MlKitContext.getInstance().get(MultiFlavorDetectorCreator.class);
    }
}
