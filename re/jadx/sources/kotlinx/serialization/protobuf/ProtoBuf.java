package kotlinx.serialization.protobuf;

import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.BinaryFormat;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.protobuf.internal.ByteArrayInput;
import kotlinx.serialization.protobuf.internal.ByteArrayOutput;
import kotlinx.serialization.protobuf.internal.ProtobufDecoder;
import kotlinx.serialization.protobuf.internal.ProtobufEncoder;
import kotlinx.serialization.protobuf.internal.ProtobufReader;
import kotlinx.serialization.protobuf.internal.ProtobufWriter;

/* JADX INFO: compiled from: ProtoBuf.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class ProtoBuf implements BinaryFormat {
    public static final Default Default = new Default(0);
    public final SerializersModule serializersModule;

    /* JADX INFO: compiled from: ProtoBuf.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/serialization/protobuf/ProtoBuf$Default;", "Lkotlinx/serialization/protobuf/ProtoBuf;", "<init>", "()V", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends ProtoBuf {
        private Default() {
            super(SerializersModuleBuildersKt.EmptySerializersModule());
        }

        public /* synthetic */ Default(int i2) {
            this();
        }
    }

    public ProtoBuf(SerializersModule serializersModule) {
        this.serializersModule = serializersModule;
    }

    @Override // kotlinx.serialization.BinaryFormat
    public final <T> T decodeFromByteArray(DeserializationStrategy<? extends T> deserializer, byte[] bytes) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ProtobufDecoder protobufDecoder = new ProtobufDecoder(this, new ProtobufReader(new ByteArrayInput(bytes, bytes.length)), deserializer.getDescriptor());
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) protobufDecoder.decodeSerializableValue(deserializer, null);
    }

    @Override // kotlinx.serialization.BinaryFormat
    public final <T> byte[] encodeToByteArray(SerializationStrategy<? super T> serializer, T t2) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        ByteArrayOutput byteArrayOutput = new ByteArrayOutput();
        new ProtobufEncoder(this, new ProtobufWriter(byteArrayOutput), serializer.getDescriptor()).encodeSerializableValue(serializer, t2);
        int i2 = byteArrayOutput.position;
        byte[] bArr = new byte[i2];
        ArraysKt___ArraysJvmKt.copyInto$default(byteArrayOutput.array, bArr, 0, 0, i2, 2, (Object) null);
        return bArr;
    }

    @Override // kotlinx.serialization.SerialFormat
    public final SerializersModule getSerializersModule() {
        return this.serializersModule;
    }
}
