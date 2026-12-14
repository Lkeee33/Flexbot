package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tHÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR.\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/ChecklistItemResponse;", "", "checklistItemId", "", "inputType", "value", "inspectionTypeResults", "", "", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/InspectionTypeResults;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getChecklistItemId", "()Ljava/lang/String;", "getInputType", "getValue", "getInspectionTypeResults", "()Ljava/util/Map;", "setInspectionTypeResults", "(Ljava/util/Map;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChecklistItemResponse {
    public static final int $stable = 8;
    private final String checklistItemId;
    private final String inputType;
    private Map<String, Boolean> inspectionTypeResults;
    private final String value;

    public ChecklistItemResponse(String checklistItemId, String inputType, String value, Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(value, "value");
        this.checklistItemId = checklistItemId;
        this.inputType = inputType;
        this.value = value;
        this.inspectionTypeResults = map;
    }

    public /* synthetic */ ChecklistItemResponse(String str, String str2, String str3, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChecklistItemResponse copy$default(ChecklistItemResponse checklistItemResponse, String str, String str2, String str3, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checklistItemResponse.checklistItemId;
        }
        if ((i2 & 2) != 0) {
            str2 = checklistItemResponse.inputType;
        }
        if ((i2 & 4) != 0) {
            str3 = checklistItemResponse.value;
        }
        if ((i2 & 8) != 0) {
            map = checklistItemResponse.inspectionTypeResults;
        }
        return checklistItemResponse.copy(str, str2, str3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputType() {
        return this.inputType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final Map<String, Boolean> component4() {
        return this.inspectionTypeResults;
    }

    public final ChecklistItemResponse copy(String checklistItemId, String inputType, String value, Map<String, Boolean> inspectionTypeResults) {
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(value, "value");
        return new ChecklistItemResponse(checklistItemId, inputType, value, inspectionTypeResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistItemResponse)) {
            return false;
        }
        ChecklistItemResponse checklistItemResponse = (ChecklistItemResponse) other;
        return Intrinsics.areEqual(this.checklistItemId, checklistItemResponse.checklistItemId) && Intrinsics.areEqual(this.inputType, checklistItemResponse.inputType) && Intrinsics.areEqual(this.value, checklistItemResponse.value) && Intrinsics.areEqual(this.inspectionTypeResults, checklistItemResponse.inspectionTypeResults);
    }

    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    public final String getInputType() {
        return this.inputType;
    }

    public final Map<String, Boolean> getInspectionTypeResults() {
        return this.inspectionTypeResults;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.checklistItemId.hashCode() * 31, 31, this.inputType), 31, this.value);
        Map<String, Boolean> map = this.inspectionTypeResults;
        return iM + (map == null ? 0 : map.hashCode());
    }

    public final void setInspectionTypeResults(Map<String, Boolean> map) {
        this.inspectionTypeResults = map;
    }

    public String toString() {
        String str = this.checklistItemId;
        String str2 = this.inputType;
        String str3 = this.value;
        Map<String, Boolean> map = this.inspectionTypeResults;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ChecklistItemResponse(checklistItemId=", str, ", inputType=", str2, ", value=");
        sbM.append(str3);
        sbM.append(", inspectionTypeResults=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
