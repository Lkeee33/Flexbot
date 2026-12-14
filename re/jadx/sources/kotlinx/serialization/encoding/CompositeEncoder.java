package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lkotlinx/serialization/encoding/CompositeEncoder;", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CompositeEncoder {
    static /* synthetic */ boolean access$shouldEncodeElementDefault$jd(CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor, int i2) {
        super.shouldEncodeElementDefault(serialDescriptor, i2);
        return true;
    }

    void encodeBooleanElement(SerialDescriptor serialDescriptor, int i2, boolean z2);

    void encodeByteElement(SerialDescriptor serialDescriptor, int i2, byte b2);

    void encodeCharElement(SerialDescriptor serialDescriptor, int i2, char c2);

    void encodeDoubleElement(SerialDescriptor serialDescriptor, int i2, double d2);

    void encodeFloatElement(SerialDescriptor serialDescriptor, int i2, float f2);

    Encoder encodeInlineElement(SerialDescriptor serialDescriptor, int i2);

    void encodeIntElement(SerialDescriptor serialDescriptor, int i2, int i3);

    void encodeLongElement(SerialDescriptor serialDescriptor, int i2, long j2);

    <T> void encodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i2, SerializationStrategy<? super T> serializationStrategy, T t2);

    <T> void encodeSerializableElement(SerialDescriptor serialDescriptor, int i2, SerializationStrategy<? super T> serializationStrategy, T t2);

    void encodeShortElement(SerialDescriptor serialDescriptor, int i2, short s2);

    void encodeStringElement(SerialDescriptor serialDescriptor, int i2, String str);

    void endStructure(SerialDescriptor serialDescriptor);

    default boolean shouldEncodeElementDefault(SerialDescriptor descriptor, int i2) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }
}
