package com.amazon.flex.scheduling.offers.presentation.footerbuttonsview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.utils.ExpiryStringProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState;", "", "<init>", "()V", "DisplayFooterButtons", "SecondsRemaining", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState$DisplayFooterButtons;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState$SecondsRemaining;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ODFooterButtonsViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState$DisplayFooterButtons;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState;", "contract", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/DoubleButtonsFooterContract;", "<init>", "(Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/DoubleButtonsFooterContract;)V", "getContract", "()Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/DoubleButtonsFooterContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayFooterButtons extends ODFooterButtonsViewState {
        public static final int $stable = 8;
        private final DoubleButtonsFooterContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayFooterButtons(DoubleButtonsFooterContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ DisplayFooterButtons copy$default(DisplayFooterButtons displayFooterButtons, DoubleButtonsFooterContract doubleButtonsFooterContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                doubleButtonsFooterContract = displayFooterButtons.contract;
            }
            return displayFooterButtons.copy(doubleButtonsFooterContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DoubleButtonsFooterContract getContract() {
            return this.contract;
        }

        public final DisplayFooterButtons copy(DoubleButtonsFooterContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new DisplayFooterButtons(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayFooterButtons) && Intrinsics.areEqual(this.contract, ((DisplayFooterButtons) other).contract);
        }

        public final DoubleButtonsFooterContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "DisplayFooterButtons(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState$SecondsRemaining;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsViewState;", "secondsRemaining", "", "stringProvider", "Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;", "<init>", "(JLcom/amazon/flex/scheduling/utils/ExpiryStringProvider;)V", "getSecondsRemaining", "()J", "getStringProvider", "()Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecondsRemaining extends ODFooterButtonsViewState {
        public static final int $stable = 8;
        private final long secondsRemaining;
        private final ExpiryStringProvider stringProvider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondsRemaining(long j2, ExpiryStringProvider stringProvider) {
            super(null);
            Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
            this.secondsRemaining = j2;
            this.stringProvider = stringProvider;
        }

        public static /* synthetic */ SecondsRemaining copy$default(SecondsRemaining secondsRemaining, long j2, ExpiryStringProvider expiryStringProvider, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = secondsRemaining.secondsRemaining;
            }
            if ((i2 & 2) != 0) {
                expiryStringProvider = secondsRemaining.stringProvider;
            }
            return secondsRemaining.copy(j2, expiryStringProvider);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSecondsRemaining() {
            return this.secondsRemaining;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ExpiryStringProvider getStringProvider() {
            return this.stringProvider;
        }

        public final SecondsRemaining copy(long secondsRemaining, ExpiryStringProvider stringProvider) {
            Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
            return new SecondsRemaining(secondsRemaining, stringProvider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondsRemaining)) {
                return false;
            }
            SecondsRemaining secondsRemaining = (SecondsRemaining) other;
            return this.secondsRemaining == secondsRemaining.secondsRemaining && Intrinsics.areEqual(this.stringProvider, secondsRemaining.stringProvider);
        }

        public final long getSecondsRemaining() {
            return this.secondsRemaining;
        }

        public final ExpiryStringProvider getStringProvider() {
            return this.stringProvider;
        }

        public int hashCode() {
            return this.stringProvider.hashCode() + (Long.hashCode(this.secondsRemaining) * 31);
        }

        public String toString() {
            return "SecondsRemaining(secondsRemaining=" + this.secondsRemaining + ", stringProvider=" + this.stringProvider + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ODFooterButtonsViewState() {
    }

    public /* synthetic */ ODFooterButtonsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
