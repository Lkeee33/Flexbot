package aws.smithy.kotlin.runtime.text.encoding;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Encoding {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Encoding.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/smithy/kotlin/runtime/text/encoding/Encoding$Companion;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/text/encoding/Encoding;", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/text/encoding/Encoding;", "getNone$runtime_core", "()Laws/smithy/kotlin/runtime/text/encoding/Encoding;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Encoding None = new Encoding() { // from class: aws.smithy.kotlin.runtime.text.encoding.Encoding$Companion$None$1
            @Override // aws.smithy.kotlin.runtime.text.encoding.Encoding
            public final String decode(String encoded) {
                Intrinsics.checkNotNullParameter(encoded, "encoded");
                return encoded;
            }

            @Override // aws.smithy.kotlin.runtime.text.encoding.Encoding
            public final String encode(String decoded) {
                Intrinsics.checkNotNullParameter(decoded, "decoded");
                return decoded;
            }

            @Override // aws.smithy.kotlin.runtime.text.encoding.Encoding
            public final String getName() {
                return "(no encoding)";
            }
        };

        private Companion() {
        }
    }

    String decode(String str);

    default Encodable encodableFromDecoded(String decoded) {
        Intrinsics.checkNotNullParameter(decoded, "decoded");
        return new Encodable(decoded, encode(decoded), this);
    }

    default Encodable encodableFromEncoded(String encoded) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        return new Encodable(decode(encoded), encoded, this);
    }

    String encode(String str);

    String getName();
}
