package aws.smithy.kotlin.runtime.util;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Filesystem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MapFilesystem implements Filesystem {
    public final Map<String, byte[]> memFs;

    public MapFilesystem(Map<String, byte[]> memFs, String filePathSeparator) {
        Intrinsics.checkNotNullParameter(memFs, "memFs");
        Intrinsics.checkNotNullParameter(filePathSeparator, "filePathSeparator");
        this.memFs = memFs;
    }
}
