package com.amazon.flex.scheduling.offers.presentation.footerbuttonsview;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.analytics.metrics.UIMetric;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "", "<init>", "()V", "OnTimerUpdate", "DisplayFooterButtons", "SecondaryButtonClick", "PrimaryButtonClick", "ViewResumed", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$DisplayFooterButtons;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$OnTimerUpdate;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$PrimaryButtonClick;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$SecondaryButtonClick;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$ViewResumed;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ODFooterButtonsEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$DisplayFooterButtons;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayFooterButtons extends ODFooterButtonsEvent {
        public static final int $stable = 0;
        public static final DisplayFooterButtons INSTANCE = new DisplayFooterButtons();

        private DisplayFooterButtons() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$OnTimerUpdate;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "millisRemaining", "", "<init>", "(J)V", "getMillisRemaining", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnTimerUpdate extends ODFooterButtonsEvent {
        public static final int $stable = 0;
        private final long millisRemaining;

        public OnTimerUpdate(long j2) {
            super(null);
            this.millisRemaining = j2;
        }

        public static /* synthetic */ OnTimerUpdate copy$default(OnTimerUpdate onTimerUpdate, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = onTimerUpdate.millisRemaining;
            }
            return onTimerUpdate.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getMillisRemaining() {
            return this.millisRemaining;
        }

        public final OnTimerUpdate copy(long millisRemaining) {
            return new OnTimerUpdate(millisRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTimerUpdate) && this.millisRemaining == ((OnTimerUpdate) other).millisRemaining;
        }

        public final long getMillisRemaining() {
            return this.millisRemaining;
        }

        public int hashCode() {
            return Long.hashCode(this.millisRemaining);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.millisRemaining, "OnTimerUpdate(millisRemaining=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$PrimaryButtonClick;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "uiMetric", "Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "<init>", "(Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;)V", "getUiMetric", "()Lcom/amazon/flex/scheduling/analytics/metrics/UIMetric;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClick extends ODFooterButtonsEvent {
        public static final int $stable = 0;
        private final UIMetric uiMetric;

        public PrimaryButtonClick(UIMetric uIMetric) {
            super(null);
            this.uiMetric = uIMetric;
        }

        public static /* synthetic */ PrimaryButtonClick copy$default(PrimaryButtonClick primaryButtonClick, UIMetric uIMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uIMetric = primaryButtonClick.uiMetric;
            }
            return primaryButtonClick.copy(uIMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public final PrimaryButtonClick copy(UIMetric uiMetric) {
            return new PrimaryButtonClick(uiMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonClick) && Intrinsics.areEqual(this.uiMetric, ((PrimaryButtonClick) other).uiMetric);
        }

        public final UIMetric getUiMetric() {
            return this.uiMetric;
        }

        public int hashCode() {
            UIMetric uIMetric = this.uiMetric;
            if (uIMetric == null) {
                return 0;
            }
            return uIMetric.hashCode();
        }

        public String toString() {
            return "PrimaryButtonClick(uiMetric=" + this.uiMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$SecondaryButtonClick;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SecondaryButtonClick extends ODFooterButtonsEvent {
        public static final int $stable = 0;
        public static final SecondaryButtonClick INSTANCE = new SecondaryButtonClick();

        private SecondaryButtonClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent$ViewResumed;", "Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/ODFooterButtonsEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends ODFooterButtonsEvent {
        public static final int $stable = 0;
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private ODFooterButtonsEvent() {
    }

    public /* synthetic */ ODFooterButtonsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
