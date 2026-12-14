package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSelectionOption;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormConditional.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditionalSelection;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditional;", "selection", "", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionOption;", "node", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormTreeQuestionSelectionNode;", "<init>", "(Ljava/util/Set;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormTreeQuestionSelectionNode;)V", "getSelection", "()Ljava/util/Set;", "getNode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormTreeQuestionSelectionNode;", "evaluate", "", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormConditionalSelection extends WasteFormConditional {
    private final WasteFormTreeQuestionSelectionNode node;
    private final Set<WasteFormSelectionOption> selection;

    /* JADX WARN: Multi-variable type inference failed */
    public WasteFormConditionalSelection(Set<? extends WasteFormSelectionOption> selection, WasteFormTreeQuestionSelectionNode node) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(node, "node");
        this.selection = selection;
        this.node = node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WasteFormConditionalSelection copy$default(WasteFormConditionalSelection wasteFormConditionalSelection, Set set, WasteFormTreeQuestionSelectionNode wasteFormTreeQuestionSelectionNode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = wasteFormConditionalSelection.selection;
        }
        if ((i2 & 2) != 0) {
            wasteFormTreeQuestionSelectionNode = wasteFormConditionalSelection.node;
        }
        return wasteFormConditionalSelection.copy(set, wasteFormTreeQuestionSelectionNode);
    }

    public final Set<WasteFormSelectionOption> component1() {
        return this.selection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WasteFormTreeQuestionSelectionNode getNode() {
        return this.node;
    }

    public final WasteFormConditionalSelection copy(Set<? extends WasteFormSelectionOption> selection, WasteFormTreeQuestionSelectionNode node) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(node, "node");
        return new WasteFormConditionalSelection(selection, node);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteFormConditionalSelection)) {
            return false;
        }
        WasteFormConditionalSelection wasteFormConditionalSelection = (WasteFormConditionalSelection) other;
        return Intrinsics.areEqual(this.selection, wasteFormConditionalSelection.selection) && Intrinsics.areEqual(this.node, wasteFormConditionalSelection.node);
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormConditional
    public boolean evaluate() {
        List<WasteFormSelectionOption> selection = this.node.getSelection();
        if ((selection instanceof Collection) && selection.isEmpty()) {
            return false;
        }
        Iterator<T> it = selection.iterator();
        while (it.hasNext()) {
            if (this.selection.contains((WasteFormSelectionOption) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final WasteFormTreeQuestionSelectionNode getNode() {
        return this.node;
    }

    public final Set<WasteFormSelectionOption> getSelection() {
        return this.selection;
    }

    public int hashCode() {
        return this.node.hashCode() + (this.selection.hashCode() * 31);
    }

    public String toString() {
        return "WasteFormConditionalSelection(selection=" + this.selection + ", node=" + this.node + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
