package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface CompositeDecoder {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DECODE_DONE = -1;
    public static final int UNKNOWN_NAME = -3;

    /* JADX INFO: compiled from: Decoding.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/encoding/CompositeDecoder$Companion;", "", "<init>", "()V", "DECODE_DONE", "", "UNKNOWN_NAME", "kotlinx-serialization-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DECODE_DONE = -1;
        public static final int UNKNOWN_NAME = -3;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Decoding.kt */
    public static final class DefaultImpls {
        @Deprecated
        public static int decodeCollectionSize(CompositeDecoder compositeDecoder, SerialDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return CompositeDecoder.access$decodeCollectionSize$jd(compositeDecoder, descriptor);
        }

        @Deprecated
        public static boolean decodeSequentially(CompositeDecoder compositeDecoder) {
            return CompositeDecoder.access$decodeSequentially$jd(compositeDecoder);
        }
    }

    static /* synthetic */ int access$decodeCollectionSize$jd(CompositeDecoder compositeDecoder, SerialDescriptor serialDescriptor) {
        super.decodeCollectionSize(serialDescriptor);
        return -1;
    }

    static /* synthetic */ boolean access$decodeSequentially$jd(CompositeDecoder compositeDecoder) {
        compositeDecoder.getClass();
        return false;
    }

    static /* synthetic */ Object decodeNullableSerializableElement$default(CompositeDecoder compositeDecoder, SerialDescriptor serialDescriptor, int i2, DeserializationStrategy deserializationStrategy, Object obj, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeNullableSerializableElement");
        }
        if ((i3 & 8) != 0) {
            obj = null;
        }
        return compositeDecoder.decodeNullableSerializableElement(serialDescriptor, i2, deserializationStrategy, obj);
    }

    static /* synthetic */ Object decodeSerializableElement$default(CompositeDecoder compositeDecoder, SerialDescriptor serialDescriptor, int i2, DeserializationStrategy deserializationStrategy, Object obj, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
        if ((i3 & 8) != 0) {
            obj = null;
        }
        return compositeDecoder.decodeSerializableElement(serialDescriptor, i2, deserializationStrategy, obj);
    }

    boolean decodeBooleanElement(SerialDescriptor serialDescriptor, int i2);

    byte decodeByteElement(SerialDescriptor serialDescriptor, int i2);

    char decodeCharElement(SerialDescriptor serialDescriptor, int i2);

    default int decodeCollectionSize(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return -1;
    }

    double decodeDoubleElement(SerialDescriptor serialDescriptor, int i2);

    int decodeElementIndex(SerialDescriptor serialDescriptor);

    float decodeFloatElement(SerialDescriptor serialDescriptor, int i2);

    Decoder decodeInlineElement(SerialDescriptor serialDescriptor, int i2);

    int decodeIntElement(SerialDescriptor serialDescriptor, int i2);

    long decodeLongElement(SerialDescriptor serialDescriptor, int i2);

    <T> T decodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i2, DeserializationStrategy<? extends T> deserializationStrategy, T t2);

    default boolean decodeSequentially() {
        return false;
    }

    <T> T decodeSerializableElement(SerialDescriptor serialDescriptor, int i2, DeserializationStrategy<? extends T> deserializationStrategy, T t2);

    short decodeShortElement(SerialDescriptor serialDescriptor, int i2);

    String decodeStringElement(SerialDescriptor serialDescriptor, int i2);

    void endStructure(SerialDescriptor serialDescriptor);

    SerializersModule getSerializersModule();
}
