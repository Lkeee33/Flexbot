package kotlinx.io.files;

import java.util.Collection;
import kotlinx.io.RawSink;
import kotlinx.io.RawSource;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface FileSystem {
    static /* synthetic */ void createDirectories$default(FileSystem fileSystem, Path path, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        fileSystem.createDirectories(path, z2);
    }

    static /* synthetic */ void delete$default(FileSystem fileSystem, Path path, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        fileSystem.delete(path, z2);
    }

    static /* synthetic */ RawSink sink$default(FileSystem fileSystem, Path path, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return fileSystem.sink(path, z2);
    }

    void createDirectories(Path path, boolean z2);

    void delete(Path path, boolean z2);

    boolean exists(Path path);

    Collection<Path> list(Path path);

    RawSink sink(Path path, boolean z2);

    RawSource source(Path path);
}
