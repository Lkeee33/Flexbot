package org.maplibre.android.maps;

import java.util.HashMap;

/* JADX INFO: loaded from: classes21.dex */
public final class IconManager {
    public final HashMap iconMap = new HashMap();
    public final NativeMap nativeMap;

    public IconManager(NativeMap nativeMap) {
        this.nativeMap = nativeMap;
    }

    public final void iconCleanup() {
        HashMap map = this.iconMap;
        Integer num = (Integer) map.get(null);
        if (num != null) {
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                throw null;
            }
            map.put(null, Integer.valueOf(iIntValue));
        }
    }
}
