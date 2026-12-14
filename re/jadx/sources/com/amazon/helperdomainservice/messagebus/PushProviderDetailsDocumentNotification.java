package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushProviderDetailsDocumentNotification.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/PushProviderDetailsDocumentNotification;", "", "document", "Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "sessionId", "", "(Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;Ljava/lang/String;)V", "getDocument", "()Lcom/amazon/helperdomainservice/messagebus/ProviderDetailsDocument;", "getSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PushProviderDetailsDocumentNotification {
    private final ProviderDetailsDocument document;
    private final String sessionId;

    public PushProviderDetailsDocumentNotification(ProviderDetailsDocument document, String sessionId) {
        Intrinsics.checkParameterIsNotNull(document, "document");
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        this.document = document;
        this.sessionId = sessionId;
    }

    public static /* synthetic */ PushProviderDetailsDocumentNotification copy$default(PushProviderDetailsDocumentNotification pushProviderDetailsDocumentNotification, ProviderDetailsDocument providerDetailsDocument, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerDetailsDocument = pushProviderDetailsDocumentNotification.document;
        }
        if ((i2 & 2) != 0) {
            str = pushProviderDetailsDocumentNotification.sessionId;
        }
        return pushProviderDetailsDocumentNotification.copy(providerDetailsDocument, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderDetailsDocument getDocument() {
        return this.document;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final PushProviderDetailsDocumentNotification copy(ProviderDetailsDocument document, String sessionId) {
        Intrinsics.checkParameterIsNotNull(document, "document");
        Intrinsics.checkParameterIsNotNull(sessionId, "sessionId");
        return new PushProviderDetailsDocumentNotification(document, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushProviderDetailsDocumentNotification)) {
            return false;
        }
        PushProviderDetailsDocumentNotification pushProviderDetailsDocumentNotification = (PushProviderDetailsDocumentNotification) other;
        return Intrinsics.areEqual(this.document, pushProviderDetailsDocumentNotification.document) && Intrinsics.areEqual(this.sessionId, pushProviderDetailsDocumentNotification.sessionId);
    }

    public final ProviderDetailsDocument getDocument() {
        return this.document;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        ProviderDetailsDocument providerDetailsDocument = this.document;
        int iHashCode = (providerDetailsDocument != null ? providerDetailsDocument.hashCode() : 0) * 31;
        String str = this.sessionId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushProviderDetailsDocumentNotification(document=");
        sb.append(this.document);
        sb.append(", sessionId=");
        return G$$ExternalSyntheticOutline0.m(sb, this.sessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
