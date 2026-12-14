package com.amazon.accesspointdxcore.modules.odin.recommender.model.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public class SlotTypeCounter {
    private Map<SlotType, Integer> slotTypeToCount;

    public SlotTypeCounter() {
        this.slotTypeToCount = new HashMap();
    }

    public SlotTypeCounter(SlotTypeCounter slotTypeCounter) {
        this.slotTypeToCount = new HashMap(slotTypeCounter.getSlotTypeToCount());
    }

    private void setSlotTypeCount(SlotType slotType, int i2) {
        this.slotTypeToCount.put(slotType, Integer.valueOf(i2));
    }

    public void addSlotType(SlotType slotType) {
        if (slotType == null) {
            throw new NullPointerException("slotType is marked non-null but is null");
        }
        addSlotType(slotType, 1);
    }

    public void addSlotType(SlotType slotType, int i2) {
        if (slotType == null) {
            throw new NullPointerException("slotType is marked non-null but is null");
        }
        this.slotTypeToCount.put(slotType, Integer.valueOf(getCountBySlotType(slotType) + i2));
    }

    public void adjust(SlotTypeCounter slotTypeCounter) {
        for (Map.Entry<SlotType, Integer> entry : slotTypeCounter.getSlotTypeToCount().entrySet()) {
            SlotType key = entry.getKey();
            int countBySlotType = getCountBySlotType(key);
            if (countBySlotType > 0) {
                setSlotTypeCount(key, Math.max(0, countBySlotType - entry.getValue().intValue()));
            }
        }
    }

    public int getCountBySlotType(SlotType slotType) {
        if (slotType == null) {
            throw new NullPointerException("slotType is marked non-null but is null");
        }
        if (this.slotTypeToCount.containsKey(slotType)) {
            return this.slotTypeToCount.get(slotType).intValue();
        }
        return 0;
    }

    public Map<SlotType, Integer> getSlotTypeToCount() {
        return this.slotTypeToCount;
    }

    public int getTotalCount() {
        Iterator<Map.Entry<SlotType, Integer>> it = this.slotTypeToCount.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().getValue().intValue();
        }
        return iIntValue;
    }

    public String toString() {
        return "SlotTypeCounter(slotTypeToCount=" + getSlotTypeToCount() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
