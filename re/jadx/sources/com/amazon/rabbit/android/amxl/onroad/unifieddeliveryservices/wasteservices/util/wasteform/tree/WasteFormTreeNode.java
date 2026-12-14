package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormProgressStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormNode.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH&R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormTreeNode;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormNode;", "<init>", "()V", "currentProgressStatus", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "getCurrentProgressStatus", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "setCurrentProgressStatus", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;)V", "updateProgressStatus", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteFormTreeNode extends WasteFormNode {
    private WasteFormProgressStatus currentProgressStatus = WasteFormProgressStatus.InProgress.INSTANCE;

    public WasteFormProgressStatus getCurrentProgressStatus() {
        return this.currentProgressStatus;
    }

    public void setCurrentProgressStatus(WasteFormProgressStatus wasteFormProgressStatus) {
        Intrinsics.checkNotNullParameter(wasteFormProgressStatus, "<set-?>");
        this.currentProgressStatus = wasteFormProgressStatus;
    }

    public abstract void updateProgressStatus();
}
