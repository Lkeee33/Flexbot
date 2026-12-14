package org.apache.commons.collections.keyvalue;

import org.apache.commons.collections.KeyValue;
import org.apache.commons.collections.map.ListOrderedMap;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractKeyValue implements KeyValue {
    public Object key;

    @Override // org.apache.commons.collections.KeyValue
    public final Object getKey() {
        return this.key;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.key);
        stringBuffer.append('=');
        stringBuffer.append(((ListOrderedMap.ListOrderedMapEntry) this).getValue());
        return stringBuffer.toString();
    }
}
