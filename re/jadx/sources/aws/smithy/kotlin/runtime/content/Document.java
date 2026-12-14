package aws.smithy.kotlin.runtime.content;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import k.i$$ExternalSyntheticLambda13;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: Document.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Laws/smithy/kotlin/runtime/content/Document;", "", "<init>", "()V", "Number", "String", "Boolean", "List", "Map", "Laws/smithy/kotlin/runtime/content/Document$Boolean;", "Laws/smithy/kotlin/runtime/content/Document$List;", "Laws/smithy/kotlin/runtime/content/Document$Map;", "Laws/smithy/kotlin/runtime/content/Document$Number;", "Laws/smithy/kotlin/runtime/content/Document$String;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Document {

    /* JADX INFO: compiled from: Document.kt */
    public static final class Boolean extends Document {
        public final boolean value;

        public Boolean(boolean z2) {
            super(0);
            this.value = z2;
        }

        public static Boolean copy$default(Boolean r0, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = r0.value;
            }
            r0.getClass();
            return new Boolean(z2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Boolean) && this.value == ((Boolean) obj).value;
        }

        public final int hashCode() {
            return java.lang.Boolean.hashCode(this.value);
        }

        public final java.lang.String toString() {
            return java.lang.String.valueOf(this.value);
        }
    }

    /* JADX INFO: compiled from: Document.kt */
    public static final class List extends Document implements java.util.List<Document>, KMappedMarker {
        public final java.util.List<Document> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public List(java.util.List<? extends Document> value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static List copy$default(List list, java.util.List value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = list.value;
            }
            list.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new List(value);
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ void add(int i2, Document document) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final boolean addAll(int i2, Collection<? extends Document> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends Document> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof Document) {
                return this.value.contains((Document) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            return this.value.containsAll(elements);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof List) && Intrinsics.areEqual(this.value, ((List) obj).value);
        }

        @Override // java.util.List
        public final Document get(int i2) {
            return this.value.get(i2);
        }

        @Override // java.util.List, java.util.Collection
        public final int hashCode() {
            return this.value.hashCode();
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            if (obj == null ? true : obj instanceof Document) {
                return this.value.indexOf((Document) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.value.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<Document> iterator() {
            return this.value.iterator();
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj == null ? true : obj instanceof Document) {
                return this.value.lastIndexOf((Document) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<Document> listIterator() {
            return this.value.listIterator();
        }

        @Override // java.util.List
        public final ListIterator<Document> listIterator(int i2) {
            return this.value.listIterator(i2);
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ Document remove(int i2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final void replaceAll(UnaryOperator<Document> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ Document set(int i2, Document document) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.value.size();
        }

        @Override // java.util.List
        public final void sort(Comparator<? super Document> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final java.util.List<Document> subList(int i2, int i3) {
            return this.value.subList(i2, i3);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            return (T[]) CollectionToArray.toArray(this, array);
        }

        public final java.lang.String toString() {
            return CollectionsKt___CollectionsKt.joinToString$default(this.value, ",", "[", "]", 0, null, null, 56, null);
        }
    }

    /* JADX INFO: compiled from: Document.kt */
    public static final class Map extends Document implements java.util.Map<java.lang.String, Document>, KMappedMarker {
        public final java.util.Map<java.lang.String, Document> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Map(java.util.Map<java.lang.String, ? extends Document> value) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$0(java.util.Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            return ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + ((java.lang.String) entry.getKey()) + "\":" + ((Document) entry.getValue());
        }

        @Override // java.util.Map
        public final void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document compute(java.lang.String str, BiFunction<? super java.lang.String, ? super Document, ? extends Document> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document computeIfAbsent(java.lang.String str, Function<? super java.lang.String, ? extends Document> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document computeIfPresent(java.lang.String str, BiFunction<? super java.lang.String, ? super Document, ? extends Document> biFunction) {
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
            if (obj == null ? true : obj instanceof Document) {
                return this.value.containsValue((Document) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final Set<java.util.Map.Entry<java.lang.String, Document>> entrySet() {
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
        public final Document get(Object obj) {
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
        public final /* bridge */ /* synthetic */ Document merge(java.lang.String str, Document document, BiFunction<? super Document, ? super Document, ? extends Document> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document put(java.lang.String str, Document document) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final void putAll(java.util.Map<? extends java.lang.String, ? extends Document> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document putIfAbsent(java.lang.String str, Document document) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final Document remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Document replace(java.lang.String str, Document document) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ boolean replace(java.lang.String str, Document document, Document document2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final void replaceAll(BiFunction<? super java.lang.String, ? super Document, ? extends Document> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public final int size() {
            return this.value.size();
        }

        public final java.lang.String toString() {
            return CollectionsKt___CollectionsKt.joinToString$default(this.value.entrySet(), ",", VectorFormat.DEFAULT_PREFIX, VectorFormat.DEFAULT_SUFFIX, 0, null, new i$$ExternalSyntheticLambda13(2), 24, null);
        }

        @Override // java.util.Map
        public final Collection<Document> values() {
            return this.value.values();
        }
    }

    /* JADX INFO: compiled from: Document.kt */
    public static final class Number extends Document {
        public final java.lang.Number value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Number(java.lang.Number value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            if ((!(value instanceof Double) || Math.abs(value.doubleValue()) <= Double.MAX_VALUE) && (!(value instanceof Float) || Math.abs(value.floatValue()) <= Float.MAX_VALUE)) {
                return;
            }
            throw new IllegalArgumentException("a document number cannot be " + value + ", as its value cannot be preserved across serde");
        }

        public static Number copy$default(Number number, java.lang.Number value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = number.value;
            }
            number.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new Number(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Number) && Intrinsics.areEqual(this.value, ((Number) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final java.lang.String toString() {
            return this.value.toString();
        }
    }

    /* JADX INFO: compiled from: Document.kt */
    public static final class String extends Document {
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
            return TwilightCalculator$$ExternalSyntheticOutline0.m('\"', this.value, new StringBuilder(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR));
        }
    }

    private Document() {
    }

    public /* synthetic */ Document(int i2) {
        this();
    }
}
