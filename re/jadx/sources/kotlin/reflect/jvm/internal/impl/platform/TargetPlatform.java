package kotlin.reflect.jvm.internal.impl.platform;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: TargetPlatform.kt */
/* JADX INFO: loaded from: classes20.dex */
public class TargetPlatform implements Iterable<Object>, KMappedMarker {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TargetPlatform) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final Set<Object> getComponentPlatforms() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        throw null;
    }

    public String toString() {
        return PlatformUtilKt.getPresentableDescription(this);
    }
}
