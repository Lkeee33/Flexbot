package com.amazon.accesspointdx.lockerinteraction.util;

/* JADX INFO: loaded from: classes22.dex */
public final class OdinDataSerializer {
    private OdinDataSerializer() {
    }

    public static <T> T deserialize(byte[] bArr, Class<T> cls) {
        if (bArr == null) {
            throw new NullPointerException("payload is marked non-null but is null");
        }
        if (cls != null) {
            return (T) JsonUtil.objectify(EncoderDecoderUtil.decode(bArr), cls);
        }
        throw new NullPointerException("classType is marked non-null but is null");
    }

    public static <T> byte[] serialize(T t2) {
        if (t2 != null) {
            return EncoderDecoderUtil.encode(JsonUtil.stringify(t2));
        }
        throw new NullPointerException("payload is marked non-null but is null");
    }
}
