package com.amazon.rabbit.unifiedpickups.tasks;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaluateValidWorkflowConstructsTask.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JE\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/tasks/EvaluateValidWorkflowConstructsContract;", "", "validWCKeys", "", "", "validWCValues", "allWCList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getValidWCKeys", "()Ljava/util/List;", "getValidWCValues", "getAllWCList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvaluateValidWorkflowConstructsContract {
    private final List<String> allWCList;
    private final List<List<String>> validWCKeys;
    private final List<List<String>> validWCValues;

    /* JADX WARN: Multi-variable type inference failed */
    public EvaluateValidWorkflowConstructsContract(List<? extends List<String>> validWCKeys, List<? extends List<String>> validWCValues, List<String> allWCList) {
        Intrinsics.checkNotNullParameter(validWCKeys, "validWCKeys");
        Intrinsics.checkNotNullParameter(validWCValues, "validWCValues");
        Intrinsics.checkNotNullParameter(allWCList, "allWCList");
        this.validWCKeys = validWCKeys;
        this.validWCValues = validWCValues;
        this.allWCList = allWCList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EvaluateValidWorkflowConstructsContract copy$default(EvaluateValidWorkflowConstructsContract evaluateValidWorkflowConstructsContract, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = evaluateValidWorkflowConstructsContract.validWCKeys;
        }
        if ((i2 & 2) != 0) {
            list2 = evaluateValidWorkflowConstructsContract.validWCValues;
        }
        if ((i2 & 4) != 0) {
            list3 = evaluateValidWorkflowConstructsContract.allWCList;
        }
        return evaluateValidWorkflowConstructsContract.copy(list, list2, list3);
    }

    public final List<List<String>> component1() {
        return this.validWCKeys;
    }

    public final List<List<String>> component2() {
        return this.validWCValues;
    }

    public final List<String> component3() {
        return this.allWCList;
    }

    public final EvaluateValidWorkflowConstructsContract copy(List<? extends List<String>> validWCKeys, List<? extends List<String>> validWCValues, List<String> allWCList) {
        Intrinsics.checkNotNullParameter(validWCKeys, "validWCKeys");
        Intrinsics.checkNotNullParameter(validWCValues, "validWCValues");
        Intrinsics.checkNotNullParameter(allWCList, "allWCList");
        return new EvaluateValidWorkflowConstructsContract(validWCKeys, validWCValues, allWCList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluateValidWorkflowConstructsContract)) {
            return false;
        }
        EvaluateValidWorkflowConstructsContract evaluateValidWorkflowConstructsContract = (EvaluateValidWorkflowConstructsContract) other;
        return Intrinsics.areEqual(this.validWCKeys, evaluateValidWorkflowConstructsContract.validWCKeys) && Intrinsics.areEqual(this.validWCValues, evaluateValidWorkflowConstructsContract.validWCValues) && Intrinsics.areEqual(this.allWCList, evaluateValidWorkflowConstructsContract.allWCList);
    }

    public final List<String> getAllWCList() {
        return this.allWCList;
    }

    public final List<List<String>> getValidWCKeys() {
        return this.validWCKeys;
    }

    public final List<List<String>> getValidWCValues() {
        return this.validWCValues;
    }

    public int hashCode() {
        return this.allWCList.hashCode() + B$$ExternalSyntheticOutline0.m(this.validWCKeys.hashCode() * 31, 31, this.validWCValues);
    }

    public String toString() {
        List<List<String>> list = this.validWCKeys;
        List<List<String>> list2 = this.validWCValues;
        return D$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("EvaluateValidWorkflowConstructsContract(validWCKeys=", ", validWCValues=", ", allWCList=", list, list2), this.allWCList, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
