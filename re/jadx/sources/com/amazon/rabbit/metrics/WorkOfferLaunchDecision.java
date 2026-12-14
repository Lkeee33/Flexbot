package com.amazon.rabbit.metrics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RouteAssignmentMetricsRecorder.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/metrics/WorkOfferLaunchDecision;", "", "isFailure", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "LAUNCH_STARTED", "DUPLICATE_ALLOWED_GATE_DISABLED", "DUPLICATE_SUPPRESSED", "OFFER_ID_EXTRACTION_FAILED", "OFFER_ID_UNAVAILABLE", "OFFER_EXPIRATION_UNAVAILABLE", "LAUNCHER_EXCEPTION_CONTAINED", "LAUNCH_FAILED", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkOfferLaunchDecision {
    LAUNCH_STARTED(false),
    DUPLICATE_ALLOWED_GATE_DISABLED(false),
    DUPLICATE_SUPPRESSED(false),
    OFFER_ID_EXTRACTION_FAILED(true),
    OFFER_ID_UNAVAILABLE(true),
    OFFER_EXPIRATION_UNAVAILABLE(true),
    LAUNCHER_EXCEPTION_CONTAINED(true),
    LAUNCH_FAILED(true);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final boolean isFailure;

    WorkOfferLaunchDecision(boolean z2) {
        this.isFailure = z2;
    }

    public static EnumEntries<WorkOfferLaunchDecision> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isFailure, reason: from getter */
    public final boolean getIsFailure() {
        return this.isFailure;
    }
}
