package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteform.wastecancellationform;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataHandler;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteCancellationFormContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wastecancellationform/WasteCancellationFormContract;", "", "title", "", "wasteFormDataHandler", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;)V", "getTitle", "()Ljava/lang/String;", "getWasteFormDataHandler", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteCancellationFormContract {
    private final String title;
    private final WasteFormDataHandler wasteFormDataHandler;

    public WasteCancellationFormContract(String title, WasteFormDataHandler wasteFormDataHandler) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        this.title = title;
        this.wasteFormDataHandler = wasteFormDataHandler;
    }

    public static /* synthetic */ WasteCancellationFormContract copy$default(WasteCancellationFormContract wasteCancellationFormContract, String str, WasteFormDataHandler wasteFormDataHandler, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wasteCancellationFormContract.title;
        }
        if ((i2 & 2) != 0) {
            wasteFormDataHandler = wasteCancellationFormContract.wasteFormDataHandler;
        }
        return wasteCancellationFormContract.copy(str, wasteFormDataHandler);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WasteFormDataHandler getWasteFormDataHandler() {
        return this.wasteFormDataHandler;
    }

    public final WasteCancellationFormContract copy(String title, WasteFormDataHandler wasteFormDataHandler) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        return new WasteCancellationFormContract(title, wasteFormDataHandler);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteCancellationFormContract)) {
            return false;
        }
        WasteCancellationFormContract wasteCancellationFormContract = (WasteCancellationFormContract) other;
        return Intrinsics.areEqual(this.title, wasteCancellationFormContract.title) && Intrinsics.areEqual(this.wasteFormDataHandler, wasteCancellationFormContract.wasteFormDataHandler);
    }

    public final String getTitle() {
        return this.title;
    }

    public final WasteFormDataHandler getWasteFormDataHandler() {
        return this.wasteFormDataHandler;
    }

    public int hashCode() {
        return this.wasteFormDataHandler.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        return "WasteCancellationFormContract(title=" + this.title + ", wasteFormDataHandler=" + this.wasteFormDataHandler + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
