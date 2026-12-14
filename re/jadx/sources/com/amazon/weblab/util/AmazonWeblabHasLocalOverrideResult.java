package com.amazon.weblab.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeblabData.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/weblab/util/AmazonWeblabHasLocalOverrideResult;", "", "result", "Lcom/amazon/weblab/util/AmazonWeblabResult;", "hasLocalOverride", "", "(Lcom/amazon/weblab/util/AmazonWeblabResult;Z)V", "getHasLocalOverride", "()Z", "setHasLocalOverride", "(Z)V", "getResult", "()Lcom/amazon/weblab/util/AmazonWeblabResult;", "setResult", "(Lcom/amazon/weblab/util/AmazonWeblabResult;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabHasLocalOverrideResult {
    private boolean hasLocalOverride;
    private AmazonWeblabResult result;

    public AmazonWeblabHasLocalOverrideResult(AmazonWeblabResult result, boolean z2) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.hasLocalOverride = z2;
    }

    public static /* synthetic */ AmazonWeblabHasLocalOverrideResult copy$default(AmazonWeblabHasLocalOverrideResult amazonWeblabHasLocalOverrideResult, AmazonWeblabResult amazonWeblabResult, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            amazonWeblabResult = amazonWeblabHasLocalOverrideResult.result;
        }
        if ((i2 & 2) != 0) {
            z2 = amazonWeblabHasLocalOverrideResult.hasLocalOverride;
        }
        return amazonWeblabHasLocalOverrideResult.copy(amazonWeblabResult, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasLocalOverride() {
        return this.hasLocalOverride;
    }

    public final AmazonWeblabHasLocalOverrideResult copy(AmazonWeblabResult result, boolean hasLocalOverride) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new AmazonWeblabHasLocalOverrideResult(result, hasLocalOverride);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabHasLocalOverrideResult)) {
            return false;
        }
        AmazonWeblabHasLocalOverrideResult amazonWeblabHasLocalOverrideResult = (AmazonWeblabHasLocalOverrideResult) other;
        return Intrinsics.areEqual(this.result, amazonWeblabHasLocalOverrideResult.result) && this.hasLocalOverride == amazonWeblabHasLocalOverrideResult.hasLocalOverride;
    }

    public final boolean getHasLocalOverride() {
        return this.hasLocalOverride;
    }

    public final AmazonWeblabResult getResult() {
        return this.result;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasLocalOverride) + (this.result.hashCode() * 31);
    }

    public final void setHasLocalOverride(boolean z2) {
        this.hasLocalOverride = z2;
    }

    public final void setResult(AmazonWeblabResult amazonWeblabResult) {
        Intrinsics.checkNotNullParameter(amazonWeblabResult, "<set-?>");
        this.result = amazonWeblabResult;
    }

    public String toString() {
        return "AmazonWeblabHasLocalOverrideResult(result=" + this.result + ", hasLocalOverride=" + this.hasLocalOverride + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
