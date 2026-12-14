package org.maplibre.android.annotations;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.maplibre.android.maps.MapLibreMap;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public abstract class Annotation implements Comparable<Annotation> {
    public long id = -1;
    public MapLibreMap maplibreMap;

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull Annotation annotation) {
        long j2 = this.id;
        long j3 = annotation.id;
        if (j2 < j3) {
            return 1;
        }
        return j2 > j3 ? -1 : 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof Annotation) && this.id == ((Annotation) obj).id;
    }

    public final int hashCode() {
        long j2 = this.id;
        return (int) (j2 ^ (j2 >>> 32));
    }
}
