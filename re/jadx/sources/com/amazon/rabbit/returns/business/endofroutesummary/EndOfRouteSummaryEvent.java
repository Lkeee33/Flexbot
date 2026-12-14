package com.amazon.rabbit.returns.business.endofroutesummary;

import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", "", "<init>", "()V", "UserSelectedReturnNow", "UserSelectedReturnLater", "StationAwayDistanceReceived", "StationAwayTimeReceived", "StationRingDoorbellNotified", "StationCodeReceived", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationAwayDistanceReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationAwayTimeReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationCodeReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationRingDoorbellNotified;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$UserSelectedReturnLater;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$UserSelectedReturnNow;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EndOfRouteSummaryEvent {

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationAwayDistanceReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", "distance", "", "<init>", "(Ljava/lang/String;)V", "getDistance", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StationAwayDistanceReceived extends EndOfRouteSummaryEvent {
        private final String distance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StationAwayDistanceReceived(String distance) {
            super(null);
            Intrinsics.checkNotNullParameter(distance, "distance");
            this.distance = distance;
        }

        public static /* synthetic */ StationAwayDistanceReceived copy$default(StationAwayDistanceReceived stationAwayDistanceReceived, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stationAwayDistanceReceived.distance;
            }
            return stationAwayDistanceReceived.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDistance() {
            return this.distance;
        }

        public final StationAwayDistanceReceived copy(String distance) {
            Intrinsics.checkNotNullParameter(distance, "distance");
            return new StationAwayDistanceReceived(distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StationAwayDistanceReceived) && Intrinsics.areEqual(this.distance, ((StationAwayDistanceReceived) other).distance);
        }

        public final String getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return this.distance.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StationAwayDistanceReceived(distance=", this.distance, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationAwayTimeReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(Ljava/lang/String;)V", "getTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StationAwayTimeReceived extends EndOfRouteSummaryEvent {
        private final String time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StationAwayTimeReceived(String time) {
            super(null);
            Intrinsics.checkNotNullParameter(time, "time");
            this.time = time;
        }

        public static /* synthetic */ StationAwayTimeReceived copy$default(StationAwayTimeReceived stationAwayTimeReceived, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stationAwayTimeReceived.time;
            }
            return stationAwayTimeReceived.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTime() {
            return this.time;
        }

        public final StationAwayTimeReceived copy(String time) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new StationAwayTimeReceived(time);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StationAwayTimeReceived) && Intrinsics.areEqual(this.time, ((StationAwayTimeReceived) other).time);
        }

        public final String getTime() {
            return this.time;
        }

        public int hashCode() {
            return this.time.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StationAwayTimeReceived(time=", this.time, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationCodeReceived;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StationCodeReceived extends EndOfRouteSummaryEvent {
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StationCodeReceived(String code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public static /* synthetic */ StationCodeReceived copy$default(StationCodeReceived stationCodeReceived, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stationCodeReceived.code;
            }
            return stationCodeReceived.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final StationCodeReceived copy(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new StationCodeReceived(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StationCodeReceived) && Intrinsics.areEqual(this.code, ((StationCodeReceived) other).code);
        }

        public final String getCode() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StationCodeReceived(code=", this.code, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$StationRingDoorbellNotified;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(Ljava/lang/String;)V", "getTime", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StationRingDoorbellNotified extends EndOfRouteSummaryEvent {
        private final String time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StationRingDoorbellNotified(String time) {
            super(null);
            Intrinsics.checkNotNullParameter(time, "time");
            this.time = time;
        }

        public static /* synthetic */ StationRingDoorbellNotified copy$default(StationRingDoorbellNotified stationRingDoorbellNotified, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stationRingDoorbellNotified.time;
            }
            return stationRingDoorbellNotified.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTime() {
            return this.time;
        }

        public final StationRingDoorbellNotified copy(String time) {
            Intrinsics.checkNotNullParameter(time, "time");
            return new StationRingDoorbellNotified(time);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StationRingDoorbellNotified) && Intrinsics.areEqual(this.time, ((StationRingDoorbellNotified) other).time);
        }

        public final String getTime() {
            return this.time;
        }

        public int hashCode() {
            return this.time.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("StationRingDoorbellNotified(time=", this.time, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$UserSelectedReturnLater;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserSelectedReturnLater extends EndOfRouteSummaryEvent {
        public static final UserSelectedReturnLater INSTANCE = new UserSelectedReturnLater();

        private UserSelectedReturnLater() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent$UserSelectedReturnNow;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserSelectedReturnNow extends EndOfRouteSummaryEvent {
        public static final UserSelectedReturnNow INSTANCE = new UserSelectedReturnNow();

        private UserSelectedReturnNow() {
            super(null);
        }
    }

    private EndOfRouteSummaryEvent() {
    }

    public /* synthetic */ EndOfRouteSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
