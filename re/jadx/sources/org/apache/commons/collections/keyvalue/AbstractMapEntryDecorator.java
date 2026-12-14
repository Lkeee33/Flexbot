package org.apache.commons.collections.keyvalue;

import java.util.Map;
import org.apache.commons.collections.KeyValue;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractMapEntryDecorator implements Map.Entry, KeyValue {
    public final Map.Entry entry;

    public AbstractMapEntryDecorator(Map.Entry entry) {
        if (entry == null) {
            throw new IllegalArgumentException("Map Entry must not be null");
        }
        this.entry = entry;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.entry.equals(obj);
    }

    @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
    public final Object getKey() {
        return this.entry.getKey();
    }

    @Override // java.util.Map.Entry, org.apache.commons.collections.KeyValue
    public final Object getValue() {
        return this.entry.getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.entry.hashCode();
    }

    public final String toString() {
        return this.entry.toString();
    }
}
