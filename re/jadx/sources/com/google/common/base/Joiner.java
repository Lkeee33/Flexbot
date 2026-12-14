package com.google.common.base;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class Joiner {
    public final String separator;

    public static final class MapJoiner {
        public final Joiner joiner;
        public final String keyValueSeparator = (String) Preconditions.checkNotNull("=");

        public MapJoiner(Joiner joiner) {
            this.joiner = joiner;
        }

        public final void appendTo(StringBuilder sb, Iterator it) throws IOException {
            Preconditions.checkNotNull(sb);
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Joiner joiner = this.joiner;
                sb.append(joiner.toString(key));
                String str = this.keyValueSeparator;
                sb.append((CharSequence) str);
                sb.append(joiner.toString(entry.getValue()));
                while (it.hasNext()) {
                    sb.append((CharSequence) joiner.separator);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    sb.append(joiner.toString(entry2.getKey()));
                    sb.append((CharSequence) str);
                    sb.append(joiner.toString(entry2.getValue()));
                }
            }
        }
    }

    public Joiner(Joiner joiner) {
        this.separator = joiner.separator;
    }

    public Joiner(String str) {
        this.separator = (String) Preconditions.checkNotNull(str);
    }

    private static int expandedCapacity(int i2, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i3 <= i2) {
            return i2;
        }
        int iHighestOneBit = i2 + (i2 >> 1) + 1;
        if (iHighestOneBit < i3) {
            iHighestOneBit = Integer.highestOneBit(i3 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    private static Iterable<Object> iterable(final Object obj, final Object obj2, final Object[] objArr) {
        Preconditions.checkNotNull(objArr);
        return new AbstractList<Object>() { // from class: com.google.common.base.Joiner.3
            @Override // java.util.AbstractList, java.util.List
            public final Object get(int i2) {
                if (i2 == 0) {
                    return obj;
                }
                if (i2 == 1) {
                    return obj2;
                }
                return objArr[i2 - 2];
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return objArr.length + 2;
            }
        };
    }

    public static Joiner on(char c2) {
        return new Joiner(String.valueOf(c2));
    }

    public static Joiner on(String str) {
        return new Joiner(str);
    }

    public void appendTo(StringBuilder sb, Iterator it) throws IOException {
        Preconditions.checkNotNull(sb);
        if (it.hasNext()) {
            sb.append(toString(it.next()));
            while (it.hasNext()) {
                sb.append((CharSequence) this.separator);
                sb.append(toString(it.next()));
            }
        }
    }

    public String join(Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            appendTo(sb, it);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final String join(Object obj, String str, Object... objArr) {
        return join(iterable(obj, str, objArr));
    }

    public final String join(Object[] objArr) {
        return join(Arrays.asList(objArr));
    }

    public Joiner skipNulls() {
        return new Joiner(this) { // from class: com.google.common.base.Joiner.2
            @Override // com.google.common.base.Joiner
            public final void appendTo(StringBuilder sb, Iterator it) throws IOException {
                Joiner joiner;
                Preconditions.checkNotNull(sb, "appendable");
                Preconditions.checkNotNull(it, "parts");
                while (true) {
                    boolean zHasNext = it.hasNext();
                    joiner = Joiner.this;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = it.next();
                    if (next != null) {
                        sb.append(joiner.toString(next));
                        break;
                    }
                }
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (next2 != null) {
                        sb.append((CharSequence) joiner.separator);
                        sb.append(joiner.toString(next2));
                    }
                }
            }

            @Override // com.google.common.base.Joiner
            public final String join(Iterable<?> iterable) {
                Iterator<?> it = iterable.iterator();
                StringBuilder sb = new StringBuilder();
                try {
                    appendTo(sb, it);
                    return sb.toString();
                } catch (IOException e2) {
                    throw new AssertionError(e2);
                }
            }

            @Override // com.google.common.base.Joiner
            public final Joiner useForNull() {
                throw new UnsupportedOperationException("already specified skipNulls");
            }

            @Override // com.google.common.base.Joiner
            public final MapJoiner withKeyValueSeparator() {
                throw new UnsupportedOperationException("can't use .skipNulls() with maps");
            }
        };
    }

    public CharSequence toString(Object obj) {
        java.util.Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public Joiner useForNull() {
        Preconditions.checkNotNull("null");
        return new Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            public final Joiner skipNulls() {
                throw new UnsupportedOperationException("already specified useForNull");
            }

            @Override // com.google.common.base.Joiner
            public final CharSequence toString(Object obj) {
                return obj == null ? "null" : Joiner.this.toString(obj);
            }

            @Override // com.google.common.base.Joiner
            public final Joiner useForNull() {
                throw new UnsupportedOperationException("already specified useForNull");
            }
        };
    }

    public MapJoiner withKeyValueSeparator() {
        return new MapJoiner(this);
    }
}
