package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class RecommendPickupSequenceResponse {
    private List<String> scannableIds;

    public static class RecommendPickupSequenceResponseBuilder {
        private List<String> scannableIds;

        public RecommendPickupSequenceResponse build() {
            return new RecommendPickupSequenceResponse(this.scannableIds);
        }

        public RecommendPickupSequenceResponseBuilder scannableIds(List<String> list) {
            this.scannableIds = list;
            return this;
        }

        public String toString() {
            return D$$ExternalSyntheticOutline0.m(new StringBuilder("RecommendPickupSequenceResponse.RecommendPickupSequenceResponseBuilder(scannableIds="), this.scannableIds, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public RecommendPickupSequenceResponse(List<String> list) {
        this.scannableIds = list;
    }

    public static RecommendPickupSequenceResponseBuilder builder() {
        return new RecommendPickupSequenceResponseBuilder();
    }

    public List<String> getScannableIds() {
        return this.scannableIds;
    }
}
