package com.amazon.rabbit.android.business.localrushretail;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrieveLocalRushRetailInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailPickupInput;", "", "documentId", "", "suggestionId", "inputFileName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDocumentId", "()Ljava/lang/String;", "getSuggestionId", "getInputFileName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetrieveLocalRushRetailPickupInput {
    public static final int $stable = 0;
    private final String documentId;
    private final String inputFileName;
    private final String suggestionId;

    public RetrieveLocalRushRetailPickupInput(String documentId, String suggestionId, String inputFileName) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(suggestionId, "suggestionId");
        Intrinsics.checkNotNullParameter(inputFileName, "inputFileName");
        this.documentId = documentId;
        this.suggestionId = suggestionId;
        this.inputFileName = inputFileName;
    }

    public /* synthetic */ RetrieveLocalRushRetailPickupInput(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "guidance/LocalRushRetailGuidance/LocalRushRetailPickupStateMachineInput.json" : str3);
    }

    public static /* synthetic */ RetrieveLocalRushRetailPickupInput copy$default(RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = retrieveLocalRushRetailPickupInput.documentId;
        }
        if ((i2 & 2) != 0) {
            str2 = retrieveLocalRushRetailPickupInput.suggestionId;
        }
        if ((i2 & 4) != 0) {
            str3 = retrieveLocalRushRetailPickupInput.inputFileName;
        }
        return retrieveLocalRushRetailPickupInput.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuggestionId() {
        return this.suggestionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInputFileName() {
        return this.inputFileName;
    }

    public final RetrieveLocalRushRetailPickupInput copy(String documentId, String suggestionId, String inputFileName) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(suggestionId, "suggestionId");
        Intrinsics.checkNotNullParameter(inputFileName, "inputFileName");
        return new RetrieveLocalRushRetailPickupInput(documentId, suggestionId, inputFileName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetrieveLocalRushRetailPickupInput)) {
            return false;
        }
        RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput = (RetrieveLocalRushRetailPickupInput) other;
        return Intrinsics.areEqual(this.documentId, retrieveLocalRushRetailPickupInput.documentId) && Intrinsics.areEqual(this.suggestionId, retrieveLocalRushRetailPickupInput.suggestionId) && Intrinsics.areEqual(this.inputFileName, retrieveLocalRushRetailPickupInput.inputFileName);
    }

    public final String getDocumentId() {
        return this.documentId;
    }

    public final String getInputFileName() {
        return this.inputFileName;
    }

    public final String getSuggestionId() {
        return this.suggestionId;
    }

    public int hashCode() {
        return this.inputFileName.hashCode() + c$$ExternalSyntheticOutline0.m(this.documentId.hashCode() * 31, 31, this.suggestionId);
    }

    public String toString() {
        String str = this.documentId;
        String str2 = this.suggestionId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RetrieveLocalRushRetailPickupInput(documentId=", str, ", suggestionId=", str2, ", inputFileName="), this.inputFileName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
