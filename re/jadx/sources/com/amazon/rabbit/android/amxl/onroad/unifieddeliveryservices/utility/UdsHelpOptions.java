package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UdsHelpOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsHelpOptions;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "CANCEL_SERVICES", "RETURN_ITEMS", RouteAssignmentMetricsDelegateImpl.UIELEMENT.CALL_SUPPORT, "UNABLE_TO_DELIVER", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum UdsHelpOptions {
    CANCEL_SERVICES("CancelServices"),
    RETURN_ITEMS("Returns"),
    CALL_SUPPORT("CallDispatcher"),
    UNABLE_TO_DELIVER("Undeliverable");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String tag;

    UdsHelpOptions(String str) {
        this.tag = str;
    }

    public static EnumEntries<UdsHelpOptions> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }
}
