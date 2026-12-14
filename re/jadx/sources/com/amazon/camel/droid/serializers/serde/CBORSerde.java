package com.amazon.camel.droid.serializers.serde;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.camel.droid.common.exceptions.CamelErrorCode;
import com.amazon.camel.droid.common.utils.LoggerUtil;
import com.amazon.camel.droid.serializers.serde.exceptions.SerializationException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.cbor.CBORFactory;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes23.dex */
public final class CBORSerde implements Serde {
    private static CBORSerde instance = new CBORSerde();
    private ObjectMapper objectMapper = new ObjectMapper(new CBORFactory()).configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private CBORSerde() {
    }

    public static CBORSerde getInstance() {
        return instance;
    }

    @Override // com.amazon.camel.droid.serializers.serde.Serde
    public <T> T deserialize(byte[] bArr, Class<T> cls) throws SerializationException {
        if (bArr == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        if (cls == null) {
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        try {
            return (T) this.objectMapper.readerFor((Class<?>) cls).readValue(bArr);
        } catch (IOException e2) {
            String string = Arrays.toString(bArr);
            String message = e2.getMessage();
            StringBuilder sb = new StringBuilder("Deserialization failed for data: [");
            sb.append(string);
            sb.append("] and class: [");
            sb.append(cls);
            sb.append("] errorMessage: [");
            String strM = G$$ExternalSyntheticOutline0.m(sb, message, "]");
            LoggerUtil.getInstance().error(strM);
            throw new SerializationException(strM, e2, CamelErrorCode.INVALID_INPUT);
        }
    }

    @Override // com.amazon.camel.droid.serializers.serde.Serde
    public <T> byte[] serialize(T t2) throws SerializationException {
        if (t2 == null) {
            throw new NullPointerException("data is marked non-null but is null");
        }
        try {
            return this.objectMapper.writeValueAsBytes(t2);
        } catch (JsonProcessingException unused) {
            String str = String.format("Could not serialise data: [%s]", t2);
            LoggerUtil.getInstance().error(str);
            throw new SerializationException(str, CamelErrorCode.INVALID_INPUT);
        }
    }
}
