package com.amazon.rabbit.localrushretail.business.returns.noworlater;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.endofroutesummary.StationInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowOrLaterInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState;", "", "<init>", "()V", "Initialize", "UpdatedStationAwayDistance", "UpdatedStationAwayTime", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$Initialize;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$UpdatedStationAwayDistance;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$UpdatedStationAwayTime;", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NowOrLaterViewState {

    /* JADX INFO: compiled from: NowOrLaterInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$Initialize;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState;", "nowOrLaterItems", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterItems;", "<init>", "(Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterItems;)V", "getNowOrLaterItems", "()Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterItems;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends NowOrLaterViewState {
        private final NowOrLaterItems nowOrLaterItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(NowOrLaterItems nowOrLaterItems) {
            super(null);
            Intrinsics.checkNotNullParameter(nowOrLaterItems, "nowOrLaterItems");
            this.nowOrLaterItems = nowOrLaterItems;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, NowOrLaterItems nowOrLaterItems, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nowOrLaterItems = initialize.nowOrLaterItems;
            }
            return initialize.copy(nowOrLaterItems);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NowOrLaterItems getNowOrLaterItems() {
            return this.nowOrLaterItems;
        }

        public final Initialize copy(NowOrLaterItems nowOrLaterItems) {
            Intrinsics.checkNotNullParameter(nowOrLaterItems, "nowOrLaterItems");
            return new Initialize(nowOrLaterItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.nowOrLaterItems, ((Initialize) other).nowOrLaterItems);
        }

        public final NowOrLaterItems getNowOrLaterItems() {
            return this.nowOrLaterItems;
        }

        public int hashCode() {
            return this.nowOrLaterItems.hashCode();
        }

        public String toString() {
            return "Initialize(nowOrLaterItems=" + this.nowOrLaterItems + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NowOrLaterInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$UpdatedStationAwayDistance;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatedStationAwayDistance extends NowOrLaterViewState {
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedStationAwayDistance(StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ UpdatedStationAwayDistance copy$default(UpdatedStationAwayDistance updatedStationAwayDistance, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stationInformation = updatedStationAwayDistance.stationInfo;
            }
            return updatedStationAwayDistance.copy(stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final UpdatedStationAwayDistance copy(StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new UpdatedStationAwayDistance(stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatedStationAwayDistance) && Intrinsics.areEqual(this.stationInfo, ((UpdatedStationAwayDistance) other).stationInfo);
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode();
        }

        public String toString() {
            return "UpdatedStationAwayDistance(stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NowOrLaterInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState$UpdatedStationAwayTime;", "Lcom/amazon/rabbit/localrushretail/business/returns/noworlater/NowOrLaterViewState;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatedStationAwayTime extends NowOrLaterViewState {
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedStationAwayTime(StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ UpdatedStationAwayTime copy$default(UpdatedStationAwayTime updatedStationAwayTime, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stationInformation = updatedStationAwayTime.stationInfo;
            }
            return updatedStationAwayTime.copy(stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final UpdatedStationAwayTime copy(StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new UpdatedStationAwayTime(stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatedStationAwayTime) && Intrinsics.areEqual(this.stationInfo, ((UpdatedStationAwayTime) other).stationInfo);
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode();
        }

        public String toString() {
            return "UpdatedStationAwayTime(stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private NowOrLaterViewState() {
    }

    public /* synthetic */ NowOrLaterViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
