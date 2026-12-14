package com.amazon.rabbit.android.guidance.unabletodeliver.retrivelocaldocument.bric;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrieveLocalGuidanceInput.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012(\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000b\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00060\u0003HÆ\u0003J5\u0010\f\u001a\u00020\u00002*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00060\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R3\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/guidance/unabletodeliver/retrivelocaldocument/bric/RetrieveLocalGuidanceOutput;", "", "guidanceDocuments", "", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/List;)V", "getGuidanceDocuments", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetrieveLocalGuidanceOutput {
    private final List<HashMap<String, Object>> guidanceDocuments;

    /* JADX WARN: Multi-variable type inference failed */
    public RetrieveLocalGuidanceOutput(List<? extends HashMap<String, Object>> guidanceDocuments) {
        Intrinsics.checkNotNullParameter(guidanceDocuments, "guidanceDocuments");
        this.guidanceDocuments = guidanceDocuments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetrieveLocalGuidanceOutput copy$default(RetrieveLocalGuidanceOutput retrieveLocalGuidanceOutput, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = retrieveLocalGuidanceOutput.guidanceDocuments;
        }
        return retrieveLocalGuidanceOutput.copy(list);
    }

    public final List<HashMap<String, Object>> component1() {
        return this.guidanceDocuments;
    }

    public final RetrieveLocalGuidanceOutput copy(List<? extends HashMap<String, Object>> guidanceDocuments) {
        Intrinsics.checkNotNullParameter(guidanceDocuments, "guidanceDocuments");
        return new RetrieveLocalGuidanceOutput(guidanceDocuments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RetrieveLocalGuidanceOutput) && Intrinsics.areEqual(this.guidanceDocuments, ((RetrieveLocalGuidanceOutput) other).guidanceDocuments);
    }

    public final List<HashMap<String, Object>> getGuidanceDocuments() {
        return this.guidanceDocuments;
    }

    public int hashCode() {
        return this.guidanceDocuments.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("RetrieveLocalGuidanceOutput(guidanceDocuments=", CrashDetailKeys.CLOSED_PARENTHESIS, this.guidanceDocuments);
    }
}
