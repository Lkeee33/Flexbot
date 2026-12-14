package coil3.memory;

import a.F$$ExternalSyntheticOutline0;
import android.content.Context;
import coil3.Image;
import coil3.util.Collections_jvmCommonKt;
import coil3.util.ContextsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MemoryCache {

    /* JADX INFO: compiled from: MemoryCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/memory/MemoryCache$Builder;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public MemoryCache$Builder$$ExternalSyntheticLambda0 maxSizeBytesFactory;

        private static final long maxSizeBytes$lambda$1$lambda$0(long j2) {
            return j2;
        }

        public static Builder maxSizePercent$default(Builder builder, Context context, double d2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                d2 = ContextsKt.defaultMemoryCacheSizePercent(context);
            }
            builder.getClass();
            if (0.0d > d2 || d2 > 1.0d) {
                throw new IllegalArgumentException("percent must be in the range [0.0, 1.0].");
            }
            builder.maxSizeBytesFactory = new MemoryCache$Builder$$ExternalSyntheticLambda0(d2, context);
            return builder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long maxSizePercent$lambda$5$lambda$4(double d2, Context context) {
            return (long) (d2 * ContextsKt.totalAvailableMemoryBytes(context));
        }
    }

    /* JADX INFO: compiled from: MemoryCache.kt */
    public static final class Key {
        public final Map<String, String> extras;
        public final String key;

        public Key(String str, Map<String, String> map) {
            this.key = str;
            this.extras = Collections_jvmCommonKt.toImmutableMap(map);
        }

        public static Key copy$default(Key key, String str, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = key.key;
            }
            if ((i2 & 2) != 0) {
                map = key.extras;
            }
            key.getClass();
            return new Key(str, map);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return Intrinsics.areEqual(this.key, key.key) && Intrinsics.areEqual(this.extras, key.extras);
        }

        public final int hashCode() {
            return this.extras.hashCode() + (this.key.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Key(key=");
            sb.append(this.key);
            sb.append(", extras=");
            return F$$ExternalSyntheticOutline0.m(sb, (Map) this.extras, ')');
        }
    }

    /* JADX INFO: compiled from: MemoryCache.kt */
    public static final class Value {
        public final Map<String, Object> extras;
        public final Image image;

        public Value(Image image, Map<String, ? extends Object> map) {
            this.image = image;
            this.extras = Collections_jvmCommonKt.toImmutableMap(map);
        }

        public static Value copy$default(Value value, Image image, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                image = value.image;
            }
            if ((i2 & 2) != 0) {
                map = value.extras;
            }
            value.getClass();
            return new Value(image, map);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return false;
            }
            Value value = (Value) obj;
            return Intrinsics.areEqual(this.image, value.image) && Intrinsics.areEqual(this.extras, value.extras);
        }

        public final int hashCode() {
            return this.extras.hashCode() + (this.image.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Value(image=");
            sb.append(this.image);
            sb.append(", extras=");
            return F$$ExternalSyntheticOutline0.m(sb, (Map) this.extras, ')');
        }
    }

    void clear();

    Value get(Key key);

    long getSize();

    void set(Key key, Value value);

    void trimToSize(long j2);
}
