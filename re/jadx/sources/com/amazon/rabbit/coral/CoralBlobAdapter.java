package com.amazon.rabbit.coral;

import com.google.common.io.BaseEncoding;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes26.dex */
public class CoralBlobAdapter extends TypeAdapter<ByteBuffer> {
    public static final CoralBlobAdapter INSTANCE = new CoralBlobAdapter();

    private CoralBlobAdapter() {
    }

    @Override // com.google.gson.TypeAdapter
    public ByteBuffer read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return ByteBuffer.wrap(BaseEncoding.base64().decode(jsonReader.nextString()));
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            jsonWriter.nullValue();
            return;
        }
        if (byteBuffer.hasArray()) {
            jsonWriter.value(BaseEncoding.base64().encode(byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), byteBuffer.array()));
            return;
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        BaseEncoding baseEncodingBase64 = BaseEncoding.base64();
        baseEncodingBase64.getClass();
        jsonWriter.value(baseEncodingBase64.encode(0, iRemaining, bArr));
    }
}
