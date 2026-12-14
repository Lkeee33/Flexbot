package androidx.media3.common;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class Metadata {
    private final Entry[] entries;
    public final long presentationTimeUs;

    public interface Entry {
        @Nullable
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        @Nullable
        default Format getWrappedMetadataFormat() {
            return null;
        }

        default void populateMediaMetadata(MediaMetadata.Builder builder) {
        }
    }

    public Metadata(long j2, List<? extends Entry> list) {
        this(j2, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j2, Entry... entryArr) {
        this.presentationTimeUs = j2;
        this.entries = entryArr;
    }

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Entry... entryArr) {
        this(C.TIME_UNSET, entryArr);
    }

    @Nullable
    private <T extends Entry> T entryIfMatches(Entry entry, Class<T> cls, Predicate<T> predicate) {
        if (!cls.isAssignableFrom(entry.getClass())) {
            return null;
        }
        T tCast = cls.cast(entry);
        if (predicate.apply(tCast)) {
            return tCast;
        }
        return null;
    }

    public Metadata copyWithAppendedEntries(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.presentationTimeUs, (Entry[]) Util.nullSafeArrayConcatenation(this.entries, entryArr));
    }

    public Metadata copyWithAppendedEntriesFrom(@Nullable Metadata metadata) {
        return metadata == null ? this : copyWithAppendedEntries(metadata.entries);
    }

    public Metadata copyWithPresentationTimeUs(long j2) {
        return this.presentationTimeUs == j2 ? this : new Metadata(j2, this.entries);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Metadata.class == obj.getClass()) {
            Metadata metadata = (Metadata) obj;
            if (Arrays.equals(this.entries, metadata.entries) && this.presentationTimeUs == metadata.presentationTimeUs) {
                return true;
            }
        }
        return false;
    }

    public Entry get(int i2) {
        return this.entries[i2];
    }

    public <T extends Entry> ImmutableList<T> getEntriesOfType(Class<T> cls) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Entry entry : this.entries) {
            if (cls.isAssignableFrom(entry.getClass())) {
                builder.m20649add((Object) cls.cast(entry));
            }
        }
        return builder.build();
    }

    @Nullable
    public <T extends Entry> T getFirstEntryOfType(Class<T> cls) {
        return (T) getFirstMatchingEntry(cls, Predicates.alwaysTrue());
    }

    @Nullable
    public <T extends Entry> T getFirstMatchingEntry(Class<T> cls, Predicate<T> predicate) {
        for (Entry entry : this.entries) {
            T t2 = (T) entryIfMatches(entry, cls, predicate);
            if (t2 != null) {
                return t2;
            }
        }
        return null;
    }

    public <T extends Entry> ImmutableList<T> getMatchingEntries(Class<T> cls, Predicate<T> predicate) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Entry entry : this.entries) {
            Entry entryEntryIfMatches = entryIfMatches(entry, cls, predicate);
            if (entryEntryIfMatches != null) {
                builder.m20649add((Object) entryEntryIfMatches);
            }
        }
        return builder.build();
    }

    public int hashCode() {
        return Longs.hashCode(this.presentationTimeUs) + (Arrays.hashCode(this.entries) * 31);
    }

    public int length() {
        return this.entries.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        if (this.presentationTimeUs == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.presentationTimeUs;
        }
        sb.append(str);
        return sb.toString();
    }
}
