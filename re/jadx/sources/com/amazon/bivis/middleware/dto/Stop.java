package com.amazon.bivis.middleware.dto;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.metrics.StateEventScope;
import com.amazon.transportstops.model.SequenceActivityStatus;
import com.eze.api.EzeAPIConstants;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: Stop.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0003ABCBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0012HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001a¨\u0006D"}, d2 = {"Lcom/amazon/bivis/middleware/dto/Stop;", "", "id", "", InquiryField.FloatField.TYPE2, "", "type", "Lcom/amazon/bivis/middleware/dto/Stop$Type;", "state", "Lcom/amazon/bivis/middleware/dto/Stop$State;", EzeAPIConstants.KEY_CUSTOMER_NAME, PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/bivis/middleware/dto/Address;", "lastActionTime", "Lorg/joda/time/DateTime;", "timeWindow", "Lcom/amazon/bivis/middleware/dto/LocalTimeInterval;", "exceptionState", "Lcom/amazon/bivis/middleware/dto/Stop$ExceptionState;", "trCount", "subStopsCount", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, "directions", "<init>", "(Ljava/lang/String;ILcom/amazon/bivis/middleware/dto/Stop$Type;Lcom/amazon/bivis/middleware/dto/Stop$State;Ljava/lang/String;Lcom/amazon/bivis/middleware/dto/Address;Lorg/joda/time/DateTime;Lcom/amazon/bivis/middleware/dto/LocalTimeInterval;Lcom/amazon/bivis/middleware/dto/Stop$ExceptionState;IILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getNumber", "()I", "getType", "()Lcom/amazon/bivis/middleware/dto/Stop$Type;", "getState", "()Lcom/amazon/bivis/middleware/dto/Stop$State;", "getCustomerName", "getAddress", "()Lcom/amazon/bivis/middleware/dto/Address;", "getLastActionTime", "()Lorg/joda/time/DateTime;", "getTimeWindow", "()Lcom/amazon/bivis/middleware/dto/LocalTimeInterval;", "getExceptionState", "()Lcom/amazon/bivis/middleware/dto/Stop$ExceptionState;", "getTrCount", "getSubStopsCount", "getNotes", "getDirections", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "toString", "Type", StateEventScope.eventScopeName, "ExceptionState", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Stop {
    private final Address address;
    private final String customerName;
    private final String directions;
    private final ExceptionState exceptionState;
    private final String id;
    private final DateTime lastActionTime;
    private final String notes;
    private final int number;
    private final State state;
    private final int subStopsCount;
    private final LocalTimeInterval timeWindow;
    private final int trCount;
    private final Type type;

    /* JADX INFO: compiled from: Stop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/middleware/dto/Stop$ExceptionState;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "REJECTED", "PARTIALLY_DELIVERED", com.amazon.transportstops.model.ExceptionState.UNACTIONABLE, "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ExceptionState {
        NONE,
        REJECTED,
        PARTIALLY_DELIVERED,
        UNACTIONABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ExceptionState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Stop.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/amazon/bivis/middleware/dto/Stop$State;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "PENDING_TRAVEL", "TRAVELING_TO", SequenceActivityStatus.ARRIVED_AT, "COMPLETED", "BLOCKED", "CANCELLED", "isCurrent", "", "isCompleted", "isAvailable", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum State {
        AVAILABLE,
        PENDING_TRAVEL,
        TRAVELING_TO,
        ARRIVED_AT,
        COMPLETED,
        BLOCKED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final boolean isAvailable() {
            return this == AVAILABLE;
        }

        public final boolean isCompleted() {
            return this == COMPLETED || this == BLOCKED || this == CANCELLED;
        }

        public final boolean isCurrent() {
            return this == PENDING_TRAVEL || this == TRAVELING_TO || this == ARRIVED_AT;
        }
    }

    /* JADX INFO: compiled from: Stop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/bivis/middleware/dto/Stop$Type;", "", "<init>", "(Ljava/lang/String;I)V", "PICKUP", "DELIVERY", "EXCHANGE", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PICKUP,
        DELIVERY,
        EXCHANGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Stop(String id, int i2, Type type, State state, String str, Address address, DateTime dateTime, LocalTimeInterval localTimeInterval, ExceptionState exceptionState, int i3, int i4, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(exceptionState, "exceptionState");
        this.id = id;
        this.number = i2;
        this.type = type;
        this.state = state;
        this.customerName = str;
        this.address = address;
        this.lastActionTime = dateTime;
        this.timeWindow = localTimeInterval;
        this.exceptionState = exceptionState;
        this.trCount = i3;
        this.subStopsCount = i4;
        this.notes = str2;
        this.directions = str3;
    }

    public static /* synthetic */ Stop copy$default(Stop stop, String str, int i2, Type type, State state, String str2, Address address, DateTime dateTime, LocalTimeInterval localTimeInterval, ExceptionState exceptionState, int i3, int i4, String str3, String str4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = stop.id;
        }
        return stop.copy(str, (i5 & 2) != 0 ? stop.number : i2, (i5 & 4) != 0 ? stop.type : type, (i5 & 8) != 0 ? stop.state : state, (i5 & 16) != 0 ? stop.customerName : str2, (i5 & 32) != 0 ? stop.address : address, (i5 & 64) != 0 ? stop.lastActionTime : dateTime, (i5 & 128) != 0 ? stop.timeWindow : localTimeInterval, (i5 & 256) != 0 ? stop.exceptionState : exceptionState, (i5 & 512) != 0 ? stop.trCount : i3, (i5 & 1024) != 0 ? stop.subStopsCount : i4, (i5 & 2048) != 0 ? stop.notes : str3, (i5 & 4096) != 0 ? stop.directions : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getTrCount() {
        return this.trCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSubStopsCount() {
        return this.subStopsCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDirections() {
        return this.directions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCustomerName() {
        return this.customerName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DateTime getLastActionTime() {
        return this.lastActionTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTimeInterval getTimeWindow() {
        return this.timeWindow;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ExceptionState getExceptionState() {
        return this.exceptionState;
    }

    public final Stop copy(String id, int number, Type type, State state, String customerName, Address address, DateTime lastActionTime, LocalTimeInterval timeWindow, ExceptionState exceptionState, int trCount, int subStopsCount, String notes, String directions) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(exceptionState, "exceptionState");
        return new Stop(id, number, type, state, customerName, address, lastActionTime, timeWindow, exceptionState, trCount, subStopsCount, notes, directions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Stop)) {
            return false;
        }
        Stop stop = (Stop) other;
        return Intrinsics.areEqual(this.id, stop.id) && this.number == stop.number && this.type == stop.type && this.state == stop.state && Intrinsics.areEqual(this.customerName, stop.customerName) && Intrinsics.areEqual(this.address, stop.address) && Intrinsics.areEqual(this.lastActionTime, stop.lastActionTime) && Intrinsics.areEqual(this.timeWindow, stop.timeWindow) && this.exceptionState == stop.exceptionState && this.trCount == stop.trCount && this.subStopsCount == stop.subStopsCount && Intrinsics.areEqual(this.notes, stop.notes) && Intrinsics.areEqual(this.directions, stop.directions);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final String getDirections() {
        return this.directions;
    }

    public final ExceptionState getExceptionState() {
        return this.exceptionState;
    }

    public final String getId() {
        return this.id;
    }

    public final DateTime getLastActionTime() {
        return this.lastActionTime;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final int getNumber() {
        return this.number;
    }

    public final State getState() {
        return this.state;
    }

    public final int getSubStopsCount() {
        return this.subStopsCount;
    }

    public final LocalTimeInterval getTimeWindow() {
        return this.timeWindow;
    }

    public final int getTrCount() {
        return this.trCount;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.state.hashCode() + ((this.type.hashCode() + F$$ExternalSyntheticOutline0.m(this.number, this.id.hashCode() * 31, 31)) * 31)) * 31;
        String str = this.customerName;
        int iHashCode2 = (this.address.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        DateTime dateTime = this.lastActionTime;
        int iHashCode3 = (iHashCode2 + (dateTime == null ? 0 : dateTime.hashCode())) * 31;
        LocalTimeInterval localTimeInterval = this.timeWindow;
        int iM = F$$ExternalSyntheticOutline0.m(this.subStopsCount, F$$ExternalSyntheticOutline0.m(this.trCount, (this.exceptionState.hashCode() + ((iHashCode3 + (localTimeInterval == null ? 0 : localTimeInterval.hashCode())) * 31)) * 31, 31), 31);
        String str2 = this.notes;
        int iHashCode4 = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.directions;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        int i2 = this.number;
        Type type = this.type;
        State state = this.state;
        String str2 = this.customerName;
        Address address = this.address;
        DateTime dateTime = this.lastActionTime;
        LocalTimeInterval localTimeInterval = this.timeWindow;
        ExceptionState exceptionState = this.exceptionState;
        int i3 = this.trCount;
        int i4 = this.subStopsCount;
        String str3 = this.notes;
        String str4 = this.directions;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "Stop(id=", str, ", number=", ", type=");
        sbM.append(type);
        sbM.append(", state=");
        sbM.append(state);
        sbM.append(", customerName=");
        sbM.append(str2);
        sbM.append(", address=");
        sbM.append(address);
        sbM.append(", lastActionTime=");
        sbM.append(dateTime);
        sbM.append(", timeWindow=");
        sbM.append(localTimeInterval);
        sbM.append(", exceptionState=");
        sbM.append(exceptionState);
        sbM.append(", trCount=");
        sbM.append(i3);
        sbM.append(", subStopsCount=");
        g$$ExternalSyntheticOutline1.m(i4, ", notes=", str3, ", directions=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
