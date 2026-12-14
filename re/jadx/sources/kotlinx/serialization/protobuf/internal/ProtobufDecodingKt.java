package kotlinx.serialization.protobuf.internal;

/* JADX INFO: compiled from: ProtobufDecoding.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ProtobufDecodingKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtobufReader makeDelimited(ProtobufReader protobufReader, long j2) {
        return new ProtobufReader(j2 == 19500 ? protobufReader.objectTaglessInput() : protobufReader.objectInput());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtobufReader makeDelimitedForced(ProtobufReader protobufReader, long j2) {
        return new ProtobufReader(j2 == 19500 ? protobufReader.objectTaglessInput() : protobufReader.objectInput());
    }
}
