package org.jetbrains.compose.resources;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Immutable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes21.dex */
@Immutable
public final class ResourceItem {
    public static final int $stable = 0;
    public final long offset;
    public final String path;
    public final Set<Qualifier> qualifiers;
    public final long size;

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceItem(Set<? extends Qualifier> qualifiers, String path, long j2, long j3) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(path, "path");
        this.qualifiers = qualifiers;
        this.path = path;
        this.offset = j2;
        this.size = j3;
    }

    public static ResourceItem copy$default(ResourceItem resourceItem, Set qualifiers, String path, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qualifiers = resourceItem.qualifiers;
        }
        if ((i2 & 2) != 0) {
            path = resourceItem.path;
        }
        if ((i2 & 4) != 0) {
            j2 = resourceItem.offset;
        }
        if ((i2 & 8) != 0) {
            j3 = resourceItem.size;
        }
        long j4 = j3;
        resourceItem.getClass();
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(path, "path");
        long j5 = j2;
        return new ResourceItem(qualifiers, path, j5, j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceItem)) {
            return false;
        }
        ResourceItem resourceItem = (ResourceItem) obj;
        return Intrinsics.areEqual(this.qualifiers, resourceItem.qualifiers) && Intrinsics.areEqual(this.path, resourceItem.path) && this.offset == resourceItem.offset && this.size == resourceItem.size;
    }

    public final int hashCode() {
        return Long.hashCode(this.size) + F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(this.qualifiers.hashCode() * 31, 31, this.path), 31, this.offset);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceItem(qualifiers=");
        sb.append(this.qualifiers);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", offset=");
        sb.append(this.offset);
        return F$$ExternalSyntheticOutline2.m(this.size, ", size=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
