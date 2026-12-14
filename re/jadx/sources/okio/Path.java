package okio;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._PathKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Path implements Comparable<Path> {
    public static final Companion Companion = new Companion(0);
    public static final String DIRECTORY_SEPARATOR;
    public final ByteString bytes;

    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokio/Path$Companion;", "", "<init>", "()V", "", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @JvmStatic
        public static Path get(String str, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return _PathKt.commonToPath(str, z2);
        }

        public static Path get$default(Companion companion, File file, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(file, "<this>");
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return get(string, z2);
        }

        public static /* synthetic */ Path get$default(Companion companion, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            companion.getClass();
            return get(str, z2);
        }

        public static Path get$default(Companion companion, java.nio.file.Path path, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(path, "<this>");
            return get(path.toString(), z2);
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        DIRECTORY_SEPARATOR = separator;
    }

    public Path(ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.bytes = bytes;
    }

    @JvmStatic
    public static final Path get(File file) {
        Companion companion = Companion;
        companion.getClass();
        Intrinsics.checkNotNullParameter(file, "<this>");
        return Companion.get$default(companion, file, false, 1, (Object) null);
    }

    @JvmStatic
    public static final Path get(File file, boolean z2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(file, "<this>");
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString()");
        return Companion.get(string, z2);
    }

    @JvmStatic
    public static final Path get(String str) {
        Companion companion = Companion;
        companion.getClass();
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Companion.get$default(companion, str, false, 1, (Object) null);
    }

    @JvmStatic
    public static final Path get(String str, boolean z2) {
        Companion.getClass();
        return Companion.get(str, z2);
    }

    @JvmStatic
    @IgnoreJRERequirement
    public static final Path get(java.nio.file.Path path) {
        Companion companion = Companion;
        companion.getClass();
        Intrinsics.checkNotNullParameter(path, "<this>");
        return Companion.get$default(companion, path, false, 1, (Object) null);
    }

    @JvmStatic
    @IgnoreJRERequirement
    public static final Path get(java.nio.file.Path path, boolean z2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(path, "<this>");
        return Companion.get(path.toString(), z2);
    }

    public static Path resolve$default(Path path, String child, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        path.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        Buffer buffer = new Buffer();
        buffer.m23049writeUtf8(child);
        return _PathKt.commonResolve(path, _PathKt.toPath(buffer, false), z2);
    }

    public static Path resolve$default(Path path, ByteString child, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        path.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        Buffer buffer = new Buffer();
        buffer.m23041write(child);
        return _PathKt.commonResolve(path, _PathKt.toPath(buffer, false), z2);
    }

    public static Path resolve$default(Path path, Path child, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        path.getClass();
        Intrinsics.checkNotNullParameter(child, "child");
        return _PathKt.commonResolve(path, child, z2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Path path) {
        Path other = path;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.bytes.compareTo(other.bytes);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Path) && Intrinsics.areEqual(((Path) obj).bytes, this.bytes);
    }

    public final Path getRoot() {
        int iRootLength = _PathKt.rootLength(this);
        if (iRootLength == -1) {
            return null;
        }
        return new Path(this.bytes.substring(0, iRootLength));
    }

    public final ArrayList getSegmentsBytes() {
        ArrayList arrayList = new ArrayList();
        int iRootLength = _PathKt.rootLength(this);
        ByteString byteString = this.bytes;
        if (iRootLength == -1) {
            iRootLength = 0;
        } else if (iRootLength < byteString.getSize$okio() && byteString.internalGet$okio(iRootLength) == ((byte) 92)) {
            iRootLength++;
        }
        int size$okio = byteString.getSize$okio();
        int i2 = iRootLength;
        while (iRootLength < size$okio) {
            if (byteString.internalGet$okio(iRootLength) == ((byte) 47) || byteString.internalGet$okio(iRootLength) == ((byte) 92)) {
                arrayList.add(byteString.substring(i2, iRootLength));
                i2 = iRootLength + 1;
            }
            iRootLength++;
        }
        if (i2 < byteString.getSize$okio()) {
            arrayList.add(byteString.substring(i2, byteString.getSize$okio()));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.bytes.hashCode();
    }

    public final ByteString nameBytes() {
        int indexOfLastSlash = _PathKt.getIndexOfLastSlash(this);
        ByteString byteString = this.bytes;
        if (indexOfLastSlash != -1) {
            return ByteString.substring$default(byteString, indexOfLastSlash + 1, 0, 2, null);
        }
        return (volumeLetter() == null || byteString.getSize$okio() != 2) ? byteString : ByteString.EMPTY;
    }

    public final Path parent() {
        ByteString byteString = _PathKt.DOT;
        ByteString byteString2 = this.bytes;
        if (Intrinsics.areEqual(byteString2, byteString) || Intrinsics.areEqual(byteString2, _PathKt.SLASH) || Intrinsics.areEqual(byteString2, _PathKt.BACKSLASH) || _PathKt.lastSegmentIsDotDot(this)) {
            return null;
        }
        int indexOfLastSlash = _PathKt.getIndexOfLastSlash(this);
        if (indexOfLastSlash == 2 && volumeLetter() != null) {
            if (byteString2.getSize$okio() == 3) {
                return null;
            }
            return new Path(ByteString.substring$default(byteString2, 0, 3, 1, null));
        }
        if (indexOfLastSlash == 1 && byteString2.startsWith(_PathKt.BACKSLASH)) {
            return null;
        }
        if (indexOfLastSlash != -1 || volumeLetter() == null) {
            if (indexOfLastSlash == -1) {
                return new Path(_PathKt.DOT);
            }
            return indexOfLastSlash == 0 ? new Path(ByteString.substring$default(byteString2, 0, 1, 1, null)) : new Path(ByteString.substring$default(byteString2, 0, indexOfLastSlash, 1, null));
        }
        if (byteString2.getSize$okio() == 2) {
            return null;
        }
        return new Path(ByteString.substring$default(byteString2, 0, 2, 1, null));
    }

    public final Path resolve(String child) {
        Intrinsics.checkNotNullParameter(child, "child");
        Buffer buffer = new Buffer();
        buffer.m23049writeUtf8(child);
        return _PathKt.commonResolve(this, _PathKt.toPath(buffer, false), false);
    }

    public final File toFile() {
        return new File(this.bytes.utf8());
    }

    @IgnoreJRERequirement
    public final java.nio.file.Path toNioPath() {
        java.nio.file.Path path = Paths.get(this.bytes.utf8(), new String[0]);
        Intrinsics.checkNotNullExpressionValue(path, "get(toString())");
        return path;
    }

    public final String toString() {
        return this.bytes.utf8();
    }

    public final Character volumeLetter() {
        ByteString byteString = _PathKt.SLASH;
        ByteString byteString2 = this.bytes;
        if (ByteString.indexOf$default(byteString2, byteString, 0, 2, (Object) null) != -1 || byteString2.getSize$okio() < 2 || byteString2.internalGet$okio(1) != ((byte) 58)) {
            return null;
        }
        char cInternalGet$okio = (char) byteString2.internalGet$okio(0);
        if (('a' > cInternalGet$okio || cInternalGet$okio >= '{') && ('A' > cInternalGet$okio || cInternalGet$okio >= '[')) {
            return null;
        }
        return Character.valueOf(cInternalGet$okio);
    }
}
