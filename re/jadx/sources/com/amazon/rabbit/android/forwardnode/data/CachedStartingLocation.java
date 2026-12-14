package com.amazon.rabbit.android.forwardnode.data;

import com.amazon.omwbuseyservice.types.StartingLocationType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MMLCStore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation;", "", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Available", "Unavailable", "NotCached", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$Available;", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$NotCached;", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$Unavailable;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CachedStartingLocation {
    private final String key;

    /* JADX INFO: compiled from: MMLCStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$Available;", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation;", "locationType", "Lcom/amazon/omwbuseyservice/types/StartingLocationType;", "<init>", "(Lcom/amazon/omwbuseyservice/types/StartingLocationType;)V", "getLocationType", "()Lcom/amazon/omwbuseyservice/types/StartingLocationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Available extends CachedStartingLocation {
        private final StartingLocationType locationType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(StartingLocationType locationType) {
            super(locationType.name(), null);
            Intrinsics.checkNotNullParameter(locationType, "locationType");
            this.locationType = locationType;
        }

        public static /* synthetic */ Available copy$default(Available available, StartingLocationType startingLocationType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                startingLocationType = available.locationType;
            }
            return available.copy(startingLocationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StartingLocationType getLocationType() {
            return this.locationType;
        }

        public final Available copy(StartingLocationType locationType) {
            Intrinsics.checkNotNullParameter(locationType, "locationType");
            return new Available(locationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Available) && this.locationType == ((Available) other).locationType;
        }

        public final StartingLocationType getLocationType() {
            return this.locationType;
        }

        public int hashCode() {
            return this.locationType.hashCode();
        }

        public String toString() {
            return "Available(locationType=" + this.locationType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MMLCStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$NotCached;", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotCached extends CachedStartingLocation {
        public static final NotCached INSTANCE = new NotCached();

        private NotCached() {
            super("NOT_CACHED", null);
        }
    }

    /* JADX INFO: compiled from: MMLCStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation$Unavailable;", "Lcom/amazon/rabbit/android/forwardnode/data/CachedStartingLocation;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unavailable extends CachedStartingLocation {
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
            super("UNAVAILABLE", null);
        }
    }

    private CachedStartingLocation(String str) {
        this.key = str;
    }

    public /* synthetic */ CachedStartingLocation(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getKey() {
        return this.key;
    }
}
