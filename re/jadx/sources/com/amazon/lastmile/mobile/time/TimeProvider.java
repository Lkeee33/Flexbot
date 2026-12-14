package com.amazon.lastmile.mobile.time;

import com.amazon.lastmile.mobile.common.Confidence;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/time/TimeProvider;", "", "getCurrentInstant", "Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "InstantWithConfidence", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TimeProvider {

    /* JADX INFO: compiled from: TimeProvider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lastmile/mobile/time/TimeProvider$InstantWithConfidence;", "", "instant", "Lkotlin/time/Instant;", "confidence", "Lcom/amazon/lastmile/mobile/common/Confidence;", "<init>", "(Lkotlin/time/Instant;Lcom/amazon/lastmile/mobile/common/Confidence;)V", "getInstant", "()Lkotlin/time/Instant;", "getConfidence", "()Lcom/amazon/lastmile/mobile/common/Confidence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InstantWithConfidence {
        private final Confidence confidence;
        private final Instant instant;

        public InstantWithConfidence(Instant instant, Confidence confidence) {
            Intrinsics.checkNotNullParameter(instant, "instant");
            Intrinsics.checkNotNullParameter(confidence, "confidence");
            this.instant = instant;
            this.confidence = confidence;
        }

        public static /* synthetic */ InstantWithConfidence copy$default(InstantWithConfidence instantWithConfidence, Instant instant, Confidence confidence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                instant = instantWithConfidence.instant;
            }
            if ((i2 & 2) != 0) {
                confidence = instantWithConfidence.confidence;
            }
            return instantWithConfidence.copy(instant, confidence);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Instant getInstant() {
            return this.instant;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Confidence getConfidence() {
            return this.confidence;
        }

        public final InstantWithConfidence copy(Instant instant, Confidence confidence) {
            Intrinsics.checkNotNullParameter(instant, "instant");
            Intrinsics.checkNotNullParameter(confidence, "confidence");
            return new InstantWithConfidence(instant, confidence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstantWithConfidence)) {
                return false;
            }
            InstantWithConfidence instantWithConfidence = (InstantWithConfidence) other;
            return Intrinsics.areEqual(this.instant, instantWithConfidence.instant) && this.confidence == instantWithConfidence.confidence;
        }

        public final Confidence getConfidence() {
            return this.confidence;
        }

        public final Instant getInstant() {
            return this.instant;
        }

        public int hashCode() {
            return this.confidence.hashCode() + (this.instant.hashCode() * 31);
        }

        public String toString() {
            return "InstantWithConfidence(instant=" + this.instant + ", confidence=" + this.confidence + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    InstantWithConfidence getCurrentInstant();
}
