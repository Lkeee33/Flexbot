package com.amazon.rabbit.android.map.brics;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TripRequestEvent.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/TripRequestEvent;", "", "<init>", "()V", GuidanceActions.COMPLETED, "Failed", "Canceled", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Canceled;", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Completed;", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Failed;", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TripRequestEvent {

    /* JADX INFO: compiled from: TripRequestEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Canceled;", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent;", "<init>", "()V", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Canceled extends TripRequestEvent {
        public static final Canceled INSTANCE = new Canceled();

        private Canceled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TripRequestEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Completed;", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent;", "<init>", "()V", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Completed extends TripRequestEvent {
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TripRequestEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/TripRequestEvent$Failed;", "Lcom/amazon/rabbit/android/map/brics/TripRequestEvent;", "isTerminal", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed extends TripRequestEvent {
        private final boolean isTerminal;

        public Failed(boolean z2) {
            super(null);
            this.isTerminal = z2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = failed.isTerminal;
            }
            return failed.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsTerminal() {
            return this.isTerminal;
        }

        public final Failed copy(boolean isTerminal) {
            return new Failed(isTerminal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.isTerminal == ((Failed) other).isTerminal;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isTerminal);
        }

        public final boolean isTerminal() {
            return this.isTerminal;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Failed(isTerminal=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isTerminal);
        }
    }

    private TripRequestEvent() {
    }

    public /* synthetic */ TripRequestEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
