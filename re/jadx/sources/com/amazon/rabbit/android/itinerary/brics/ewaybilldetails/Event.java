package com.amazon.rabbit.android.itinerary.brics.ewaybilldetails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWayBillDetailsInteractor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event;", "", "<init>", "()V", "RenderData", "NextClick", "PreviousClick", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$NextClick;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$PreviousClick;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$RenderData;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Event {

    /* JADX INFO: compiled from: EWayBillDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$NextClick;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event;", "selectedIndex", "", "data", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "<init>", "(ILcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;)V", "getSelectedIndex", "()I", "getData", "()Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NextClick extends Event {
        private final EWayBillData data;
        private final int selectedIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NextClick(int i2, EWayBillData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.selectedIndex = i2;
            this.data = data;
        }

        public static /* synthetic */ NextClick copy$default(NextClick nextClick, int i2, EWayBillData eWayBillData, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = nextClick.selectedIndex;
            }
            if ((i3 & 2) != 0) {
                eWayBillData = nextClick.data;
            }
            return nextClick.copy(i2, eWayBillData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EWayBillData getData() {
            return this.data;
        }

        public final NextClick copy(int selectedIndex, EWayBillData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new NextClick(selectedIndex, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextClick)) {
                return false;
            }
            NextClick nextClick = (NextClick) other;
            return this.selectedIndex == nextClick.selectedIndex && Intrinsics.areEqual(this.data, nextClick.data);
        }

        public final EWayBillData getData() {
            return this.data;
        }

        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        public int hashCode() {
            return this.data.hashCode() + (Integer.hashCode(this.selectedIndex) * 31);
        }

        public String toString() {
            return "NextClick(selectedIndex=" + this.selectedIndex + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EWayBillDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$PreviousClick;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event;", "selectedIndex", "", "data", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "<init>", "(ILcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;)V", "getSelectedIndex", "()I", "getData", "()Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PreviousClick extends Event {
        private final EWayBillData data;
        private final int selectedIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreviousClick(int i2, EWayBillData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.selectedIndex = i2;
            this.data = data;
        }

        public static /* synthetic */ PreviousClick copy$default(PreviousClick previousClick, int i2, EWayBillData eWayBillData, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = previousClick.selectedIndex;
            }
            if ((i3 & 2) != 0) {
                eWayBillData = previousClick.data;
            }
            return previousClick.copy(i2, eWayBillData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EWayBillData getData() {
            return this.data;
        }

        public final PreviousClick copy(int selectedIndex, EWayBillData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new PreviousClick(selectedIndex, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviousClick)) {
                return false;
            }
            PreviousClick previousClick = (PreviousClick) other;
            return this.selectedIndex == previousClick.selectedIndex && Intrinsics.areEqual(this.data, previousClick.data);
        }

        public final EWayBillData getData() {
            return this.data;
        }

        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        public int hashCode() {
            return this.data.hashCode() + (Integer.hashCode(this.selectedIndex) * 31);
        }

        public String toString() {
            return "PreviousClick(selectedIndex=" + this.selectedIndex + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: EWayBillDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event$RenderData;", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/Event;", "selectedIndex", "", "data", "Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "<init>", "(ILcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;)V", "getSelectedIndex", "()I", "getData", "()Lcom/amazon/rabbit/android/itinerary/brics/ewaybilldetails/EWayBillData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderData extends Event {
        private final EWayBillData data;
        private final int selectedIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderData(int i2, EWayBillData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.selectedIndex = i2;
            this.data = data;
        }

        public static /* synthetic */ RenderData copy$default(RenderData renderData, int i2, EWayBillData eWayBillData, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = renderData.selectedIndex;
            }
            if ((i3 & 2) != 0) {
                eWayBillData = renderData.data;
            }
            return renderData.copy(i2, eWayBillData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EWayBillData getData() {
            return this.data;
        }

        public final RenderData copy(int selectedIndex, EWayBillData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new RenderData(selectedIndex, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderData)) {
                return false;
            }
            RenderData renderData = (RenderData) other;
            return this.selectedIndex == renderData.selectedIndex && Intrinsics.areEqual(this.data, renderData.data);
        }

        public final EWayBillData getData() {
            return this.data;
        }

        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        public int hashCode() {
            return this.data.hashCode() + (Integer.hashCode(this.selectedIndex) * 31);
        }

        public String toString() {
            return "RenderData(selectedIndex=" + this.selectedIndex + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private Event() {
    }

    public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
