package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0003J%\u0010\f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/GuidedWorkflowResponse;", "", "guidedWorkflowInformationMap", "", "", "", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ItemWorkflowInformation;", "<init>", "(Ljava/util/Map;)V", "getGuidedWorkflowInformationMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GuidedWorkflowResponse {
    private final Map<String, List<ItemWorkflowInformation>> guidedWorkflowInformationMap;

    /* JADX WARN: Multi-variable type inference failed */
    public GuidedWorkflowResponse(Map<String, ? extends List<ItemWorkflowInformation>> guidedWorkflowInformationMap) {
        Intrinsics.checkNotNullParameter(guidedWorkflowInformationMap, "guidedWorkflowInformationMap");
        this.guidedWorkflowInformationMap = guidedWorkflowInformationMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuidedWorkflowResponse copy$default(GuidedWorkflowResponse guidedWorkflowResponse, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = guidedWorkflowResponse.guidedWorkflowInformationMap;
        }
        return guidedWorkflowResponse.copy(map);
    }

    public final Map<String, List<ItemWorkflowInformation>> component1() {
        return this.guidedWorkflowInformationMap;
    }

    public final GuidedWorkflowResponse copy(Map<String, ? extends List<ItemWorkflowInformation>> guidedWorkflowInformationMap) {
        Intrinsics.checkNotNullParameter(guidedWorkflowInformationMap, "guidedWorkflowInformationMap");
        return new GuidedWorkflowResponse(guidedWorkflowInformationMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuidedWorkflowResponse) && Intrinsics.areEqual(this.guidedWorkflowInformationMap, ((GuidedWorkflowResponse) other).guidedWorkflowInformationMap);
    }

    public final Map<String, List<ItemWorkflowInformation>> getGuidedWorkflowInformationMap() {
        return this.guidedWorkflowInformationMap;
    }

    public int hashCode() {
        return this.guidedWorkflowInformationMap.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("GuidedWorkflowResponse(guidedWorkflowInformationMap=", CrashDetailKeys.CLOSED_PARENTHESIS, this.guidedWorkflowInformationMap);
    }
}
