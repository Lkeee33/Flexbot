package com.amazon.accesspointdxcore.model.odin.requests;

/* JADX INFO: loaded from: classes22.dex */
public class GeneratePackagePickUpSequenceRequest implements OdinRequest {
    private Boolean isManualCorrection;

    public GeneratePackagePickUpSequenceRequest(Boolean bool) {
        if (bool == null) {
            throw new NullPointerException("isManualCorrection is marked non-null but is null");
        }
        this.isManualCorrection = bool;
    }

    public Boolean getIsManualCorrection() {
        return this.isManualCorrection;
    }
}
