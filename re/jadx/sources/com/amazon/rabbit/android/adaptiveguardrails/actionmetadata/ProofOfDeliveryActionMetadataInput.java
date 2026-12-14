package com.amazon.rabbit.android.adaptiveguardrails.actionmetadata;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.adaptiveguardrails.models.ProofOfDeliveryType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProofOfDeliveryActionMetadata.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/adaptiveguardrails/actionmetadata/ProofOfDeliveryActionMetadataInput;", "", "requiredEvidence", "", "Lcom/amazon/rabbit/android/adaptiveguardrails/models/ProofOfDeliveryType;", "<init>", "(Ljava/util/List;)V", "getRequiredEvidence", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ProofOfDeliveryActionMetadataInput {
    private final List<ProofOfDeliveryType> requiredEvidence;

    /* JADX WARN: Multi-variable type inference failed */
    public ProofOfDeliveryActionMetadataInput(List<? extends ProofOfDeliveryType> list) {
        this.requiredEvidence = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProofOfDeliveryActionMetadataInput copy$default(ProofOfDeliveryActionMetadataInput proofOfDeliveryActionMetadataInput, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = proofOfDeliveryActionMetadataInput.requiredEvidence;
        }
        return proofOfDeliveryActionMetadataInput.copy(list);
    }

    public final List<ProofOfDeliveryType> component1() {
        return this.requiredEvidence;
    }

    public final ProofOfDeliveryActionMetadataInput copy(List<? extends ProofOfDeliveryType> requiredEvidence) {
        return new ProofOfDeliveryActionMetadataInput(requiredEvidence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProofOfDeliveryActionMetadataInput) && Intrinsics.areEqual(this.requiredEvidence, ((ProofOfDeliveryActionMetadataInput) other).requiredEvidence);
    }

    public final List<ProofOfDeliveryType> getRequiredEvidence() {
        return this.requiredEvidence;
    }

    public int hashCode() {
        List<ProofOfDeliveryType> list = this.requiredEvidence;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("ProofOfDeliveryActionMetadataInput(requiredEvidence=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requiredEvidence);
    }
}
