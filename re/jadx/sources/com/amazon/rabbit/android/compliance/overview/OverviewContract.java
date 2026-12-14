package com.amazon.rabbit.android.compliance.overview;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/compliance/overview/OverviewContract;", "", "docType", "Lcom/amazon/rabbit/android/compliance/overview/DocumentType;", "showNetworkDisabledMessage", "", "<init>", "(Lcom/amazon/rabbit/android/compliance/overview/DocumentType;Z)V", "getDocType", "()Lcom/amazon/rabbit/android/compliance/overview/DocumentType;", "getShowNetworkDisabledMessage", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewContract {
    private final DocumentType docType;
    private final boolean showNetworkDisabledMessage;

    public OverviewContract(DocumentType docType, boolean z2) {
        Intrinsics.checkNotNullParameter(docType, "docType");
        this.docType = docType;
        this.showNetworkDisabledMessage = z2;
    }

    public /* synthetic */ OverviewContract(DocumentType documentType, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(documentType, (i2 & 2) != 0 ? false : z2);
    }

    public static /* synthetic */ OverviewContract copy$default(OverviewContract overviewContract, DocumentType documentType, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            documentType = overviewContract.docType;
        }
        if ((i2 & 2) != 0) {
            z2 = overviewContract.showNetworkDisabledMessage;
        }
        return overviewContract.copy(documentType, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DocumentType getDocType() {
        return this.docType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowNetworkDisabledMessage() {
        return this.showNetworkDisabledMessage;
    }

    public final OverviewContract copy(DocumentType docType, boolean showNetworkDisabledMessage) {
        Intrinsics.checkNotNullParameter(docType, "docType");
        return new OverviewContract(docType, showNetworkDisabledMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewContract)) {
            return false;
        }
        OverviewContract overviewContract = (OverviewContract) other;
        return this.docType == overviewContract.docType && this.showNetworkDisabledMessage == overviewContract.showNetworkDisabledMessage;
    }

    public final DocumentType getDocType() {
        return this.docType;
    }

    public final boolean getShowNetworkDisabledMessage() {
        return this.showNetworkDisabledMessage;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showNetworkDisabledMessage) + (this.docType.hashCode() * 31);
    }

    public String toString() {
        return "OverviewContract(docType=" + this.docType + ", showNetworkDisabledMessage=" + this.showNetworkDisabledMessage + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
