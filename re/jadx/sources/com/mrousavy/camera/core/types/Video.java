package com.mrousavy.camera.core.types;

import a.F$$ExternalSyntheticOutline1;
import android.util.Size;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Video.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class Video {
    public final long durationMs;
    public final String path;
    public final Size size;

    public Video(String path, long j2, Size size) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(size, "size");
        this.path = path;
        this.durationMs = j2;
        this.size = size;
    }

    public static Video copy$default(Video video, String path, long j2, Size size, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            path = video.path;
        }
        if ((i2 & 2) != 0) {
            j2 = video.durationMs;
        }
        if ((i2 & 4) != 0) {
            size = video.size;
        }
        video.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(size, "size");
        return new Video(path, j2, size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return Intrinsics.areEqual(this.path, video.path) && this.durationMs == video.durationMs && Intrinsics.areEqual(this.size, video.size);
    }

    public final int hashCode() {
        return this.size.hashCode() + F$$ExternalSyntheticOutline1.m(this.path.hashCode() * 31, 31, this.durationMs);
    }

    public final String toString() {
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(this.durationMs, "Video(path=", this.path, ", durationMs=");
        sbM.append(", size=");
        sbM.append(this.size);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
