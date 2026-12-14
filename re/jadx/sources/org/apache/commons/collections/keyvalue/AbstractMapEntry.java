package org.apache.commons.collections.keyvalue;

import java.util.Map;
import org.apache.commons.collections.map.ListOrderedMap;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractMapEntry extends AbstractKeyValue implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.key;
        if (obj2 == null) {
            zEquals = entry.getKey() == null;
        } else {
            zEquals = obj2.equals(entry.getKey());
        }
        if (zEquals) {
            ListOrderedMap.ListOrderedMapEntry listOrderedMapEntry = (ListOrderedMap.ListOrderedMapEntry) this;
            if (listOrderedMapEntry.getValue() == null) {
                zEquals2 = entry.getValue() == null;
            } else {
                zEquals2 = listOrderedMapEntry.getValue().equals(entry.getValue());
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.key;
        ListOrderedMap.ListOrderedMapEntry listOrderedMapEntry = (ListOrderedMap.ListOrderedMapEntry) this;
        return (obj == null ? 0 : obj.hashCode()) ^ (listOrderedMapEntry.getValue() != null ? listOrderedMapEntry.getValue().hashCode() : 0);
    }
}
