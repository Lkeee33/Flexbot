package com.withpersona.sdk2.camera;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RecordingResult {
    public final List<File> files;
    public final long startTime;

    /* JADX WARN: Multi-variable type inference failed */
    public RecordingResult(List<? extends File> files, long j2) {
        Intrinsics.checkNotNullParameter(files, "files");
        this.files = files;
        this.startTime = j2;
    }

    public final void deleteFiles() {
        Iterator<T> it = this.files.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }
}
