package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand;", "", "<init>", "()V", "CheckAssessment", "VerifyExchange", "ShowSkipStopsDialog", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$CheckAssessment;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$ShowSkipStopsDialog;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$VerifyExchange;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOverviewCommand {

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$CheckAssessment;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand;", "stopId", "", QueryValidator.TR_ID_PARAM, "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStopId", "()Ljava/lang/String;", "getTransportRequestIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckAssessment extends ExchangeOverviewCommand {
        private final String stopId;
        private final List<String> transportRequestIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckAssessment(String str, List<String> transportRequestIds) {
            super(null);
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            this.stopId = str;
            this.transportRequestIds = transportRequestIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CheckAssessment copy$default(CheckAssessment checkAssessment, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = checkAssessment.stopId;
            }
            if ((i2 & 2) != 0) {
                list = checkAssessment.transportRequestIds;
            }
            return checkAssessment.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> component2() {
            return this.transportRequestIds;
        }

        public final CheckAssessment copy(String stopId, List<String> transportRequestIds) {
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            return new CheckAssessment(stopId, transportRequestIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckAssessment)) {
                return false;
            }
            CheckAssessment checkAssessment = (CheckAssessment) other;
            return Intrinsics.areEqual(this.stopId, checkAssessment.stopId) && Intrinsics.areEqual(this.transportRequestIds, checkAssessment.transportRequestIds);
        }

        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> getTransportRequestIds() {
            return this.transportRequestIds;
        }

        public int hashCode() {
            String str = this.stopId;
            return this.transportRequestIds.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("CheckAssessment(stopId=", this.stopId, ", transportRequestIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.transportRequestIds);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$ShowSkipStopsDialog;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowSkipStopsDialog extends ExchangeOverviewCommand {
        public static final ShowSkipStopsDialog INSTANCE = new ShowSkipStopsDialog();

        private ShowSkipStopsDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExchangeOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand$VerifyExchange;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewCommand;", "result", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewResult;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewResult;)V", "getResult", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VerifyExchange extends ExchangeOverviewCommand {
        private final ExchangeOverviewResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerifyExchange(ExchangeOverviewResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ VerifyExchange copy$default(VerifyExchange verifyExchange, ExchangeOverviewResult exchangeOverviewResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOverviewResult = verifyExchange.result;
            }
            return verifyExchange.copy(exchangeOverviewResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeOverviewResult getResult() {
            return this.result;
        }

        public final VerifyExchange copy(ExchangeOverviewResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new VerifyExchange(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VerifyExchange) && Intrinsics.areEqual(this.result, ((VerifyExchange) other).result);
        }

        public final ExchangeOverviewResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "VerifyExchange(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ExchangeOverviewCommand() {
    }

    public /* synthetic */ ExchangeOverviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
