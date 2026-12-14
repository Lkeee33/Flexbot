package com.squareup.okhttp.internal.io;

import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes19.dex */
public interface FileSystem {
    public static final FileSystem SYSTEM = new AnonymousClass1();

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.io.FileSystem$1, reason: invalid class name */
    public static class AnonymousClass1 implements FileSystem {
        public final void delete(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException(MetricSchema$$ExternalSyntheticOutline3.m(file, "failed to delete "));
            }
        }

        public final void deleteContents(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException(MetricSchema$$ExternalSyntheticOutline3.m(file, "not a readable directory: "));
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                if (!file2.delete()) {
                    throw new IOException(MetricSchema$$ExternalSyntheticOutline3.m(file2, "failed to delete "));
                }
            }
        }

        public final void rename(File file, File file2) throws IOException {
            delete(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }
    }
}
