package com.amazon.flex.scheduling.offers.replacement.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "", "AnimateOut", "OpenDeliveryRequestFaq", "ShowLargeVehicleInfo", "ShowResult", "Dismiss", "ResultAlertKind", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$AnimateOut;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$Dismiss;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$OpenDeliveryRequestFaq;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ShowLargeVehicleInfo;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ShowResult;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReplacementNavigationEvent {

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$AnimateOut;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AnimateOut implements ReplacementNavigationEvent {
        public static final int $stable = 0;
        public static final AnimateOut INSTANCE = new AnimateOut();

        private AnimateOut() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AnimateOut);
        }

        public int hashCode() {
            return -1339536952;
        }

        public String toString() {
            return "AnimateOut";
        }
    }

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$Dismiss;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Dismiss implements ReplacementNavigationEvent {
        public static final int $stable = 0;
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dismiss);
        }

        public int hashCode() {
            return 482935631;
        }

        public String toString() {
            return "Dismiss";
        }
    }

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$OpenDeliveryRequestFaq;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenDeliveryRequestFaq implements ReplacementNavigationEvent {
        public static final int $stable = 0;
        public static final OpenDeliveryRequestFaq INSTANCE = new OpenDeliveryRequestFaq();

        private OpenDeliveryRequestFaq() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenDeliveryRequestFaq);
        }

        public int hashCode() {
            return -2042852960;
        }

        public String toString() {
            return "OpenDeliveryRequestFaq";
        }
    }

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ResultAlertKind;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILURE", "FAILURE_UNKNOWN", "NO_CHANGE", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ResultAlertKind {
        SUCCESS,
        FAILURE,
        FAILURE_UNKNOWN,
        NO_CHANGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ResultAlertKind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ShowLargeVehicleInfo;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "learnMoreUrl", "", "<init>", "(Ljava/lang/String;)V", "getLearnMoreUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowLargeVehicleInfo implements ReplacementNavigationEvent {
        public static final int $stable = 0;
        private final String learnMoreUrl;

        public ShowLargeVehicleInfo(String learnMoreUrl) {
            Intrinsics.checkNotNullParameter(learnMoreUrl, "learnMoreUrl");
            this.learnMoreUrl = learnMoreUrl;
        }

        public static /* synthetic */ ShowLargeVehicleInfo copy$default(ShowLargeVehicleInfo showLargeVehicleInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showLargeVehicleInfo.learnMoreUrl;
            }
            return showLargeVehicleInfo.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLearnMoreUrl() {
            return this.learnMoreUrl;
        }

        public final ShowLargeVehicleInfo copy(String learnMoreUrl) {
            Intrinsics.checkNotNullParameter(learnMoreUrl, "learnMoreUrl");
            return new ShowLargeVehicleInfo(learnMoreUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowLargeVehicleInfo) && Intrinsics.areEqual(this.learnMoreUrl, ((ShowLargeVehicleInfo) other).learnMoreUrl);
        }

        public final String getLearnMoreUrl() {
            return this.learnMoreUrl;
        }

        public int hashCode() {
            return this.learnMoreUrl.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ShowLargeVehicleInfo(learnMoreUrl=", this.learnMoreUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReplacementNavigationEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ShowResult;", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent;", "result", "Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ResultAlertKind;", "<init>", "(Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ResultAlertKind;)V", "getResult", "()Lcom/amazon/flex/scheduling/offers/replacement/mvi/ReplacementNavigationEvent$ResultAlertKind;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowResult implements ReplacementNavigationEvent {
        public static final int $stable = 0;
        private final ResultAlertKind result;

        public ShowResult(ResultAlertKind result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ ShowResult copy$default(ShowResult showResult, ResultAlertKind resultAlertKind, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                resultAlertKind = showResult.result;
            }
            return showResult.copy(resultAlertKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ResultAlertKind getResult() {
            return this.result;
        }

        public final ShowResult copy(ResultAlertKind result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new ShowResult(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowResult) && this.result == ((ShowResult) other).result;
        }

        public final ResultAlertKind getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "ShowResult(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
