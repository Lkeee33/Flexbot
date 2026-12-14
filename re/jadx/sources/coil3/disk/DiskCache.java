package coil3.disk;

import coil3.util.FileSystems_nonJsCommonKt;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: DiskCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface DiskCache {

    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/disk/DiskCache$Builder;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        public final FileSystem fileSystem = FileSystems_nonJsCommonKt.defaultFileSystem();
        public final double maxSizePercent = 0.02d;
        public final long minimumMaxSizeBytes = 10485760;
        public final long maximumMaxSizeBytes = 262144000;
        public final EmptyCoroutineContext cleanupCoroutineContext = EmptyCoroutineContext.INSTANCE;
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    public interface Editor {
        void abort();

        RealDiskCache.RealSnapshot commitAndOpenSnapshot();
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    public interface Snapshot extends AutoCloseable {
        RealDiskCache.RealEditor closeAndOpenEditor();

        Path getData();

        Path getMetadata();
    }

    FileSystem getFileSystem();

    RealDiskCache.RealEditor openEditor(String str);

    RealDiskCache.RealSnapshot openSnapshot(String str);
}
