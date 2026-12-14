package com.amazon.rabbit.android.taskhandlers.spotlight;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.SpotlightGuidance;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowSpotlightTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/taskhandlers/spotlight/ShowSpotlightTaskHandlerContract;", "", "guidanceDocuments", "", "Ljava/util/HashMap;", "", "Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance;", "workflowType", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGuidanceDocuments", "()Ljava/util/List;", "getWorkflowType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidanceTaskHandlers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowSpotlightTaskHandlerContract {
    private final List<HashMap<String, SpotlightGuidance>> guidanceDocuments;
    private final String workflowType;

    /* JADX WARN: Multi-variable type inference failed */
    public ShowSpotlightTaskHandlerContract(List<? extends HashMap<String, SpotlightGuidance>> guidanceDocuments, String workflowType) {
        Intrinsics.checkNotNullParameter(guidanceDocuments, "guidanceDocuments");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.guidanceDocuments = guidanceDocuments;
        this.workflowType = workflowType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowSpotlightTaskHandlerContract copy$default(ShowSpotlightTaskHandlerContract showSpotlightTaskHandlerContract, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = showSpotlightTaskHandlerContract.guidanceDocuments;
        }
        if ((i2 & 2) != 0) {
            str = showSpotlightTaskHandlerContract.workflowType;
        }
        return showSpotlightTaskHandlerContract.copy(list, str);
    }

    public final List<HashMap<String, SpotlightGuidance>> component1() {
        return this.guidanceDocuments;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    public final ShowSpotlightTaskHandlerContract copy(List<? extends HashMap<String, SpotlightGuidance>> guidanceDocuments, String workflowType) {
        Intrinsics.checkNotNullParameter(guidanceDocuments, "guidanceDocuments");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ShowSpotlightTaskHandlerContract(guidanceDocuments, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowSpotlightTaskHandlerContract)) {
            return false;
        }
        ShowSpotlightTaskHandlerContract showSpotlightTaskHandlerContract = (ShowSpotlightTaskHandlerContract) other;
        return Intrinsics.areEqual(this.guidanceDocuments, showSpotlightTaskHandlerContract.guidanceDocuments) && Intrinsics.areEqual(this.workflowType, showSpotlightTaskHandlerContract.workflowType);
    }

    public final List<HashMap<String, SpotlightGuidance>> getGuidanceDocuments() {
        return this.guidanceDocuments;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return this.workflowType.hashCode() + (this.guidanceDocuments.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("ShowSpotlightTaskHandlerContract(guidanceDocuments=", ", workflowType=", this.workflowType, CrashDetailKeys.CLOSED_PARENTHESIS, this.guidanceDocuments);
    }
}
