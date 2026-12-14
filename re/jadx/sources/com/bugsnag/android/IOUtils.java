package com.bugsnag.android;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SieveCacheKt;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes27.dex */
public class IOUtils {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int EOF = -1;

    public static void closeQuietly(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static int copy(@NonNull Reader reader, @NonNull Writer writer) throws IOException {
        char[] cArr = new char[4096];
        long j2 = 0;
        while (true) {
            int i2 = reader.read(cArr);
            if (-1 == i2) {
                break;
            }
            writer.write(cArr, 0, i2);
            j2 += (long) i2;
        }
        if (j2 > SieveCacheKt.NodeLinkMask) {
            return -1;
        }
        return (int) j2;
    }

    public static void deleteFile(File file, Logger logger) {
        try {
            if (file.delete()) {
                return;
            }
            file.deleteOnExit();
        } catch (Exception e2) {
            logger.w("Failed to delete file", e2);
        }
    }
}
