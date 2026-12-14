package com.amazon.rabbit.android.pod.util;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.ServicePhotoGate;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PhotoOnDeliveryUtils.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODDisabledReason;", "", "attributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttributeValue", "()Ljava/lang/String;", "POD_INELIGIBLE_REASON_CODE", "NO_POD_INSTRUCTION", StandardDeliveryMetrics.WORKFLOW_TYPE_SIMULTANEOUS, "IS_REDIRECT_STOP", "POD_DISABLED_MULTI_PACKAGES_SINGLE_ADDRESS", "NO_VALID_CAMERA", "OUT_OF_DISK_SPACE", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PODDisabledReason {
    POD_INELIGIBLE_REASON_CODE("pod_ineligible_reason_code"),
    NO_POD_INSTRUCTION(ServicePhotoGate.FAILURE_REASON_NO_POD_INSTRUCTION),
    SIMULTANEOUS_DELIVERY("simultaneous_delivery"),
    IS_REDIRECT_STOP("is_redirect_stop"),
    POD_DISABLED_MULTI_PACKAGES_SINGLE_ADDRESS("pod_disabled_multi_packages_single_address"),
    NO_VALID_CAMERA("no_valid_camera"),
    OUT_OF_DISK_SPACE("out_of_disk_space");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String attributeValue;

    PODDisabledReason(String str) {
        this.attributeValue = str;
    }

    public static EnumEntries<PODDisabledReason> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }
}
