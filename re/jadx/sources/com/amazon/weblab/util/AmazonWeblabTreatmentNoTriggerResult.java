package com.amazon.weblab.util;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabData.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabTreatmentNoTriggerResult;", "", "result", "Lcom/amazon/weblab/util/AmazonWeblabResult;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "tokenDoNotUse", "", "(Lcom/amazon/weblab/util/AmazonWeblabResult;I[B)V", "getResult", "()Lcom/amazon/weblab/util/AmazonWeblabResult;", "setResult", "(Lcom/amazon/weblab/util/AmazonWeblabResult;)V", "getTokenDoNotUse", "()[B", "setTokenDoNotUse", "([B)V", "getTreatment", "()I", "setTreatment", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabTreatmentNoTriggerResult {
    private AmazonWeblabResult result;
    private byte[] tokenDoNotUse;
    private int treatment;

    public AmazonWeblabTreatmentNoTriggerResult(AmazonWeblabResult result, int i2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.treatment = i2;
        this.tokenDoNotUse = bArr;
    }

    public static /* synthetic */ AmazonWeblabTreatmentNoTriggerResult copy$default(AmazonWeblabTreatmentNoTriggerResult amazonWeblabTreatmentNoTriggerResult, AmazonWeblabResult amazonWeblabResult, int i2, byte[] bArr, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            amazonWeblabResult = amazonWeblabTreatmentNoTriggerResult.result;
        }
        if ((i3 & 2) != 0) {
            i2 = amazonWeblabTreatmentNoTriggerResult.treatment;
        }
        if ((i3 & 4) != 0) {
            bArr = amazonWeblabTreatmentNoTriggerResult.tokenDoNotUse;
        }
        return amazonWeblabTreatmentNoTriggerResult.copy(amazonWeblabResult, i2, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTreatment() {
        return this.treatment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getTokenDoNotUse() {
        return this.tokenDoNotUse;
    }

    public final AmazonWeblabTreatmentNoTriggerResult copy(AmazonWeblabResult result, int treatment, byte[] tokenDoNotUse) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new AmazonWeblabTreatmentNoTriggerResult(result, treatment, tokenDoNotUse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabTreatmentNoTriggerResult)) {
            return false;
        }
        AmazonWeblabTreatmentNoTriggerResult amazonWeblabTreatmentNoTriggerResult = (AmazonWeblabTreatmentNoTriggerResult) other;
        return Intrinsics.areEqual(this.result, amazonWeblabTreatmentNoTriggerResult.result) && this.treatment == amazonWeblabTreatmentNoTriggerResult.treatment && Intrinsics.areEqual(this.tokenDoNotUse, amazonWeblabTreatmentNoTriggerResult.tokenDoNotUse);
    }

    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    public final byte[] getTokenDoNotUse() {
        return this.tokenDoNotUse;
    }

    public final int getTreatment() {
        return this.treatment;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.treatment, this.result.hashCode() * 31, 31);
        byte[] bArr = this.tokenDoNotUse;
        return iM + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public final void setResult(AmazonWeblabResult amazonWeblabResult) {
        Intrinsics.checkNotNullParameter(amazonWeblabResult, "<set-?>");
        this.result = amazonWeblabResult;
    }

    public final void setTokenDoNotUse(byte[] bArr) {
        this.tokenDoNotUse = bArr;
    }

    public final void setTreatment(int i2) {
        this.treatment = i2;
    }

    public String toString() {
        AmazonWeblabResult amazonWeblabResult = this.result;
        int i2 = this.treatment;
        String string = Arrays.toString(this.tokenDoNotUse);
        StringBuilder sb = new StringBuilder("AmazonWeblabTreatmentNoTriggerResult(result=");
        sb.append(amazonWeblabResult);
        sb.append(", treatment=");
        sb.append(i2);
        sb.append(", tokenDoNotUse=");
        return G$$ExternalSyntheticOutline0.m(sb, string, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
