package com.amazon.rabbit.android.data.unifieddeliveryservices;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsExecutionResultDocument.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0004HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/UdsExecutionResultDocument;", "", "serviceResultMap", "", "", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;", "eWastePrefillData", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/EWastePrefillData;", "filledEWasteDocumentS3URL", "<init>", "(Ljava/util/Map;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/EWastePrefillData;Ljava/lang/String;)V", "getServiceResultMap", "()Ljava/util/Map;", "getEWastePrefillData", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/EWastePrefillData;", "getFilledEWasteDocumentS3URL", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UdsExecutionResultDocument {
    public static final int $stable = 8;
    private final EWastePrefillData eWastePrefillData;
    private final String filledEWasteDocumentS3URL;
    private final Map<String, ServiceResult> serviceResultMap;

    public UdsExecutionResultDocument(Map<String, ServiceResult> serviceResultMap, EWastePrefillData eWastePrefillData, String str) {
        Intrinsics.checkNotNullParameter(serviceResultMap, "serviceResultMap");
        this.serviceResultMap = serviceResultMap;
        this.eWastePrefillData = eWastePrefillData;
        this.filledEWasteDocumentS3URL = str;
    }

    public /* synthetic */ UdsExecutionResultDocument(Map map, EWastePrefillData eWastePrefillData, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? null : eWastePrefillData, (i2 & 4) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UdsExecutionResultDocument copy$default(UdsExecutionResultDocument udsExecutionResultDocument, Map map, EWastePrefillData eWastePrefillData, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = udsExecutionResultDocument.serviceResultMap;
        }
        if ((i2 & 2) != 0) {
            eWastePrefillData = udsExecutionResultDocument.eWastePrefillData;
        }
        if ((i2 & 4) != 0) {
            str = udsExecutionResultDocument.filledEWasteDocumentS3URL;
        }
        return udsExecutionResultDocument.copy(map, eWastePrefillData, str);
    }

    public final Map<String, ServiceResult> component1() {
        return this.serviceResultMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EWastePrefillData getEWastePrefillData() {
        return this.eWastePrefillData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilledEWasteDocumentS3URL() {
        return this.filledEWasteDocumentS3URL;
    }

    public final UdsExecutionResultDocument copy(Map<String, ServiceResult> serviceResultMap, EWastePrefillData eWastePrefillData, String filledEWasteDocumentS3URL) {
        Intrinsics.checkNotNullParameter(serviceResultMap, "serviceResultMap");
        return new UdsExecutionResultDocument(serviceResultMap, eWastePrefillData, filledEWasteDocumentS3URL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsExecutionResultDocument)) {
            return false;
        }
        UdsExecutionResultDocument udsExecutionResultDocument = (UdsExecutionResultDocument) other;
        return Intrinsics.areEqual(this.serviceResultMap, udsExecutionResultDocument.serviceResultMap) && Intrinsics.areEqual(this.eWastePrefillData, udsExecutionResultDocument.eWastePrefillData) && Intrinsics.areEqual(this.filledEWasteDocumentS3URL, udsExecutionResultDocument.filledEWasteDocumentS3URL);
    }

    public final EWastePrefillData getEWastePrefillData() {
        return this.eWastePrefillData;
    }

    public final String getFilledEWasteDocumentS3URL() {
        return this.filledEWasteDocumentS3URL;
    }

    public final Map<String, ServiceResult> getServiceResultMap() {
        return this.serviceResultMap;
    }

    public int hashCode() {
        int iHashCode = this.serviceResultMap.hashCode() * 31;
        EWastePrefillData eWastePrefillData = this.eWastePrefillData;
        int iHashCode2 = (iHashCode + (eWastePrefillData == null ? 0 : eWastePrefillData.hashCode())) * 31;
        String str = this.filledEWasteDocumentS3URL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Map<String, ServiceResult> map = this.serviceResultMap;
        EWastePrefillData eWastePrefillData = this.eWastePrefillData;
        String str = this.filledEWasteDocumentS3URL;
        StringBuilder sb = new StringBuilder("UdsExecutionResultDocument(serviceResultMap=");
        sb.append(map);
        sb.append(", eWastePrefillData=");
        sb.append(eWastePrefillData);
        sb.append(", filledEWasteDocumentS3URL=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
