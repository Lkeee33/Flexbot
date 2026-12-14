package com.amazon.deposits.serde;

import com.amazon.deposits.exception.SerDeException;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: JsonSerDe.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bH\u0016¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u0004\u0018\u00010\u000e\"\u0004\b\u0000\u0010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u0001H\u000fH\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/deposits/serde/JsonSerDe;", "Lcom/amazon/deposits/serde/ISerDe;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/google/gson/Gson;)V", "deserialize", "TOutput", "dataStream", "Ljava/io/InputStream;", "objectClass", "Ljava/lang/Class;", "(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;", "serialize", "", "TInput", "data", "(Ljava/lang/Object;)Ljava/lang/String;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JsonSerDe implements ISerDe {
    private final Gson gson;

    public JsonSerDe(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    @Override // com.amazon.deposits.serde.ISerDe
    public <TOutput> TOutput deserialize(InputStream dataStream, Class<TOutput> objectClass) throws SerDeException {
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        if (dataStream == null) {
            return null;
        }
        try {
            return (TOutput) this.gson.fromJson((Reader) new InputStreamReader(dataStream, Charsets.UTF_8), (Class) objectClass);
        } catch (JsonParseException e2) {
            throw new SerDeException("Unable to deserialize the input stream into an Object", e2);
        }
    }

    @Override // com.amazon.deposits.serde.ISerDe
    public <TInput> String serialize(TInput data) throws SerDeException {
        if (data == null) {
            return null;
        }
        try {
            return this.gson.toJson(data);
        } catch (JsonParseException e2) {
            throw new SerDeException("Unable to serialize an Object into String", e2);
        }
    }
}
