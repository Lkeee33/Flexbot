package com.amazon.rabbit.android.lasthundredyards.models.notes;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StructuredNote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "", "<init>", "()V", "Substop", "Stop", ProfilerCategory.OTHER, "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Other;", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Stop;", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Substop;", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotesLevel {

    /* JADX INFO: compiled from: StructuredNote.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Other;", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "<init>", "()V", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Other extends NotesLevel {
        public static final Other INSTANCE = new Other();

        private Other() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: StructuredNote.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Stop;", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "stopKey", "", "substopKeys", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getStopKey", "()Ljava/lang/String;", "getSubstopKeys", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Stop extends NotesLevel {
        private final String stopKey;
        private final List<String> substopKeys;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stop(String stopKey, List<String> substopKeys) {
            super(null);
            Intrinsics.checkNotNullParameter(stopKey, "stopKey");
            Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
            this.stopKey = stopKey;
            this.substopKeys = substopKeys;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Stop copy$default(Stop stop, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stop.stopKey;
            }
            if ((i2 & 2) != 0) {
                list = stop.substopKeys;
            }
            return stop.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopKey() {
            return this.stopKey;
        }

        public final List<String> component2() {
            return this.substopKeys;
        }

        public final Stop copy(String stopKey, List<String> substopKeys) {
            Intrinsics.checkNotNullParameter(stopKey, "stopKey");
            Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
            return new Stop(stopKey, substopKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stop)) {
                return false;
            }
            Stop stop = (Stop) other;
            return Intrinsics.areEqual(this.stopKey, stop.stopKey) && Intrinsics.areEqual(this.substopKeys, stop.substopKeys);
        }

        public final String getStopKey() {
            return this.stopKey;
        }

        public final List<String> getSubstopKeys() {
            return this.substopKeys;
        }

        public int hashCode() {
            return this.substopKeys.hashCode() + (this.stopKey.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("Stop(stopKey=", this.stopKey, ", substopKeys=", CrashDetailKeys.CLOSED_PARENTHESIS, this.substopKeys);
        }
    }

    /* JADX INFO: compiled from: StructuredNote.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel$Substop;", "Lcom/amazon/rabbit/android/lasthundredyards/models/notes/NotesLevel;", "stopKey", "", "substopKey", "relatedSubstopKeysFromStop", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStopKey", "()Ljava/lang/String;", "getSubstopKey", "getRelatedSubstopKeysFromStop", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Substop extends NotesLevel {
        private final List<String> relatedSubstopKeysFromStop;
        private final String stopKey;
        private final String substopKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Substop(String stopKey, String substopKey, List<String> relatedSubstopKeysFromStop) {
            super(null);
            Intrinsics.checkNotNullParameter(stopKey, "stopKey");
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            Intrinsics.checkNotNullParameter(relatedSubstopKeysFromStop, "relatedSubstopKeysFromStop");
            this.stopKey = stopKey;
            this.substopKey = substopKey;
            this.relatedSubstopKeysFromStop = relatedSubstopKeysFromStop;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Substop copy$default(Substop substop, String str, String str2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = substop.stopKey;
            }
            if ((i2 & 2) != 0) {
                str2 = substop.substopKey;
            }
            if ((i2 & 4) != 0) {
                list = substop.relatedSubstopKeysFromStop;
            }
            return substop.copy(str, str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStopKey() {
            return this.stopKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSubstopKey() {
            return this.substopKey;
        }

        public final List<String> component3() {
            return this.relatedSubstopKeysFromStop;
        }

        public final Substop copy(String stopKey, String substopKey, List<String> relatedSubstopKeysFromStop) {
            Intrinsics.checkNotNullParameter(stopKey, "stopKey");
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            Intrinsics.checkNotNullParameter(relatedSubstopKeysFromStop, "relatedSubstopKeysFromStop");
            return new Substop(stopKey, substopKey, relatedSubstopKeysFromStop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Substop)) {
                return false;
            }
            Substop substop = (Substop) other;
            return Intrinsics.areEqual(this.stopKey, substop.stopKey) && Intrinsics.areEqual(this.substopKey, substop.substopKey) && Intrinsics.areEqual(this.relatedSubstopKeysFromStop, substop.relatedSubstopKeysFromStop);
        }

        public final List<String> getRelatedSubstopKeysFromStop() {
            return this.relatedSubstopKeysFromStop;
        }

        public final String getStopKey() {
            return this.stopKey;
        }

        public final String getSubstopKey() {
            return this.substopKey;
        }

        public int hashCode() {
            return this.relatedSubstopKeysFromStop.hashCode() + c$$ExternalSyntheticOutline0.m(this.stopKey.hashCode() * 31, 31, this.substopKey);
        }

        public String toString() {
            String str = this.stopKey;
            String str2 = this.substopKey;
            return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Substop(stopKey=", str, ", substopKey=", str2, ", relatedSubstopKeysFromStop="), this.relatedSubstopKeysFromStop, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private NotesLevel() {
    }

    public /* synthetic */ NotesLevel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
