package com.amazon.flex.scheduling.instantoffers.reach;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationHealthEvaluator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0010\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0082\u0001\u0010\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "", "LocationOn", "LocationOff", "AlwaysAllowed", "WhileUsingOnly", "WhileUsingOnlyWithNoAlternative", "LocationAccessOff", "PreciseLocationOn", "PreciseLocationOff", "RecentAccurateFix", "WaitingForFirstFix", "NoFixYet", "StaleFix", "InaccurateFix", "NeedsLocation", "NeedsLocationAccess", "NeedsPreciseLocation", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$AlwaysAllowed;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$InaccurateFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationAccessOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationOn;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsLocation;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsLocationAccess;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsPreciseLocation;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NoFixYet;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$PreciseLocationOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$PreciseLocationOn;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$RecentAccurateFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$StaleFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WaitingForFirstFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WhileUsingOnly;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WhileUsingOnlyWithNoAlternative;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationHealthFinding {

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$AlwaysAllowed;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AlwaysAllowed implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final AlwaysAllowed INSTANCE = new AlwaysAllowed();

        private AlwaysAllowed() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$InaccurateFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "accuracyMeters", "", "<init>", "(F)V", "getAccuracyMeters", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InaccurateFix implements LocationHealthFinding {
        public static final int $stable = 0;
        private final float accuracyMeters;

        public InaccurateFix(float f2) {
            this.accuracyMeters = f2;
        }

        public static /* synthetic */ InaccurateFix copy$default(InaccurateFix inaccurateFix, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f2 = inaccurateFix.accuracyMeters;
            }
            return inaccurateFix.copy(f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getAccuracyMeters() {
            return this.accuracyMeters;
        }

        public final InaccurateFix copy(float accuracyMeters) {
            return new InaccurateFix(accuracyMeters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InaccurateFix) && Float.compare(this.accuracyMeters, ((InaccurateFix) other).accuracyMeters) == 0;
        }

        public final float getAccuracyMeters() {
            return this.accuracyMeters;
        }

        public int hashCode() {
            return Float.hashCode(this.accuracyMeters);
        }

        public String toString() {
            return "InaccurateFix(accuracyMeters=" + this.accuracyMeters + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationAccessOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocationAccessOff implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final LocationAccessOff INSTANCE = new LocationAccessOff();

        private LocationAccessOff() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocationOff implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final LocationOff INSTANCE = new LocationOff();

        private LocationOff() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$LocationOn;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LocationOn implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final LocationOn INSTANCE = new LocationOn();

        private LocationOn() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsLocation;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NeedsLocation implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final NeedsLocation INSTANCE = new NeedsLocation();

        private NeedsLocation() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsLocationAccess;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NeedsLocationAccess implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final NeedsLocationAccess INSTANCE = new NeedsLocationAccess();

        private NeedsLocationAccess() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NeedsPreciseLocation;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NeedsPreciseLocation implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final NeedsPreciseLocation INSTANCE = new NeedsPreciseLocation();

        private NeedsPreciseLocation() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$NoFixYet;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoFixYet implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final NoFixYet INSTANCE = new NoFixYet();

        private NoFixYet() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$PreciseLocationOff;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PreciseLocationOff implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final PreciseLocationOff INSTANCE = new PreciseLocationOff();

        private PreciseLocationOff() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$PreciseLocationOn;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PreciseLocationOn implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final PreciseLocationOn INSTANCE = new PreciseLocationOn();

        private PreciseLocationOn() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$RecentAccurateFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecentAccurateFix implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final RecentAccurateFix INSTANCE = new RecentAccurateFix();

        private RecentAccurateFix() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$StaleFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StaleFix implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final StaleFix INSTANCE = new StaleFix();

        private StaleFix() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WaitingForFirstFix;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WaitingForFirstFix implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final WaitingForFirstFix INSTANCE = new WaitingForFirstFix();

        private WaitingForFirstFix() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WhileUsingOnly;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WhileUsingOnly implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final WhileUsingOnly INSTANCE = new WhileUsingOnly();

        private WhileUsingOnly() {
        }
    }

    /* JADX INFO: compiled from: LocationHealthEvaluator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding$WhileUsingOnlyWithNoAlternative;", "Lcom/amazon/flex/scheduling/instantoffers/reach/LocationHealthFinding;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WhileUsingOnlyWithNoAlternative implements LocationHealthFinding {
        public static final int $stable = 0;
        public static final WhileUsingOnlyWithNoAlternative INSTANCE = new WhileUsingOnlyWithNoAlternative();

        private WhileUsingOnlyWithNoAlternative() {
        }
    }
}
