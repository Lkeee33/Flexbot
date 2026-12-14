package kotlinx.serialization.protobuf.internal;

import androidx.collection.SieveCacheKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.MapLikeSerializer;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* JADX INFO: compiled from: ProtobufEncoding.kt */
/* JADX INFO: loaded from: classes20.dex */
public class ProtobufEncoder extends ProtobufTaggedEncoder {
    public final SerialDescriptor descriptor;
    public final ProtoBuf proto;
    public final ProtobufWriter writer;

    public ProtobufEncoder(ProtoBuf proto, ProtobufWriter writer, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.proto = proto;
        this.writer = writer;
        this.descriptor = descriptor;
    }

    public static /* synthetic */ void getSerializersModule$annotations() {
    }

    public CompositeEncoder beginCollection(SerialDescriptor descriptor, int i2) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        StructureKind.LIST list = StructureKind.LIST.INSTANCE;
        if (!Intrinsics.areEqual(kind, list)) {
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                return new MapRepeatedEncoder(this.tagsStack[this.stackSize], descriptor, this.proto, this.writer);
            }
            throw new SerializationException("This serial kind is not supported as collection: " + descriptor);
        }
        long currentTagOrDefault = getCurrentTagOrDefault();
        if (HelpersKt.isPacked(currentTagOrDefault) && HelpersKt.isPackable(descriptor.getElementDescriptor(0))) {
            return new PackedArrayEncoder(getCurrentTagOrDefault(), descriptor, this.proto, this.writer);
        }
        if (currentTagOrDefault == 19500) {
            ProtobufWriter protobufWriter = this.writer;
            ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, i2, null, 2, null);
        }
        SerialDescriptor serialDescriptor = this.descriptor;
        if (!Intrinsics.areEqual(serialDescriptor.getKind(), list) || currentTagOrDefault == 19500 || Intrinsics.areEqual(serialDescriptor, descriptor)) {
            return new RepeatedEncoder(currentTagOrDefault, descriptor, this.proto, this.writer);
        }
        return new NestedRepeatedEncoder(this.proto, this.writer, currentTagOrDefault, descriptor, new ByteArrayOutput());
    }

    public CompositeEncoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        if (Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE)) {
            if (HelpersKt.isPackable(descriptor.getElementDescriptor(0)) && HelpersKt.isPacked(getCurrentTagOrDefault())) {
                return new PackedArrayEncoder(getCurrentTagOrDefault(), descriptor, this.proto, this.writer);
            }
            return new RepeatedEncoder(getCurrentTagOrDefault(), descriptor, this.proto, this.writer);
        }
        if (!Intrinsics.areEqual(kind, StructureKind.CLASS.INSTANCE) && !Intrinsics.areEqual(kind, StructureKind.OBJECT.INSTANCE) && !(kind instanceof PolymorphicKind)) {
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
                return new MapRepeatedEncoder(getCurrentTagOrDefault(), descriptor, this.proto, this.writer);
            }
            throw new SerializationException("This serial kind is not supported as structure: " + descriptor);
        }
        long currentTagOrDefault = getCurrentTagOrDefault();
        if (currentTagOrDefault == 19500 && Intrinsics.areEqual(descriptor, this.descriptor)) {
            return this;
        }
        if (HelpersKt.isOneOf(currentTagOrDefault)) {
            return new OneOfPolymorphicEncoder(this.proto, this.writer, descriptor);
        }
        return new ObjectEncoder(getCurrentTagOrDefault(), descriptor, this.proto, this.writer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.Encoder
    public final <T> void encodeSerializableValue(SerializationStrategy<? super T> serializer, T t2) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer instanceof MapLikeSerializer) {
            Intrinsics.checkNotNull(serializer, "null cannot be cast to non-null type kotlinx.serialization.internal.MapLikeSerializer<kotlin.Any?, kotlin.Any?, T of kotlinx.serialization.protobuf.internal.ProtobufEncoder.serializeMap, *>");
            MapLikeSerializer mapLikeSerializer = (MapLikeSerializer) serializer;
            KSerializer kSerializerSetSerializer = BuiltinSerializersKt.SetSerializer(BuiltinSerializersKt.MapEntrySerializer(mapLikeSerializer.getKeySerializer(), mapLikeSerializer.getValueSerializer()));
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            kSerializerSetSerializer.serialize(this, ((Map) t2).entrySet());
            return;
        }
        if (!Intrinsics.areEqual(serializer.getDescriptor(), BuiltinSerializersKt.ByteArraySerializer().getDescriptor())) {
            serializer.serialize(this, t2);
            return;
        }
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.ByteArray");
        byte[] bytes = (byte[]) t2;
        long jPopTagOrDefault = popTagOrDefault();
        ProtobufWriter protobufWriter = this.writer;
        if (jPopTagOrDefault == 19500) {
            protobufWriter.writeBytes(bytes);
            return;
        }
        int i2 = (int) (SieveCacheKt.NodeLinkMask & jPopTagOrDefault);
        protobufWriter.getClass();
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, ProtoWireType.SIZE_DELIMITED.wireIntWithTag(i2), null, 2, null);
        protobufWriter.writeBytes(bytes);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedBoolean(long j2, boolean z2) {
        encodeTaggedInt(z2 ? 1 : 0, j2);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedByte(long j2, byte b2) {
        encodeTaggedInt(b2, j2);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedChar(char c2, long j2) {
        encodeTaggedInt(c2, j2);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedDouble(long j2, double d2) {
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            protobufWriter.out.writeLong(BytesKt.reverseBytes(Double.doubleToRawLongBits(d2)));
            return;
        }
        ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, ProtoWireType.i64.wireIntWithTag((int) (j2 & SieveCacheKt.NodeLinkMask)), null, 2, null);
        protobufWriter.out.writeLong(BytesKt.reverseBytes(Double.doubleToRawLongBits(d2)));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedEnum(SerialDescriptor enumDescriptor, int i2, long j2) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        int iExtractProtoId = HelpersKt.extractProtoId(enumDescriptor, i2, true);
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, iExtractProtoId, null, 2, null);
        } else {
            protobufWriter.writeInt(iExtractProtoId, (int) (SieveCacheKt.NodeLinkMask & j2), ProtoIntegerType.DEFAULT);
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedFloat(float f2, long j2) {
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            protobufWriter.out.writeInt(BytesKt.reverseBytes(Float.floatToRawIntBits(f2)));
            return;
        }
        ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, ProtoWireType.i32.wireIntWithTag((int) (j2 & SieveCacheKt.NodeLinkMask)), null, 2, null);
        protobufWriter.out.writeInt(BytesKt.reverseBytes(Float.floatToRawIntBits(f2)));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedInt(int i2, long j2) {
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, i2, null, 2, null);
        } else {
            protobufWriter.writeInt(i2, (int) (SieveCacheKt.NodeLinkMask & j2), HelpersKt.getIntegerType(j2));
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedLong(long j2, long j3) {
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            ProtobufWriter.encode64$default(protobufWriter, protobufWriter.out, j3, null, 2, null);
            return;
        }
        int i2 = (int) (SieveCacheKt.NodeLinkMask & j2);
        ProtoIntegerType format = HelpersKt.getIntegerType(j2);
        protobufWriter.getClass();
        Intrinsics.checkNotNullParameter(format, "format");
        ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, (format == ProtoIntegerType.FIXED ? ProtoWireType.i64 : ProtoWireType.VARINT).wireIntWithTag(i2), null, 2, null);
        protobufWriter.encode64(protobufWriter.out, j3, format);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public final void encodeTaggedShort(long j2, short s2) {
        encodeTaggedInt(s2, j2);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public void encodeTaggedString(long j2, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ProtobufWriter protobufWriter = this.writer;
        if (j2 == 19500) {
            protobufWriter.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            protobufWriter.writeBytes(StringsKt__StringsJVMKt.encodeToByteArray(value));
            return;
        }
        int i2 = (int) (j2 & SieveCacheKt.NodeLinkMask);
        protobufWriter.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        byte[] bytes = StringsKt__StringsJVMKt.encodeToByteArray(value);
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ProtobufWriter.encode32$default(protobufWriter, protobufWriter.out, ProtoWireType.SIZE_DELIMITED.wireIntWithTag(i2), null, 2, null);
        protobufWriter.writeBytes(bytes);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final SerializersModule getSerializersModule() {
        return this.proto.serializersModule;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public long getTag(SerialDescriptor serialDescriptor, int i2) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return HelpersKt.extractParameters(serialDescriptor, i2);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final boolean shouldEncodeElementDefault(SerialDescriptor descriptor, int i2) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.proto.getClass();
        return false;
    }
}
