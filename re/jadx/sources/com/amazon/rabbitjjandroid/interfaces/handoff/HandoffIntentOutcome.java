package com.amazon.rabbitjjandroid.interfaces.handoff;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandoffIntentOutcome.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome;", "", "Launched", "Queued", "Rejected", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Launched;", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Queued;", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Rejected;", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HandoffIntentOutcome {

    /* JADX INFO: compiled from: HandoffIntentOutcome.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Launched;", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Launched implements HandoffIntentOutcome {
        public static final Launched INSTANCE = new Launched();

        private Launched() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Launched);
        }

        public int hashCode() {
            return -845856130;
        }

        public String toString() {
            return "Launched";
        }
    }

    /* JADX INFO: compiled from: HandoffIntentOutcome.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Queued;", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Queued implements HandoffIntentOutcome {
        public static final Queued INSTANCE = new Queued();

        private Queued() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Queued);
        }

        public int hashCode() {
            return 812779359;
        }

        public String toString() {
            return "Queued";
        }
    }

    /* JADX INFO: compiled from: HandoffIntentOutcome.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome$Rejected;", "Lcom/amazon/rabbitjjandroid/interfaces/handoff/HandoffIntentOutcome;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rejected implements HandoffIntentOutcome {
        private final String reason;

        public Rejected(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = rejected.reason;
            }
            return rejected.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Rejected copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Rejected(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rejected) && Intrinsics.areEqual(this.reason, ((Rejected) other).reason);
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Rejected(reason=", this.reason, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
