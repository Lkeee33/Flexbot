package com.amazon.accesspointdxcore.modules.odin.recommender.model;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class RecommendSlotForPackageResponse {
    private String moduleIdToDisconnect;
    private List<String> packagesInSlot;
    private List<String> packagesToBeConsolidated;
    private List<String> packagesToBeDeconsolidated;
    private String slotId;

    public static class RecommendSlotForPackageResponseBuilder {
        private String moduleIdToDisconnect;
        private List<String> packagesInSlot;
        private List<String> packagesToBeConsolidated;
        private List<String> packagesToBeDeconsolidated;
        private String slotId;

        public RecommendSlotForPackageResponse build() {
            return new RecommendSlotForPackageResponse(this.slotId, this.packagesInSlot, this.packagesToBeConsolidated, this.packagesToBeDeconsolidated, this.moduleIdToDisconnect);
        }

        public RecommendSlotForPackageResponseBuilder moduleIdToDisconnect(String str) {
            this.moduleIdToDisconnect = str;
            return this;
        }

        public RecommendSlotForPackageResponseBuilder packagesInSlot(List<String> list) {
            this.packagesInSlot = list;
            return this;
        }

        public RecommendSlotForPackageResponseBuilder packagesToBeConsolidated(List<String> list) {
            this.packagesToBeConsolidated = list;
            return this;
        }

        public RecommendSlotForPackageResponseBuilder packagesToBeDeconsolidated(List<String> list) {
            this.packagesToBeDeconsolidated = list;
            return this;
        }

        public RecommendSlotForPackageResponseBuilder slotId(String str) {
            if (str == null) {
                throw new NullPointerException("slotId is marked non-null but is null");
            }
            this.slotId = str;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RecommendSlotForPackageResponse.RecommendSlotForPackageResponseBuilder(slotId=");
            sb.append(this.slotId);
            sb.append(", packagesInSlot=");
            sb.append(this.packagesInSlot);
            sb.append(", packagesToBeConsolidated=");
            sb.append(this.packagesToBeConsolidated);
            sb.append(", packagesToBeDeconsolidated=");
            sb.append(this.packagesToBeDeconsolidated);
            sb.append(", moduleIdToDisconnect=");
            return G$$ExternalSyntheticOutline0.m(sb, this.moduleIdToDisconnect, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public RecommendSlotForPackageResponse(String str, List<String> list, List<String> list2, List<String> list3, String str2) {
        if (str == null) {
            throw new NullPointerException("slotId is marked non-null but is null");
        }
        this.slotId = str;
        this.packagesInSlot = list;
        this.packagesToBeConsolidated = list2;
        this.packagesToBeDeconsolidated = list3;
        this.moduleIdToDisconnect = str2;
    }

    public static RecommendSlotForPackageResponseBuilder builder() {
        return new RecommendSlotForPackageResponseBuilder();
    }

    public String getModuleIdToDisconnect() {
        return this.moduleIdToDisconnect;
    }

    public List<String> getPackagesInSlot() {
        return this.packagesInSlot;
    }

    public List<String> getPackagesToBeConsolidated() {
        return this.packagesToBeConsolidated;
    }

    public List<String> getPackagesToBeDeconsolidated() {
        return this.packagesToBeDeconsolidated;
    }

    public String getSlotId() {
        return this.slotId;
    }

    public String toString() {
        return "RecommendSlotForPackageResponse(slotId=" + getSlotId() + ", packagesInSlot=" + getPackagesInSlot() + ", packagesToBeConsolidated=" + getPackagesToBeConsolidated() + ", packagesToBeDeconsolidated=" + getPackagesToBeDeconsolidated() + ", moduleIdToDisconnect=" + getModuleIdToDisconnect() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
