package com.amazon.rabbit.android.instacheck.podp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PodpDamageEvaluationOutcome.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpDamageEvaluationOutcome;", "", "telemetryName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTelemetryName", "()Ljava/lang/String;", "DAMAGED_CONFIRMED", "DAMAGE_NOT_DETECTED", "INCONCLUSIVE", "Companion", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PodpDamageEvaluationOutcome {
    DAMAGED_CONFIRMED("DAMAGED_CONFIRMED"),
    DAMAGE_NOT_DETECTED("DAMAGE_NOT_DETECTED"),
    INCONCLUSIVE("INCONCLUSIVE");

    private static final String MODEL_VERDICT_DAMAGED = "DAMAGED";
    private static final String MODEL_VERDICT_NOT_DAMAGED = "NOT_DAMAGED";
    private final String telemetryName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PodpDamageEvaluationOutcome.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpDamageEvaluationOutcome$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/android/instacheck/podp/PodpDamageEvaluationOutcome;", "modelVerdict", "", "MODEL_VERDICT_DAMAGED", "MODEL_VERDICT_NOT_DAMAGED", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PodpDamageEvaluationOutcome from(String modelVerdict) {
            Intrinsics.checkNotNullParameter(modelVerdict, "modelVerdict");
            if (Intrinsics.areEqual(modelVerdict, "DAMAGED")) {
                return PodpDamageEvaluationOutcome.DAMAGED_CONFIRMED;
            }
            return Intrinsics.areEqual(modelVerdict, PodpDamageEvaluationOutcome.MODEL_VERDICT_NOT_DAMAGED) ? PodpDamageEvaluationOutcome.DAMAGE_NOT_DETECTED : PodpDamageEvaluationOutcome.INCONCLUSIVE;
        }
    }

    PodpDamageEvaluationOutcome(String str) {
        this.telemetryName = str;
    }

    public static EnumEntries<PodpDamageEvaluationOutcome> getEntries() {
        return $ENTRIES;
    }

    public final String getTelemetryName() {
        return this.telemetryName;
    }
}
