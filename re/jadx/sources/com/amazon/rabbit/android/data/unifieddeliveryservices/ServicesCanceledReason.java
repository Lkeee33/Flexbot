package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ServicesCanceledReason.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServicesCanceledReason;", "", "outcome", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getOutcome", "()Ljava/lang/String;", "PRODUCT_DEFECTIVE", "SERVICE_WINDOW_TIMEOUT", "LOCATION_NOT_READY", "MISSING_TOOLS", "NOT_TRAINED", "CUSTOMER_REJECTED_SERVICE", "NOT_ABLE_TO_HAUL_AWAY", "PREREQUISITES_NOT_MET", "SUCCESS", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ServicesCanceledReason {
    PRODUCT_DEFECTIVE("ProductDefective"),
    SERVICE_WINDOW_TIMEOUT("ServiceWindowTimeout"),
    LOCATION_NOT_READY("LocationNotReady"),
    MISSING_TOOLS("MissingTools"),
    NOT_TRAINED("NotTrained"),
    CUSTOMER_REJECTED_SERVICE("CustomerRejectedService"),
    NOT_ABLE_TO_HAUL_AWAY("NotAbleToHaulAway"),
    PREREQUISITES_NOT_MET("PrerequisitesNotMet"),
    SUCCESS(CommunicationMetricFailedReason.SUCCESS);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String outcome;

    ServicesCanceledReason(String str) {
        this.outcome = str;
    }

    public static EnumEntries<ServicesCanceledReason> getEntries() {
        return $ENTRIES;
    }

    public final String getOutcome() {
        return this.outcome;
    }
}
