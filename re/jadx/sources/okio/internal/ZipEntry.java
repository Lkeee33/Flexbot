package okio.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* JADX INFO: compiled from: ZipEntry.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ZipEntry {
    public final Path canonicalPath;
    public final ArrayList children;
    public final long compressedSize;
    public final int compressionMethod;
    public final boolean isDirectory;
    public final Long lastModifiedAtMillis;
    public final long offset;
    public final long size;

    public /* synthetic */ ZipEntry(Path path) {
        this(path, true, "", -1L, -1L, -1, null, -1L);
    }

    public ZipEntry(Path canonicalPath, boolean z2, String comment, long j2, long j3, int i2, Long l2, long j4) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.canonicalPath = canonicalPath;
        this.isDirectory = z2;
        this.compressedSize = j2;
        this.size = j3;
        this.compressionMethod = i2;
        this.lastModifiedAtMillis = l2;
        this.offset = j4;
        this.children = new ArrayList();
    }
}
