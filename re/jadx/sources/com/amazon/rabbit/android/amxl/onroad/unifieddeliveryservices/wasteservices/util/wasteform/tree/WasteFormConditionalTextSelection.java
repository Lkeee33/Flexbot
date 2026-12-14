package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormConditional.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditionalTextSelection;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditional;", "node", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode;)V", "getNode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode;", "evaluate", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormConditionalTextSelection extends WasteFormConditional {
    private final WasteFormQuestionTextBoxNode node;

    public WasteFormConditionalTextSelection(WasteFormQuestionTextBoxNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.node = node;
    }

    public static /* synthetic */ WasteFormConditionalTextSelection copy$default(WasteFormConditionalTextSelection wasteFormConditionalTextSelection, WasteFormQuestionTextBoxNode wasteFormQuestionTextBoxNode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wasteFormQuestionTextBoxNode = wasteFormConditionalTextSelection.node;
        }
        return wasteFormConditionalTextSelection.copy(wasteFormQuestionTextBoxNode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WasteFormQuestionTextBoxNode getNode() {
        return this.node;
    }

    public final WasteFormConditionalTextSelection copy(WasteFormQuestionTextBoxNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return new WasteFormConditionalTextSelection(node);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WasteFormConditionalTextSelection) && Intrinsics.areEqual(this.node, ((WasteFormConditionalTextSelection) other).node);
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormConditional
    public boolean evaluate() {
        String inputText = this.node.getInputText();
        return !(inputText == null || inputText.length() == 0);
    }

    public final WasteFormQuestionTextBoxNode getNode() {
        return this.node;
    }

    public int hashCode() {
        return this.node.hashCode();
    }

    public String toString() {
        return "WasteFormConditionalTextSelection(node=" + this.node + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
