package com.amazon.rabbit.doorstepservices.presentation.fresh.showinvoicereconciliation;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "", "<init>", "()V", "ViewLoaded", "OnItemReasonCodeSelected", "OnContinueButtonPressed", "OnGreenCheckIconShown", "ViewResumed", "ViewPaused", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnContinueButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnGreenCheckIconShown;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnItemReasonCodeSelected;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewLoaded;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewPaused;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewResumed;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowInvoiceReconciliationEvent {

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnContinueButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnContinueButtonPressed extends ShowInvoiceReconciliationEvent {
        public static final OnContinueButtonPressed INSTANCE = new OnContinueButtonPressed();

        private OnContinueButtonPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnGreenCheckIconShown;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnGreenCheckIconShown extends ShowInvoiceReconciliationEvent {
        public static final OnGreenCheckIconShown INSTANCE = new OnGreenCheckIconShown();

        private OnGreenCheckIconShown() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$OnItemReasonCodeSelected;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "reasonCodePosition", "", "bagId", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getItemId", "()Ljava/lang/String;", "getReasonCodePosition", "()I", "getBagId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnItemReasonCodeSelected extends ShowInvoiceReconciliationEvent {
        private final String bagId;
        private final String itemId;
        private final int reasonCodePosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnItemReasonCodeSelected(String itemId, int i2, String bagId) {
            super(null);
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(bagId, "bagId");
            this.itemId = itemId;
            this.reasonCodePosition = i2;
            this.bagId = bagId;
        }

        public static /* synthetic */ OnItemReasonCodeSelected copy$default(OnItemReasonCodeSelected onItemReasonCodeSelected, String str, int i2, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = onItemReasonCodeSelected.itemId;
            }
            if ((i3 & 2) != 0) {
                i2 = onItemReasonCodeSelected.reasonCodePosition;
            }
            if ((i3 & 4) != 0) {
                str2 = onItemReasonCodeSelected.bagId;
            }
            return onItemReasonCodeSelected.copy(str, i2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getReasonCodePosition() {
            return this.reasonCodePosition;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBagId() {
            return this.bagId;
        }

        public final OnItemReasonCodeSelected copy(String itemId, int reasonCodePosition, String bagId) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Intrinsics.checkNotNullParameter(bagId, "bagId");
            return new OnItemReasonCodeSelected(itemId, reasonCodePosition, bagId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnItemReasonCodeSelected)) {
                return false;
            }
            OnItemReasonCodeSelected onItemReasonCodeSelected = (OnItemReasonCodeSelected) other;
            return Intrinsics.areEqual(this.itemId, onItemReasonCodeSelected.itemId) && this.reasonCodePosition == onItemReasonCodeSelected.reasonCodePosition && Intrinsics.areEqual(this.bagId, onItemReasonCodeSelected.bagId);
        }

        public final String getBagId() {
            return this.bagId;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final int getReasonCodePosition() {
            return this.reasonCodePosition;
        }

        public int hashCode() {
            return this.bagId.hashCode() + F$$ExternalSyntheticOutline0.m(this.reasonCodePosition, this.itemId.hashCode() * 31, 31);
        }

        public String toString() {
            String str = this.itemId;
            int i2 = this.reasonCodePosition;
            return G$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "OnItemReasonCodeSelected(itemId=", str, ", reasonCodePosition=", ", bagId="), this.bagId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewLoaded;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "stopId", "", "itemIdToReasonCodePositionMap", "", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getStopId", "()Ljava/lang/String;", "getItemIdToReasonCodePositionMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewLoaded extends ShowInvoiceReconciliationEvent {
        private final Map<String, Integer> itemIdToReasonCodePositionMap;
        private final String stopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewLoaded(String stopId, Map<String, Integer> itemIdToReasonCodePositionMap) {
            super(null);
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(itemIdToReasonCodePositionMap, "itemIdToReasonCodePositionMap");
            this.stopId = stopId;
            this.itemIdToReasonCodePositionMap = itemIdToReasonCodePositionMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewLoaded copy$default(ViewLoaded viewLoaded, String str, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = viewLoaded.stopId;
            }
            if ((i2 & 2) != 0) {
                map = viewLoaded.itemIdToReasonCodePositionMap;
            }
            return viewLoaded.copy(str, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final Map<String, Integer> component2() {
            return this.itemIdToReasonCodePositionMap;
        }

        public final ViewLoaded copy(String stopId, Map<String, Integer> itemIdToReasonCodePositionMap) {
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(itemIdToReasonCodePositionMap, "itemIdToReasonCodePositionMap");
            return new ViewLoaded(stopId, itemIdToReasonCodePositionMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewLoaded)) {
                return false;
            }
            ViewLoaded viewLoaded = (ViewLoaded) other;
            return Intrinsics.areEqual(this.stopId, viewLoaded.stopId) && Intrinsics.areEqual(this.itemIdToReasonCodePositionMap, viewLoaded.itemIdToReasonCodePositionMap);
        }

        public final Map<String, Integer> getItemIdToReasonCodePositionMap() {
            return this.itemIdToReasonCodePositionMap;
        }

        public final String getStopId() {
            return this.stopId;
        }

        public int hashCode() {
            return this.itemIdToReasonCodePositionMap.hashCode() + (this.stopId.hashCode() * 31);
        }

        public String toString() {
            return "ViewLoaded(stopId=" + this.stopId + ", itemIdToReasonCodePositionMap=" + this.itemIdToReasonCodePositionMap + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewPaused;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewPaused extends ShowInvoiceReconciliationEvent {
        public static final ViewPaused INSTANCE = new ViewPaused();

        private ViewPaused() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ShowInvoiceReconciliationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent$ViewResumed;", "Lcom/amazon/rabbit/doorstepservices/presentation/fresh/showinvoicereconciliation/ShowInvoiceReconciliationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewResumed extends ShowInvoiceReconciliationEvent {
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }
    }

    private ShowInvoiceReconciliationEvent() {
    }

    public /* synthetic */ ShowInvoiceReconciliationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
