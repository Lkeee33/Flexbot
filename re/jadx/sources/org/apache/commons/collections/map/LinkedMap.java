package org.apache.commons.collections.map;

import java.io.Serializable;

/* JADX INFO: loaded from: classes20.dex */
public class LinkedMap extends AbstractLinkedMap implements Serializable, Cloneable {
    private static final long serialVersionUID = 9077234323521161066L;

    public LinkedMap() {
        this.loadFactor = 0.75f;
        this.data = new AbstractHashedMap.HashEntry[16];
        this.threshold = 12;
        init();
    }

    public LinkedMap(int i2) {
        int i3 = 1;
        if (i2 < 1) {
            throw new IllegalArgumentException("Initial capacity must be greater than 0");
        }
        if (Float.isNaN(0.75f)) {
            throw new IllegalArgumentException("Load factor must be greater than 0");
        }
        this.loadFactor = 0.75f;
        int i4 = 1073741824;
        if (i2 <= 1073741824) {
            while (i3 < i2) {
                i3 <<= 1;
            }
            if (i3 <= 1073741824) {
                i4 = i3;
            }
        }
        this.threshold = (int) (i4 * 0.75f);
        this.data = new AbstractHashedMap.HashEntry[i4];
        init();
    }
}
