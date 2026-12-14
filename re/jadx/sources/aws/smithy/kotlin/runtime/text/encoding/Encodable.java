package aws.smithy.kotlin.runtime.text.encoding;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Encodable.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Encodable {
    public static final Companion Companion = new Companion(0);
    private static final Encodable Empty;
    public final String decoded;
    public final String encoded;
    public final Encoding encoding;
    public final boolean isEmpty;
    public final boolean isNotEmpty;

    /* JADX INFO: compiled from: Encodable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/text/encoding/Encodable$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        Encoding.Companion.getClass();
        Empty = new Encodable("", "", Encoding.Companion.None);
    }

    public Encodable(String decoded, String encoded, Encoding encoding) {
        Intrinsics.checkNotNullParameter(decoded, "decoded");
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        this.decoded = decoded;
        this.encoded = encoded;
        this.encoding = encoding;
        boolean z2 = decoded.length() == 0 && encoded.length() == 0;
        this.isEmpty = z2;
        this.isNotEmpty = !z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Encodable)) {
            return false;
        }
        Encodable encodable = (Encodable) obj;
        return Intrinsics.areEqual(this.decoded, encodable.decoded) && Intrinsics.areEqual(this.encoded, encodable.encoded);
    }

    public final int hashCode() {
        return this.encoded.hashCode() + (this.decoded.hashCode() * 31);
    }

    public final String toString() {
        return "Encodable(decoded=" + this.decoded + ", encoded=" + this.encoded + ", encoding=" + this.encoding.getName() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
