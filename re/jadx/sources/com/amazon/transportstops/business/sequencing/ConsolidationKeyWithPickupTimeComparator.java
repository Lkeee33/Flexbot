package com.amazon.transportstops.business.sequencing;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes18.dex */
public class ConsolidationKeyWithPickupTimeComparator implements Comparator<ConsolidationKeyWithPickupTime>, Serializable {
    private static final long serialVersionUID = -6622244725012823279L;
    private final ConsolidationKeyComparator consolidationKeyComparator = new ConsolidationKeyComparator();

    private int comparePickupTimes(Long l2, Long l3) {
        if (l2 == null || l3 == null) {
            if (l2 != null) {
                return -1;
            }
            return l3 != null ? 1 : 0;
        }
        if (l2.longValue() == l3.longValue()) {
            return 0;
        }
        return l2.longValue() > l3.longValue() ? 1 : -1;
    }

    @Override // java.util.Comparator
    public int compare(ConsolidationKeyWithPickupTime consolidationKeyWithPickupTime, ConsolidationKeyWithPickupTime consolidationKeyWithPickupTime2) {
        int iCompare = this.consolidationKeyComparator.compare(consolidationKeyWithPickupTime.getConsolidationKey(), consolidationKeyWithPickupTime2.getConsolidationKey());
        return iCompare == 0 ? comparePickupTimes(consolidationKeyWithPickupTime.getActualPickupTime(), consolidationKeyWithPickupTime2.getActualPickupTime()) : iCompare;
    }
}
