package com.amazon.rabbit.android.onroad.presentation.stopsummary;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand;", "", "<init>", "()V", "OneClickExit", "Complete", "BridgeToWork", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$BridgeToWork;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$OneClickExit;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StopSummaryCommand {

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$BridgeToWork;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BridgeToWork extends StopSummaryCommand {
        public static final BridgeToWork INSTANCE = new BridgeToWork();

        private BridgeToWork() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BridgeToWork);
        }

        public int hashCode() {
            return 1544197527;
        }

        public String toString() {
            return "BridgeToWork";
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand;", "action", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryAction;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryAction;)V", "getAction$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryAction;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends StopSummaryCommand {
        private final StopSummaryAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(StopSummaryAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, StopSummaryAction stopSummaryAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stopSummaryAction = complete.action;
            }
            return complete.copy(stopSummaryAction);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final StopSummaryAction getAction() {
            return this.action;
        }

        public final Complete copy(StopSummaryAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Complete(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.action == ((Complete) other).action;
        }

        public final StopSummaryAction getAction$RabbitAndroidOnRoad_release() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "Complete(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand$OneClickExit;", "Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/StopSummaryCommand;", "stopId", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStopId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getSubstopIds$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OneClickExit extends StopSummaryCommand {
        private final String stopId;
        private final List<String> substopIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneClickExit(String stopId, List<String> substopIds) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopIds, "substopIds");
            this.stopId = stopId;
            this.substopIds = substopIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OneClickExit copy$default(OneClickExit oneClickExit, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = oneClickExit.stopId;
            }
            if ((i2 & 2) != 0) {
                list = oneClickExit.substopIds;
            }
            return oneClickExit.copy(str, list);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> component2$RabbitAndroidOnRoad_release() {
            return this.substopIds;
        }

        public final OneClickExit copy(String stopId, List<String> substopIds) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopIds, "substopIds");
            return new OneClickExit(stopId, substopIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneClickExit)) {
                return false;
            }
            OneClickExit oneClickExit = (OneClickExit) other;
            return Intrinsics.areEqual(this.stopId, oneClickExit.stopId) && Intrinsics.areEqual(this.substopIds, oneClickExit.substopIds);
        }

        public final String getStopId$RabbitAndroidOnRoad_release() {
            return this.stopId;
        }

        public final List<String> getSubstopIds$RabbitAndroidOnRoad_release() {
            return this.substopIds;
        }

        public int hashCode() {
            return this.substopIds.hashCode() + (this.stopId.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("OneClickExit(stopId=", this.stopId, ", substopIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substopIds);
        }
    }

    private StopSummaryCommand() {
    }

    public /* synthetic */ StopSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
