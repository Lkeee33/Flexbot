package com.amazon.ironhide.providerdetailsdocumenttasks;

import com.amazon.helperdomainservice.messagebus.GetProviderDetailsDocumentResponseV2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateAndStoreProviderDetailsDocumentTaskHandler.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/ironhide/providerdetailsdocumenttasks/ValdiateAndStoreProviderDetailsDocumentContract;", "", "getProviderDetailsDocumentResponseV2", "Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentResponseV2;", "<init>", "(Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentResponseV2;)V", "getGetProviderDetailsDocumentResponseV2", "()Lcom/amazon/helperdomainservice/messagebus/GetProviderDetailsDocumentResponseV2;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitIronhideHelper-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValdiateAndStoreProviderDetailsDocumentContract {
    private final GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2;

    public ValdiateAndStoreProviderDetailsDocumentContract(GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2) {
        Intrinsics.checkNotNullParameter(getProviderDetailsDocumentResponseV2, "getProviderDetailsDocumentResponseV2");
        this.getProviderDetailsDocumentResponseV2 = getProviderDetailsDocumentResponseV2;
    }

    public static /* synthetic */ ValdiateAndStoreProviderDetailsDocumentContract copy$default(ValdiateAndStoreProviderDetailsDocumentContract valdiateAndStoreProviderDetailsDocumentContract, GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            getProviderDetailsDocumentResponseV2 = valdiateAndStoreProviderDetailsDocumentContract.getProviderDetailsDocumentResponseV2;
        }
        return valdiateAndStoreProviderDetailsDocumentContract.copy(getProviderDetailsDocumentResponseV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetProviderDetailsDocumentResponseV2 getGetProviderDetailsDocumentResponseV2() {
        return this.getProviderDetailsDocumentResponseV2;
    }

    public final ValdiateAndStoreProviderDetailsDocumentContract copy(GetProviderDetailsDocumentResponseV2 getProviderDetailsDocumentResponseV2) {
        Intrinsics.checkNotNullParameter(getProviderDetailsDocumentResponseV2, "getProviderDetailsDocumentResponseV2");
        return new ValdiateAndStoreProviderDetailsDocumentContract(getProviderDetailsDocumentResponseV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ValdiateAndStoreProviderDetailsDocumentContract) && Intrinsics.areEqual(this.getProviderDetailsDocumentResponseV2, ((ValdiateAndStoreProviderDetailsDocumentContract) other).getProviderDetailsDocumentResponseV2);
    }

    public final GetProviderDetailsDocumentResponseV2 getGetProviderDetailsDocumentResponseV2() {
        return this.getProviderDetailsDocumentResponseV2;
    }

    public int hashCode() {
        return this.getProviderDetailsDocumentResponseV2.hashCode();
    }

    public String toString() {
        return "ValdiateAndStoreProviderDetailsDocumentContract(getProviderDetailsDocumentResponseV2=" + this.getProviderDetailsDocumentResponseV2 + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
