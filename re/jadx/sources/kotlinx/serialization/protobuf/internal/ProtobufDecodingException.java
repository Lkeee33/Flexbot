package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Helpers.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ProtobufDecodingException extends SerializationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtobufDecodingException(String message, ProtobufDecodingException protobufDecodingException) {
        super(message, protobufDecodingException);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
