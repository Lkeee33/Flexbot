package com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrieveLocalGuidanceInput.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/unabletodeliver/retrivelocaldocument/bric/RetrieveLocalGuidanceInput;", "", "inputFileName", "", "documentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInputFileName", "()Ljava/lang/String;", "getDocumentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetrieveLocalGuidanceInput {
    private final String documentId;
    private final String inputFileName;

    public RetrieveLocalGuidanceInput(String inputFileName, String documentId) {
        Intrinsics.checkNotNullParameter(inputFileName, "inputFileName");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        this.inputFileName = inputFileName;
        this.documentId = documentId;
    }

    public static /* synthetic */ RetrieveLocalGuidanceInput copy$default(RetrieveLocalGuidanceInput retrieveLocalGuidanceInput, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = retrieveLocalGuidanceInput.inputFileName;
        }
        if ((i2 & 2) != 0) {
            str2 = retrieveLocalGuidanceInput.documentId;
        }
        return retrieveLocalGuidanceInput.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInputFileName() {
        return this.inputFileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    public final RetrieveLocalGuidanceInput copy(String inputFileName, String documentId) {
        Intrinsics.checkNotNullParameter(inputFileName, "inputFileName");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        return new RetrieveLocalGuidanceInput(inputFileName, documentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetrieveLocalGuidanceInput)) {
            return false;
        }
        RetrieveLocalGuidanceInput retrieveLocalGuidanceInput = (RetrieveLocalGuidanceInput) other;
        return Intrinsics.areEqual(this.inputFileName, retrieveLocalGuidanceInput.inputFileName) && Intrinsics.areEqual(this.documentId, retrieveLocalGuidanceInput.documentId);
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final String getInputFileName() {
        return this.inputFileName;
    }

    public int hashCode() {
        return this.documentId.hashCode() + (this.inputFileName.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("RetrieveLocalGuidanceInput(inputFileName=", this.inputFileName, ", documentId=", this.documentId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
