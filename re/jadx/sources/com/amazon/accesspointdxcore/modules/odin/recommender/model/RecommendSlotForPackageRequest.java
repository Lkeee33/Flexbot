package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class RecommendSlotForPackageRequest {
    private OverrideSlotType overrideSlotType;
    private String scannableId;

    public static class RecommendSlotForPackageRequestBuilder {
        private OverrideSlotType overrideSlotType;
        private String scannableId;

        public RecommendSlotForPackageRequest build() {
            return new RecommendSlotForPackageRequest(this.scannableId, this.overrideSlotType);
        }

        public RecommendSlotForPackageRequestBuilder overrideSlotType(OverrideSlotType overrideSlotType) {
            this.overrideSlotType = overrideSlotType;
            return this;
        }

        public RecommendSlotForPackageRequestBuilder scannableId(String str) {
            if (str == null) {
                throw new NullPointerException("scannableId is marked non-null but is null");
            }
            this.scannableId = str;
            return this;
        }

        public String toString() {
            return "RecommendSlotForPackageRequest.RecommendSlotForPackageRequestBuilder(scannableId=" + this.scannableId + ", overrideSlotType=" + this.overrideSlotType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public RecommendSlotForPackageRequest(String str, OverrideSlotType overrideSlotType) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        this.scannableId = str;
        this.overrideSlotType = overrideSlotType;
    }

    public static RecommendSlotForPackageRequestBuilder builder() {
        return new RecommendSlotForPackageRequestBuilder();
    }

    public OverrideSlotType getOverrideSlotType() {
        return this.overrideSlotType;
    }

    public String getScannableId() {
        return this.scannableId;
    }
}
