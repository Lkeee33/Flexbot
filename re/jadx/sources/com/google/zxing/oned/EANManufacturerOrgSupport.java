package com.google.zxing.oned;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public final class EANManufacturerOrgSupport {
    public final ArrayList ranges = new ArrayList();
    public final ArrayList countryIdentifiers = new ArrayList();

    public final void add(int[] iArr, String str) {
        this.ranges.add(iArr);
        this.countryIdentifiers.add(str);
    }
}
