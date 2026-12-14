package com.amazon.rabbit.callsupportdischarge;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CallSupportDischargeInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent;", "", "<init>", "()V", "CallSupport", "Continue", "Initialize", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$CallSupport;", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$Continue;", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$Initialize;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CallSupportDischargeEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CallSupportDischargeInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$CallSupport;", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CallSupport extends CallSupportDischargeEvent {
        public static final int $stable = 0;
        public static final CallSupport INSTANCE = new CallSupport();

        private CallSupport() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CallSupport);
        }

        public int hashCode() {
            return 853367942;
        }

        public String toString() {
            return "CallSupport";
        }
    }

    /* JADX INFO: compiled from: CallSupportDischargeInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$Continue;", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Continue extends CallSupportDischargeEvent {
        public static final int $stable = 0;
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Continue);
        }

        public int hashCode() {
            return 2036323282;
        }

        public String toString() {
            return "Continue";
        }
    }

    /* JADX INFO: compiled from: CallSupportDischargeInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent$Initialize;", "Lcom/amazon/rabbit/callsupportdischarge/CallSupportDischargeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends CallSupportDischargeEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return -1106422789;
        }

        public String toString() {
            return "Initialize";
        }
    }

    private CallSupportDischargeEvent() {
    }

    public /* synthetic */ CallSupportDischargeEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
