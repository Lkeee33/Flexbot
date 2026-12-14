package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormSelectionOption.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionFixed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionOption;", "selectionString", "", "<init>", "(Ljava/lang/String;)V", "getSelectionString", "()Ljava/lang/String;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WasteFormSelectionFixed extends WasteFormSelectionOption {
    private final String selectionString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WasteFormSelectionFixed(String selectionString) {
        super(null);
        Intrinsics.checkNotNullParameter(selectionString, "selectionString");
        this.selectionString = selectionString;
    }

    public final String getSelectionString() {
        return this.selectionString;
    }
}
