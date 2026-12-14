package coil3;

import a.F$$ExternalSyntheticOutline0;
import coil3.util.Collections_jvmCommonKt;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extras.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Extras {
    public static final Companion Companion = new Companion(0);
    public static final Extras EMPTY = new Builder().build();
    public final Map<Key<?>, Object> data;

    /* JADX INFO: compiled from: Extras.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/Extras$Builder;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public final Map<Key<?>, Object> data;

        public Builder() {
            this.data = new LinkedHashMap();
        }

        public Builder(Extras extras) {
            this.data = MapsKt__MapsKt.toMutableMap(extras.data);
        }

        public Builder(Map<Key<?>, ? extends Object> map) {
            this.data = MapsKt__MapsKt.toMutableMap(map);
        }

        public final Extras build() {
            return new Extras(Collections_jvmCommonKt.toImmutableMap(this.data));
        }

        public final void set(Key key, Object obj) {
            Map<Key<?>, Object> map = this.data;
            if (obj != null) {
                map.put(key, obj);
            } else {
                map.remove(key);
            }
        }
    }

    /* JADX INFO: compiled from: Extras.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcoil3/Extras$Companion;", "", "<init>", "()V", OfferGroupMetricKeys.EMPTY, "Lcoil3/Extras;", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: Extras.kt */
    public static final class Key<T> {
        public static final Companion Companion = new Companion(0);

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final T f55default;

        /* JADX INFO: compiled from: Extras.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/Extras$Key$Companion;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }

        public Key(T t2) {
            this.f55default = t2;
        }
    }

    public Extras(Map map) {
        this.data = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Extras) && Intrinsics.areEqual(this.data, ((Extras) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return F$$ExternalSyntheticOutline0.m(new StringBuilder("Extras(data="), (Map) this.data, ')');
    }
}
