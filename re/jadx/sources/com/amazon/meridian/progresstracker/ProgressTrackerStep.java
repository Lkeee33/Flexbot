package com.amazon.meridian.progresstracker;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressTrackerStep.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/meridian/progresstracker/ProgressTrackerStep;", "", "type", "Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Type;", "partialProgress", "", "<init>", "(Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Type;Ljava/lang/Float;)V", "getType", "()Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Type;", "getPartialProgress", "()Ljava/lang/Float;", "Ljava/lang/Float;", "trackLength", "", "getTrackLength", "()I", "component1", "component2", "copy", "(Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Type;Ljava/lang/Float;)Lcom/amazon/meridian/progresstracker/ProgressTrackerStep;", "equals", "", "other", "hashCode", "toString", "", "Type", "Alert", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProgressTrackerStep {
    public static final int $stable = 0;
    private final Float partialProgress;
    private final int trackLength;
    private final Type type;

    /* JADX INFO: compiled from: ProgressTrackerStep.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Alert;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Alert {
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Alert> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ProgressTrackerStep.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/meridian/progresstracker/ProgressTrackerStep$Type;", "", "<init>", "(Ljava/lang/String;I)V", "PAST", "FUTURE", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        PAST,
        FUTURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ProgressTrackerStep(Type type, Float f2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.partialProgress = f2;
        this.trackLength = 15;
    }

    public static /* synthetic */ ProgressTrackerStep copy$default(ProgressTrackerStep progressTrackerStep, Type type, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = progressTrackerStep.type;
        }
        if ((i2 & 2) != 0) {
            f2 = progressTrackerStep.partialProgress;
        }
        return progressTrackerStep.copy(type, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getPartialProgress() {
        return this.partialProgress;
    }

    public final ProgressTrackerStep copy(Type type, Float partialProgress) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ProgressTrackerStep(type, partialProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressTrackerStep)) {
            return false;
        }
        ProgressTrackerStep progressTrackerStep = (ProgressTrackerStep) other;
        return this.type == progressTrackerStep.type && Intrinsics.areEqual((Object) this.partialProgress, (Object) progressTrackerStep.partialProgress);
    }

    public final Float getPartialProgress() {
        return this.partialProgress;
    }

    public final int getTrackLength() {
        return this.trackLength;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Float f2 = this.partialProgress;
        return iHashCode + (f2 == null ? 0 : f2.hashCode());
    }

    public String toString() {
        return "ProgressTrackerStep(type=" + this.type + ", partialProgress=" + this.partialProgress + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
