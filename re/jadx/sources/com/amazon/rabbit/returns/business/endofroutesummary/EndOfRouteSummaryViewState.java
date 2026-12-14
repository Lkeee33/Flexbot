package com.amazon.rabbit.returns.business.endofroutesummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "", "<init>", "()V", "Initialize", "UpdatedStationCode", "UpdatedStationAwayDistance", "UpdatedStationAwayTime", "NotifyDoorBell", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$Initialize;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$NotifyDoorBell;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationAwayDistance;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationAwayTime;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationCode;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EndOfRouteSummaryViewState {

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$Initialize;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "contract", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends EndOfRouteSummaryViewState {
        private final EndOfRouteSummaryContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(EndOfRouteSummaryContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, EndOfRouteSummaryContract endOfRouteSummaryContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteSummaryContract = initialize.contract;
            }
            return initialize.copy(endOfRouteSummaryContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public final Initialize copy(EndOfRouteSummaryContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initialize(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.contract, ((Initialize) other).contract);
        }

        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initialize(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$NotifyDoorBell;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "contract", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotifyDoorBell extends EndOfRouteSummaryViewState {
        private final EndOfRouteSummaryContract contract;
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotifyDoorBell(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.contract = contract;
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ NotifyDoorBell copy$default(NotifyDoorBell notifyDoorBell, EndOfRouteSummaryContract endOfRouteSummaryContract, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteSummaryContract = notifyDoorBell.contract;
            }
            if ((i2 & 2) != 0) {
                stationInformation = notifyDoorBell.stationInfo;
            }
            return notifyDoorBell.copy(endOfRouteSummaryContract, stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final NotifyDoorBell copy(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new NotifyDoorBell(contract, stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotifyDoorBell)) {
                return false;
            }
            NotifyDoorBell notifyDoorBell = (NotifyDoorBell) other;
            return Intrinsics.areEqual(this.contract, notifyDoorBell.contract) && Intrinsics.areEqual(this.stationInfo, notifyDoorBell.stationInfo);
        }

        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode() + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "NotifyDoorBell(contract=" + this.contract + ", stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationAwayDistance;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "contract", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatedStationAwayDistance extends EndOfRouteSummaryViewState {
        private final EndOfRouteSummaryContract contract;
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedStationAwayDistance(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.contract = contract;
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ UpdatedStationAwayDistance copy$default(UpdatedStationAwayDistance updatedStationAwayDistance, EndOfRouteSummaryContract endOfRouteSummaryContract, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteSummaryContract = updatedStationAwayDistance.contract;
            }
            if ((i2 & 2) != 0) {
                stationInformation = updatedStationAwayDistance.stationInfo;
            }
            return updatedStationAwayDistance.copy(endOfRouteSummaryContract, stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final UpdatedStationAwayDistance copy(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new UpdatedStationAwayDistance(contract, stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedStationAwayDistance)) {
                return false;
            }
            UpdatedStationAwayDistance updatedStationAwayDistance = (UpdatedStationAwayDistance) other;
            return Intrinsics.areEqual(this.contract, updatedStationAwayDistance.contract) && Intrinsics.areEqual(this.stationInfo, updatedStationAwayDistance.stationInfo);
        }

        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode() + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "UpdatedStationAwayDistance(contract=" + this.contract + ", stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationAwayTime;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "contract", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatedStationAwayTime extends EndOfRouteSummaryViewState {
        private final EndOfRouteSummaryContract contract;
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedStationAwayTime(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.contract = contract;
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ UpdatedStationAwayTime copy$default(UpdatedStationAwayTime updatedStationAwayTime, EndOfRouteSummaryContract endOfRouteSummaryContract, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteSummaryContract = updatedStationAwayTime.contract;
            }
            if ((i2 & 2) != 0) {
                stationInformation = updatedStationAwayTime.stationInfo;
            }
            return updatedStationAwayTime.copy(endOfRouteSummaryContract, stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final UpdatedStationAwayTime copy(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new UpdatedStationAwayTime(contract, stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedStationAwayTime)) {
                return false;
            }
            UpdatedStationAwayTime updatedStationAwayTime = (UpdatedStationAwayTime) other;
            return Intrinsics.areEqual(this.contract, updatedStationAwayTime.contract) && Intrinsics.areEqual(this.stationInfo, updatedStationAwayTime.stationInfo);
        }

        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode() + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "UpdatedStationAwayTime(contract=" + this.contract + ", stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EndOfRouteSummaryInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState$UpdatedStationCode;", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryViewState;", "contract", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "stationInfo", "Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "getStationInfo", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/StationInformation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatedStationCode extends EndOfRouteSummaryViewState {
        private final EndOfRouteSummaryContract contract;
        private final StationInformation stationInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatedStationCode(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            this.contract = contract;
            this.stationInfo = stationInfo;
        }

        public static /* synthetic */ UpdatedStationCode copy$default(UpdatedStationCode updatedStationCode, EndOfRouteSummaryContract endOfRouteSummaryContract, StationInformation stationInformation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteSummaryContract = updatedStationCode.contract;
            }
            if ((i2 & 2) != 0) {
                stationInformation = updatedStationCode.stationInfo;
            }
            return updatedStationCode.copy(endOfRouteSummaryContract, stationInformation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public final UpdatedStationCode copy(EndOfRouteSummaryContract contract, StationInformation stationInfo) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(stationInfo, "stationInfo");
            return new UpdatedStationCode(contract, stationInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatedStationCode)) {
                return false;
            }
            UpdatedStationCode updatedStationCode = (UpdatedStationCode) other;
            return Intrinsics.areEqual(this.contract, updatedStationCode.contract) && Intrinsics.areEqual(this.stationInfo, updatedStationCode.stationInfo);
        }

        public final EndOfRouteSummaryContract getContract() {
            return this.contract;
        }

        public final StationInformation getStationInfo() {
            return this.stationInfo;
        }

        public int hashCode() {
            return this.stationInfo.hashCode() + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "UpdatedStationCode(contract=" + this.contract + ", stationInfo=" + this.stationInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EndOfRouteSummaryViewState() {
    }

    public /* synthetic */ EndOfRouteSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
