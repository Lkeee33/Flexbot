package com.amazon.rabbit.unifiedpickups.metrics;

import com.amazon.rabbit.doorstepservices.metrics.exchange.ExchangeMetricsHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InstructionsPageVariant.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/InstructionsPageVariant;", "", "page", "", "workflowType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPage$RabbitUnifiedPickups_Kotlin_release", "()Ljava/lang/String;", "getWorkflowType$RabbitUnifiedPickups_Kotlin_release", ExchangeMetricsHelper.PRODUCT_DETAILS, "UNATTENDED", "PRODUCT_BARCODE_SCAN", "Companion", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InstructionsPageVariant {
    PRODUCT_DETAILS(PickupMetricNames.PRODUCT_DETAILS_INSTRUCTIONS_PAGE, PickupMetricNames.PRODUCT_DETAILS_WORKFLOW_TYPE),
    UNATTENDED(PickupMetricNames.UNATTENDED_INSTRUCTIONS_PAGE, PickupMetricNames.UNATTENDED_PICKUP_WORKFLOW_TYPE),
    PRODUCT_BARCODE_SCAN(PickupMetricNames.PRODUCT_BARCODE_INSTRUCTIONS_PAGE, "CustomerReturnProductBarcodeScan");

    private final String page;
    private final String workflowType;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: InstructionsPageVariant.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/metrics/InstructionsPageVariant$Companion;", "", "<init>", "()V", "activeVariants", "", "Lcom/amazon/rabbit/unifiedpickups/metrics/InstructionsPageVariant;", "isUnattendedPickup", "", "shouldUseProductBarcodeScan", "activeVariants$RabbitUnifiedPickups_Kotlin_release", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<InstructionsPageVariant> activeVariants$RabbitUnifiedPickups_Kotlin_release(boolean isUnattendedPickup, boolean shouldUseProductBarcodeScan) {
            List<InstructionsPageVariant> arrayList = new ArrayList<>();
            if (isUnattendedPickup) {
                arrayList.add(InstructionsPageVariant.UNATTENDED);
            }
            if (shouldUseProductBarcodeScan) {
                arrayList.add(InstructionsPageVariant.PRODUCT_BARCODE_SCAN);
            }
            if (arrayList.isEmpty()) {
                arrayList = CollectionsKt__CollectionsJVMKt.listOf(InstructionsPageVariant.PRODUCT_DETAILS);
            }
            return arrayList;
        }
    }

    InstructionsPageVariant(String str, String str2) {
        this.page = str;
        this.workflowType = str2;
    }

    public static EnumEntries<InstructionsPageVariant> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getPage$RabbitUnifiedPickups_Kotlin_release, reason: from getter */
    public final String getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: getWorkflowType$RabbitUnifiedPickups_Kotlin_release, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }
}
