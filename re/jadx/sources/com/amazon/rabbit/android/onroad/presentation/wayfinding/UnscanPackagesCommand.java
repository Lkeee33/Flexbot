package com.amazon.rabbit.android.onroad.presentation.wayfinding;

import a.L$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnscanPackagesViewModel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand;", "", "<init>", "()V", "LoadData", "Dismiss", PickupPreReqMetricsDelegateImpl.FINISH, "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$Dismiss;", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$Finish;", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$LoadData;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UnscanPackagesCommand {

    /* JADX INFO: compiled from: UnscanPackagesViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$Dismiss;", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Dismiss extends UnscanPackagesCommand {
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UnscanPackagesViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$Finish;", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand;", "unscannedTrIds", "", "", "<init>", "(Ljava/util/Set;)V", "getUnscannedTrIds", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Finish extends UnscanPackagesCommand {
        private final Set<String> unscannedTrIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Finish(Set<String> unscannedTrIds) {
            super(null);
            Intrinsics.checkNotNullParameter(unscannedTrIds, "unscannedTrIds");
            this.unscannedTrIds = unscannedTrIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Finish copy$default(Finish finish, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = finish.unscannedTrIds;
            }
            return finish.copy(set);
        }

        public final Set<String> component1() {
            return this.unscannedTrIds;
        }

        public final Finish copy(Set<String> unscannedTrIds) {
            Intrinsics.checkNotNullParameter(unscannedTrIds, "unscannedTrIds");
            return new Finish(unscannedTrIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Finish) && Intrinsics.areEqual(this.unscannedTrIds, ((Finish) other).unscannedTrIds);
        }

        public final Set<String> getUnscannedTrIds() {
            return this.unscannedTrIds;
        }

        public int hashCode() {
            return this.unscannedTrIds.hashCode();
        }

        public String toString() {
            return L$$ExternalSyntheticOutline0.m("Finish(unscannedTrIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unscannedTrIds);
        }
    }

    /* JADX INFO: compiled from: UnscanPackagesViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand$LoadData;", "Lcom/amazon/rabbit/android/onroad/presentation/wayfinding/UnscanPackagesCommand;", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;)V", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadData extends UnscanPackagesCommand {
        private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadData(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            super(null);
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
        }

        public static /* synthetic */ LoadData copy$default(LoadData loadData, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stopKeysAndSubstopKeys = loadData.stopKeysAndSubstopKeys;
            }
            return loadData.copy(stopKeysAndSubstopKeys);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
            return this.stopKeysAndSubstopKeys;
        }

        public final LoadData copy(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
            Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
            return new LoadData(stopKeysAndSubstopKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadData) && Intrinsics.areEqual(this.stopKeysAndSubstopKeys, ((LoadData) other).stopKeysAndSubstopKeys);
        }

        public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
            return this.stopKeysAndSubstopKeys;
        }

        public int hashCode() {
            return this.stopKeysAndSubstopKeys.hashCode();
        }

        public String toString() {
            return "LoadData(stopKeysAndSubstopKeys=" + this.stopKeysAndSubstopKeys + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private UnscanPackagesCommand() {
    }

    public /* synthetic */ UnscanPackagesCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
