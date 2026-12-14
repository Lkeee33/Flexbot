package com.amazon.flex.scheduling.offers.replacement.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementPresentationDecision.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision;", "", "Suppressed", "Present", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision$Present;", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision$Suppressed;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReplacementPresentationDecision {

    /* JADX INFO: compiled from: ReplacementPresentationDecision.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision$Present;", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationMode;", "<init>", "(Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationMode;)V", "getMode", "()Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationMode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Present implements ReplacementPresentationDecision {
        public static final int $stable = 0;
        private final ReplacementPresentationMode mode;

        public Present(ReplacementPresentationMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
        }

        public static /* synthetic */ Present copy$default(Present present, ReplacementPresentationMode replacementPresentationMode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                replacementPresentationMode = present.mode;
            }
            return present.copy(replacementPresentationMode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReplacementPresentationMode getMode() {
            return this.mode;
        }

        public final Present copy(ReplacementPresentationMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new Present(mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Present) && this.mode == ((Present) other).mode;
        }

        public final ReplacementPresentationMode getMode() {
            return this.mode;
        }

        public int hashCode() {
            return this.mode.hashCode();
        }

        public String toString() {
            return "Present(mode=" + this.mode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReplacementPresentationDecision.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision$Suppressed;", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Suppressed implements ReplacementPresentationDecision {
        public static final int $stable = 0;
        public static final Suppressed INSTANCE = new Suppressed();

        private Suppressed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Suppressed);
        }

        public int hashCode() {
            return -1574434371;
        }

        public String toString() {
            return "Suppressed";
        }
    }
}
