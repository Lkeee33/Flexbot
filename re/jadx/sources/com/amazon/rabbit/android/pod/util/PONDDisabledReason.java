package com.amazon.rabbit.android.pod.util;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.ServicePhotoGate;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PhotoOnNonDeliveryUtil.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PONDDisabledReason;", "", MetricsConstants.DESCRIPTION, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "POD_INELIGIBLE_REASON_CODE", "FEATURE_GATE_DISABLED", "NO_POD_INSTRUCTION", "EXCEPTION_GUARDRAIL_RULE_FAILED", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PONDDisabledReason {
    POD_INELIGIBLE_REASON_CODE("pod_ineligible_reason_code"),
    FEATURE_GATE_DISABLED("feature_gate_disabled"),
    NO_POD_INSTRUCTION(ServicePhotoGate.FAILURE_REASON_NO_POD_INSTRUCTION),
    EXCEPTION_GUARDRAIL_RULE_FAILED("exception_guardrail_rule_failed");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String description;

    PONDDisabledReason(String str) {
        this.description = str;
    }

    public static EnumEntries<PONDDisabledReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }
}
