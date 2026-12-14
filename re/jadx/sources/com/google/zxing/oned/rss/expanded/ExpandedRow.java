package com.google.zxing.oned.rss.expanded;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
public final class ExpandedRow {
    public final ArrayList pairs;
    public final int rowNumber;

    public ExpandedRow(ArrayList arrayList, int i2) {
        this.pairs = new ArrayList(arrayList);
        this.rowNumber = i2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ExpandedRow) && this.pairs.equals(((ExpandedRow) obj).pairs);
    }

    public final int hashCode() {
        return this.pairs.hashCode() ^ Boolean.FALSE.hashCode();
    }

    public final String toString() {
        return SavedStateReader$$ExternalSyntheticOutline0.m(new StringBuilder("{ "), this.pairs, " }");
    }
}
