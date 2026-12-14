package com.withpersona.sdk2.inquiry.shared;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoChunk.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class VideoChunk {
    public final int chunkIndex;
    public final File file;
    public final boolean isFinalChunk;
    public final long startTime;

    public VideoChunk(File file, long j2, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.startTime = j2;
        this.chunkIndex = i2;
        this.isFinalChunk = z2;
    }
}
