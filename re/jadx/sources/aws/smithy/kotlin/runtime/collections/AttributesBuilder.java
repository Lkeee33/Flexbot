package aws.smithy.kotlin.runtime.collections;

import com.amazon.rabbit.platform.MessageBusConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Laws/smithy/kotlin/runtime/collections/AttributesBuilder;", "", "<init>", "()V", "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", MessageBusConstant.ATTRIBUTES, "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "getAttributes", "()Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "getAttributes$annotations", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributesBuilder {
    public final MutableAttributes attributes = AttributesKt.mutableAttributes();

    public static /* synthetic */ void getAttributes$annotations() {
    }

    public final <T> void to(AttributeKey<T> attributeKey, T value) {
        Intrinsics.checkNotNullParameter(attributeKey, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        this.attributes.set(attributeKey, value);
    }

    public final void to(String str, String value) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        this.attributes.set(new AttributeKey(str), value);
    }
}
