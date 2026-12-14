package com.amazon.rabbit.android.securedelivery.shoulduserevampedgarageflow;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShouldUseRevampedGarageFlowTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/shoulduserevampedgarageflow/ShouldUseRevampedGarageFlowResult;", "", "shouldUseRevampedGarageFlow", "", "<init>", "(Z)V", "getShouldUseRevampedGarageFlow$RabbitAndroidSecureDelivery_release", "()Z", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShouldUseRevampedGarageFlowResult {
    private final boolean shouldUseRevampedGarageFlow;

    public ShouldUseRevampedGarageFlowResult(boolean z2) {
        this.shouldUseRevampedGarageFlow = z2;
    }

    public static /* synthetic */ ShouldUseRevampedGarageFlowResult copy$default(ShouldUseRevampedGarageFlowResult shouldUseRevampedGarageFlowResult, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = shouldUseRevampedGarageFlowResult.shouldUseRevampedGarageFlow;
        }
        return shouldUseRevampedGarageFlowResult.copy(z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final boolean getShouldUseRevampedGarageFlow() {
        return this.shouldUseRevampedGarageFlow;
    }

    public final ShouldUseRevampedGarageFlowResult copy(boolean shouldUseRevampedGarageFlow) {
        return new ShouldUseRevampedGarageFlowResult(shouldUseRevampedGarageFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShouldUseRevampedGarageFlowResult) && this.shouldUseRevampedGarageFlow == ((ShouldUseRevampedGarageFlowResult) other).shouldUseRevampedGarageFlow;
    }

    public final boolean getShouldUseRevampedGarageFlow$RabbitAndroidSecureDelivery_release() {
        return this.shouldUseRevampedGarageFlow;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldUseRevampedGarageFlow);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ShouldUseRevampedGarageFlowResult(shouldUseRevampedGarageFlow=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldUseRevampedGarageFlow);
    }
}
