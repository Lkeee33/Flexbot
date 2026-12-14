package aws.sdk.kotlin.runtime.config.profile;

import java.util.Collection;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: AwsConfigValue.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/runtime/config/profile/AwsConfigValue;", "", "<init>", "()V", "String", "Map", "Laws/sdk/kotlin/runtime/config/profile/AwsConfigValue$Map;", "Laws/sdk/kotlin/runtime/config/profile/AwsConfigValue$String;", "aws-config"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AwsConfigValue {

    /* JADX INFO: compiled from: AwsConfigValue.kt */
    public static final class Map extends AwsConfigValue implements java.util.Map<java.lang.String, java.lang.String>, KMappedMarker {
        public final java.util.Map<java.lang.String, java.lang.String> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Map(java.util.Map<java.lang.String, java.lang.String> value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static Map copy$default(Map map, java.util.Map value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = map.value;
            }
            map.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new Map(value);
        }

        @Override // java.util.Map
        public final void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String compute(java.lang.String str, BiFunction<? super java.lang.String, ? super java.lang.String, ? extends java.lang.String> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String computeIfAbsent(java.lang.String str, Function<? super java.lang.String, ? extends java.lang.String> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String computeIfPresent(java.lang.String str, BiFunction<? super java.lang.String, ? super java.lang.String, ? extends java.lang.String> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            if (!(obj instanceof java.lang.String)) {
                return false;
            }
            java.lang.String key = (java.lang.String) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            return this.value.containsKey(key);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            if (!(obj instanceof java.lang.String)) {
                return false;
            }
            java.lang.String value = (java.lang.String) obj;
            Intrinsics.checkNotNullParameter(value, "value");
            return this.value.containsValue(value);
        }

        @Override // java.util.Map
        public final Set<java.util.Map.Entry<java.lang.String, java.lang.String>> entrySet() {
            return this.value.entrySet();
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Map) && Intrinsics.areEqual(this.value, ((Map) obj).value);
        }

        @Override // java.util.Map
        public final java.lang.String get(Object obj) {
            if (!(obj instanceof java.lang.String)) {
                return null;
            }
            java.lang.String key = (java.lang.String) obj;
            Intrinsics.checkNotNullParameter(key, "key");
            return this.value.get(key);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return this.value.hashCode();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.value.isEmpty();
        }

        @Override // java.util.Map
        public final Set<java.lang.String> keySet() {
            return this.value.keySet();
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String merge(java.lang.String str, java.lang.String str2, BiFunction<? super java.lang.String, ? super java.lang.String, ? extends java.lang.String> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String put(java.lang.String str, java.lang.String str2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final void putAll(java.util.Map<? extends java.lang.String, ? extends java.lang.String> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String putIfAbsent(java.lang.String str, java.lang.String str2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final java.lang.String remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.String replace(java.lang.String str, java.lang.String str2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ boolean replace(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final void replaceAll(BiFunction<? super java.lang.String, ? super java.lang.String, ? extends java.lang.String> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final int size() {
            return this.value.size();
        }

        public final java.lang.String toString() {
            return this.value.toString();
        }

        @Override // java.util.Map
        public final Collection<java.lang.String> values() {
            return this.value.values();
        }
    }

    /* JADX INFO: compiled from: AwsConfigValue.kt */
    public static final class String extends AwsConfigValue {
        public final java.lang.String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public String(java.lang.String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static String copy$default(String string, java.lang.String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = string.value;
            }
            string.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new String(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof String) && Intrinsics.areEqual(this.value, ((String) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final java.lang.String toString() {
            return this.value;
        }
    }

    private AwsConfigValue() {
    }

    public /* synthetic */ AwsConfigValue(int i2) {
        this();
    }
}
