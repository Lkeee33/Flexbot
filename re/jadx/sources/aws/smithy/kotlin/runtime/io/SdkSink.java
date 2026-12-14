package aws.smithy.kotlin.runtime.io;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: SdkSink.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkSink extends Closeable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: SdkSink.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/io/SdkSink$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    void flush() throws IOException;

    void write(long j2, SdkBuffer sdkBuffer) throws IOException;
}
