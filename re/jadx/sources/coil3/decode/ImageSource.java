package coil3.decode;

import okio.BufferedSource;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface ImageSource extends AutoCloseable {

    /* JADX INFO: compiled from: ImageSource.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/decode/ImageSource$Metadata;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Metadata {
    }

    Path fileOrNull();

    FileSystem getFileSystem();

    Metadata getMetadata();

    BufferedSource source();
}
