package com.amazon.rabbit.android.business.instructions;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentRefreshPushNotificationHandler.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/business/instructions/DocumentRefreshPayload;", "", "documentIdList", "", "", "<init>", "([Ljava/lang/String;)V", "getDocumentIdList", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "copy", "([Ljava/lang/String;)Lcom/amazon/rabbit/android/business/instructions/DocumentRefreshPayload;", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DocumentRefreshPayload {
    public static final int $stable = 8;
    private final String[] documentIdList;

    public DocumentRefreshPayload(String[] documentIdList) {
        Intrinsics.checkNotNullParameter(documentIdList, "documentIdList");
        this.documentIdList = documentIdList;
    }

    public static /* synthetic */ DocumentRefreshPayload copy$default(DocumentRefreshPayload documentRefreshPayload, String[] strArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            strArr = documentRefreshPayload.documentIdList;
        }
        return documentRefreshPayload.copy(strArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String[] getDocumentIdList() {
        return this.documentIdList;
    }

    public final DocumentRefreshPayload copy(String[] documentIdList) {
        Intrinsics.checkNotNullParameter(documentIdList, "documentIdList");
        return new DocumentRefreshPayload(documentIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DocumentRefreshPayload) && Intrinsics.areEqual(this.documentIdList, ((DocumentRefreshPayload) other).documentIdList);
    }

    public final String[] getDocumentIdList() {
        return this.documentIdList;
    }

    public int hashCode() {
        return Arrays.hashCode(this.documentIdList);
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DocumentRefreshPayload(documentIdList=", Arrays.toString(this.documentIdList), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
