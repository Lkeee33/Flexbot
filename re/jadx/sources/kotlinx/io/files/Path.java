package kotlinx.io.files;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathsJvm.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Path {
    public final File file;

    public Path(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Path) {
            return Intrinsics.areEqual(toString(), ((Path) obj).toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        String string = this.file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
