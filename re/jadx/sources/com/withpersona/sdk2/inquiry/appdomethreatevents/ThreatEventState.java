package com.withpersona.sdk2.inquiry.appdomethreatevents;

import a.Q$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThreatEventState.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ThreatEventState {
    public static final Companion Companion = new Companion(0);
    private static final List<String> knownThreatEventNames = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"RootedDevice", "DebuggerThreatDetected", "AppIsDebuggable", "AppIntegrityError", "EmulatorFound", "GoogleEmulatorDetected", "MagiskManagerDetected", "FridaDetected", "FridaCustomDetected", "DetectUnlockedBootloader", "KernelSUDetected", "HookFrameworkDetected", "OsRemountDetected", "FridaAttachDetected", "FridaSpawnDetected", "ZygiskDetected", "DetectCustomRom"});
    public final Map<String, EventMetadata> eventsSeen;

    /* JADX INFO: compiled from: ThreatEventState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/appdomethreatevents/ThreatEventState$Companion;", "", "<init>", "()V", "appdome-threatevents_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: ThreatEventState.kt */
    public static final class EventMetadata {
        public final String reasonData;
        public final String timestamp;

        public EventMetadata(String str, String str2) {
            this.reasonData = str;
            this.timestamp = str2;
        }

        public static EventMetadata copy$default(EventMetadata eventMetadata, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = eventMetadata.reasonData;
            }
            if ((i2 & 2) != 0) {
                str2 = eventMetadata.timestamp;
            }
            eventMetadata.getClass();
            return new EventMetadata(str, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventMetadata)) {
                return false;
            }
            EventMetadata eventMetadata = (EventMetadata) obj;
            return Intrinsics.areEqual(this.reasonData, eventMetadata.reasonData) && Intrinsics.areEqual(this.timestamp, eventMetadata.timestamp);
        }

        public final int hashCode() {
            String str = this.reasonData;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.timestamp;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return Q$$ExternalSyntheticOutline0.m("EventMetadata(reasonData=", this.reasonData, ", timestamp=", this.timestamp, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ThreatEventState(Map<String, EventMetadata> eventsSeen) {
        Intrinsics.checkNotNullParameter(eventsSeen, "eventsSeen");
        this.eventsSeen = eventsSeen;
    }

    public static ThreatEventState copy$default(ThreatEventState threatEventState, Map eventsSeen, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventsSeen = threatEventState.eventsSeen;
        }
        threatEventState.getClass();
        Intrinsics.checkNotNullParameter(eventsSeen, "eventsSeen");
        return new ThreatEventState(eventsSeen);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ThreatEventState) && Intrinsics.areEqual(this.eventsSeen, ((ThreatEventState) obj).eventsSeen);
    }

    public final int hashCode() {
        return this.eventsSeen.hashCode();
    }

    public final String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("ThreatEventState(eventsSeen=", CrashDetailKeys.CLOSED_PARENTHESIS, this.eventsSeen);
    }
}
