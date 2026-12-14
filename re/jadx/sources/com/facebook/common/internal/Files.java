package com.facebook.common.internal;

import androidx.collection.SieveCacheKt;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.facebook.infer.annotation.Nullsafe;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes27.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public class Files {
    private Files() {
    }

    public static byte[] readFile(InputStream inputStream, long j2) throws IOException {
        if (j2 <= SieveCacheKt.NodeLinkMask) {
            return j2 == 0 ? ByteStreams.toByteArray(inputStream) : ByteStreams.toByteArray(inputStream, (int) j2);
        }
        throw new OutOfMemoryError(MuxerUtil$$ExternalSyntheticOutline0.m(j2, "file is too large to fit in a byte array: ", " bytes"));
    }

    public static byte[] toByteArray(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] file2 = readFile(fileInputStream2, fileInputStream2.getChannel().size());
                fileInputStream2.close();
                return file2;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
