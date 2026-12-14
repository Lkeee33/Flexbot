package com.amazon.weblab.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabData.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabTreatmentResult;", "", "result", "Lcom/amazon/weblab/util/AmazonWeblabResult;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "(Lcom/amazon/weblab/util/AmazonWeblabResult;I)V", "getResult", "()Lcom/amazon/weblab/util/AmazonWeblabResult;", "setResult", "(Lcom/amazon/weblab/util/AmazonWeblabResult;)V", "getTreatment", "()I", "setTreatment", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabTreatmentResult {
    private AmazonWeblabResult result;
    private int treatment;

    public AmazonWeblabTreatmentResult(AmazonWeblabResult result, int i2) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.treatment = i2;
    }

    public static /* synthetic */ AmazonWeblabTreatmentResult copy$default(AmazonWeblabTreatmentResult amazonWeblabTreatmentResult, AmazonWeblabResult amazonWeblabResult, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            amazonWeblabResult = amazonWeblabTreatmentResult.result;
        }
        if ((i3 & 2) != 0) {
            i2 = amazonWeblabTreatmentResult.treatment;
        }
        return amazonWeblabTreatmentResult.copy(amazonWeblabResult, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTreatment() {
        return this.treatment;
    }

    public final AmazonWeblabTreatmentResult copy(AmazonWeblabResult result, int treatment) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new AmazonWeblabTreatmentResult(result, treatment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabTreatmentResult)) {
            return false;
        }
        AmazonWeblabTreatmentResult amazonWeblabTreatmentResult = (AmazonWeblabTreatmentResult) other;
        return Intrinsics.areEqual(this.result, amazonWeblabTreatmentResult.result) && this.treatment == amazonWeblabTreatmentResult.treatment;
    }

    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    public final int getTreatment() {
        return this.treatment;
    }

    public int hashCode() {
        return Integer.hashCode(this.treatment) + (this.result.hashCode() * 31);
    }

    public final void setResult(AmazonWeblabResult amazonWeblabResult) {
        Intrinsics.checkNotNullParameter(amazonWeblabResult, "<set-?>");
        this.result = amazonWeblabResult;
    }

    public final void setTreatment(int i2) {
        this.treatment = i2;
    }

    public String toString() {
        return "AmazonWeblabTreatmentResult(result=" + this.result + ", treatment=" + this.treatment + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
