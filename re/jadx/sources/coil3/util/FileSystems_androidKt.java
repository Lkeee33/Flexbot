package coil3.util;

import android.os.StatFs;
import java.io.File;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: fileSystems.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FileSystems_androidKt {
    public static final long remainingFreeSpaceBytes(FileSystem fileSystem, Path path) {
        File file = path.toFile();
        file.mkdir();
        StatFs statFs = new StatFs(file.getAbsolutePath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }
}
