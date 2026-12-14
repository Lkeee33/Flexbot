package com.amazon.rabbit.android.displaysummary;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand;", "", "<init>", "()V", "LoadDisplaySummaryMap", PickupPreReqMetricsDelegateImpl.FINISH, "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand$Finish;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand$LoadDisplaySummaryMap;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayRejectedItemsCommand {

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand$Finish;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends DisplayRejectedItemsCommand {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand$LoadDisplaySummaryMap;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsCommand;", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "", "<init>", "(Ljava/util/List;)V", "getTrIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadDisplaySummaryMap extends DisplayRejectedItemsCommand {
        private final List<String> trIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadDisplaySummaryMap(List<String> trIds) {
            super(null);
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            this.trIds = trIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoadDisplaySummaryMap copy$default(LoadDisplaySummaryMap loadDisplaySummaryMap, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = loadDisplaySummaryMap.trIds;
            }
            return loadDisplaySummaryMap.copy(list);
        }

        public final List<String> component1() {
            return this.trIds;
        }

        public final LoadDisplaySummaryMap copy(List<String> trIds) {
            Intrinsics.checkNotNullParameter(trIds, "trIds");
            return new LoadDisplaySummaryMap(trIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadDisplaySummaryMap) && Intrinsics.areEqual(this.trIds, ((LoadDisplaySummaryMap) other).trIds);
        }

        public final List<String> getTrIds() {
            return this.trIds;
        }

        public int hashCode() {
            return this.trIds.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("LoadDisplaySummaryMap(trIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.trIds);
        }
    }

    private DisplayRejectedItemsCommand() {
    }

    public /* synthetic */ DisplayRejectedItemsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
