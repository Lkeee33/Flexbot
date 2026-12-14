package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.accesspointdxcore.modules.odin.model.SlotPreference;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public class RecommenderInitData {
    private Long maxSlotDimensionId;
    private Map<SlotPreference, Integer> slotPreferenceToKeepAsideCount;
    private Map<String, List<String>> slotToExpectedDeliveryPackages;
    private Map<String, List<String>> slotToPreviouslyDeliveredPackages;

    public static class RecommenderInitDataBuilder {
        private Long maxSlotDimensionId;
        private Map<SlotPreference, Integer> slotPreferenceToKeepAsideCount;
        private Map<String, List<String>> slotToExpectedDeliveryPackages;
        private Map<String, List<String>> slotToPreviouslyDeliveredPackages;

        public RecommenderInitData build() {
            return new RecommenderInitData(this.maxSlotDimensionId, this.slotPreferenceToKeepAsideCount, this.slotToPreviouslyDeliveredPackages, this.slotToExpectedDeliveryPackages);
        }

        public RecommenderInitDataBuilder maxSlotDimensionId(Long l2) {
            if (l2 == null) {
                throw new NullPointerException("maxSlotDimensionId is marked non-null but is null");
            }
            this.maxSlotDimensionId = l2;
            return this;
        }

        public RecommenderInitDataBuilder slotPreferenceToKeepAsideCount(Map<SlotPreference, Integer> map) {
            this.slotPreferenceToKeepAsideCount = map;
            return this;
        }

        public RecommenderInitDataBuilder slotToExpectedDeliveryPackages(Map<String, List<String>> map) {
            this.slotToExpectedDeliveryPackages = map;
            return this;
        }

        public RecommenderInitDataBuilder slotToPreviouslyDeliveredPackages(Map<String, List<String>> map) {
            this.slotToPreviouslyDeliveredPackages = map;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RecommenderInitData.RecommenderInitDataBuilder(maxSlotDimensionId=");
            sb.append(this.maxSlotDimensionId);
            sb.append(", slotPreferenceToKeepAsideCount=");
            sb.append(this.slotPreferenceToKeepAsideCount);
            sb.append(", slotToPreviouslyDeliveredPackages=");
            sb.append(this.slotToPreviouslyDeliveredPackages);
            sb.append(", slotToExpectedDeliveryPackages=");
            return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.slotToExpectedDeliveryPackages, sb);
        }
    }

    public RecommenderInitData(Long l2, Map<SlotPreference, Integer> map, Map<String, List<String>> map2, Map<String, List<String>> map3) {
        if (l2 == null) {
            throw new NullPointerException("maxSlotDimensionId is marked non-null but is null");
        }
        this.maxSlotDimensionId = l2;
        this.slotPreferenceToKeepAsideCount = map;
        this.slotToPreviouslyDeliveredPackages = map2;
        this.slotToExpectedDeliveryPackages = map3;
    }

    public static RecommenderInitDataBuilder builder() {
        return new RecommenderInitDataBuilder();
    }

    public Long getMaxSlotDimensionId() {
        return this.maxSlotDimensionId;
    }

    public Map<SlotPreference, Integer> getSlotPreferenceToKeepAsideCount() {
        return this.slotPreferenceToKeepAsideCount;
    }

    public Map<String, List<String>> getSlotToExpectedDeliveryPackages() {
        return this.slotToExpectedDeliveryPackages;
    }

    public Map<String, List<String>> getSlotToPreviouslyDeliveredPackages() {
        return this.slotToPreviouslyDeliveredPackages;
    }
}
