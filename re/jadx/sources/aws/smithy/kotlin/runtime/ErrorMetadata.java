package aws.smithy.kotlin.runtime;

import aws.smithy.kotlin.runtime.collections.AttributeKey;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.collections.MutableAttributes;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Laws/smithy/kotlin/runtime/ErrorMetadata;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", MessageBusConstant.ATTRIBUTES, "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "getAttributes", "()Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "getAttributes$annotations", "Companion", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ErrorMetadata {
    public final MutableAttributes attributes = AttributesKt.mutableAttributes();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final AttributeKey<List<ClientErrorContext>> ClientContext = new AttributeKey<>("aws.smithy.kotlin#ClientContext");
    private static final AttributeKey<Boolean> Retryable = new AttributeKey<>("aws.smithy.kotlin#Retryable");
    private static final AttributeKey<Boolean> ThrottlingError = new AttributeKey<>("aws.smithy.kotlin#ThrottlingError");

    /* JADX INFO: compiled from: Exceptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/ErrorMetadata$Companion;", "", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public static /* synthetic */ void getAttributes$annotations() {
    }

    public final List<ClientErrorContext> getClientContext() {
        List<ClientErrorContext> list = (List) this.attributes.getOrNull(ClientContext);
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final boolean isRetryable() {
        Boolean bool = (Boolean) this.attributes.getOrNull(Retryable);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isThrottling() {
        Boolean bool = (Boolean) this.attributes.getOrNull(ThrottlingError);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
