package com.amazon.rabbit.android.business.ironhidehelpers.multidarepository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.helperdomainservice.messagebus.ProviderDetailsDocumentV2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetProviderDetailsDocumentStateMachineOutput.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/business/ironhidehelpers/multidarepository/GetProviderDetailsDocumentStateMachineOutput;", "", "document", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "failureReason", "", "<init>", "(Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;Ljava/lang/String;)V", "getDocument", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocumentV2;", "getFailureReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetProviderDetailsDocumentStateMachineOutput {
    public static final int $stable = 8;
    private final ProviderDetailsDocumentV2 document;
    private final String failureReason;

    public GetProviderDetailsDocumentStateMachineOutput(ProviderDetailsDocumentV2 providerDetailsDocumentV2, String str) {
        this.document = providerDetailsDocumentV2;
        this.failureReason = str;
    }

    public static /* synthetic */ GetProviderDetailsDocumentStateMachineOutput copy$default(GetProviderDetailsDocumentStateMachineOutput getProviderDetailsDocumentStateMachineOutput, ProviderDetailsDocumentV2 providerDetailsDocumentV2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerDetailsDocumentV2 = getProviderDetailsDocumentStateMachineOutput.document;
        }
        if ((i2 & 2) != 0) {
            str = getProviderDetailsDocumentStateMachineOutput.failureReason;
        }
        return getProviderDetailsDocumentStateMachineOutput.copy(providerDetailsDocumentV2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderDetailsDocumentV2 getDocument() {
        return this.document;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    public final GetProviderDetailsDocumentStateMachineOutput copy(ProviderDetailsDocumentV2 document, String failureReason) {
        return new GetProviderDetailsDocumentStateMachineOutput(document, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderDetailsDocumentStateMachineOutput)) {
            return false;
        }
        GetProviderDetailsDocumentStateMachineOutput getProviderDetailsDocumentStateMachineOutput = (GetProviderDetailsDocumentStateMachineOutput) other;
        return Intrinsics.areEqual(this.document, getProviderDetailsDocumentStateMachineOutput.document) && Intrinsics.areEqual(this.failureReason, getProviderDetailsDocumentStateMachineOutput.failureReason);
    }

    public final ProviderDetailsDocumentV2 getDocument() {
        return this.document;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public int hashCode() {
        ProviderDetailsDocumentV2 providerDetailsDocumentV2 = this.document;
        int iHashCode = (providerDetailsDocumentV2 == null ? 0 : providerDetailsDocumentV2.hashCode()) * 31;
        String str = this.failureReason;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "GetProviderDetailsDocumentStateMachineOutput(document=" + this.document + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
