package com.amazon.rabbit.android.shared.util;

import android.os.Environment;
import android.os.StatFs;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes11.dex */
@Singleton
public class DiskSpaceUtils {
    private static final String TAG = "DiskSpaceUtils";

    @Inject
    public DiskSpaceUtils() {
    }

    public long getAvailableDiskSpaceInBytes() throws IOException {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                throw new IOException("External Storage is not mounted. Failed to calculate available disk space.");
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (IllegalArgumentException e2) {
            throw new IOException("Failed to calculate available disk space.", e2);
        }
    }
}
