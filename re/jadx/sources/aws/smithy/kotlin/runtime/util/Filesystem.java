package aws.smithy.kotlin.runtime.util;

import aws.sdk.kotlin.runtime.auth.credentials.SsoTokenProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Filesystem.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Filesystem {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Filesystem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/util/Filesystem$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static Filesystem fromMap$default(Companion companion, Map data, String filePathSeparator, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                filePathSeparator = "/";
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(filePathSeparator, "filePathSeparator");
            return new MapFilesystem(MapsKt__MapsKt.toMutableMap(data), filePathSeparator);
        }
    }

    String getFilePathSeparator();

    Object readFileOrNull(String str, ContinuationImpl continuationImpl);

    Object writeFile(String str, byte[] bArr, SsoTokenProvider.C10811 c10811);
}
