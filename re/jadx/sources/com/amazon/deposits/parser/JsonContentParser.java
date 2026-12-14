package com.amazon.deposits.parser;

import com.amazon.deposits.exception.ParseException;
import com.amazon.deposits.exception.SerDeException;
import com.amazon.deposits.serde.JsonSerDe;
import com.google.gson.JsonParseException;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: JsonContentParser.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bH\u0016¢\u0006\u0002\u0010\fJ-\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u0004\b\u0000\u0010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/deposits/parser/JsonContentParser;", "Lcom/amazon/deposits/parser/IContentParser;", "jsonSerDe", "Lcom/amazon/deposits/serde/JsonSerDe;", "<init>", "(Lcom/amazon/deposits/serde/JsonSerDe;)V", "parse", "TOutput", "dataString", "", "objectClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "dataStream", "Ljava/io/InputStream;", "(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JsonContentParser implements IContentParser {
    private final JsonSerDe jsonSerDe;

    public JsonContentParser(JsonSerDe jsonSerDe) {
        Intrinsics.checkNotNullParameter(jsonSerDe, "jsonSerDe");
        this.jsonSerDe = jsonSerDe;
    }

    @Override // com.amazon.deposits.parser.IContentParser
    public <TOutput> TOutput parse(InputStream dataStream, Class<TOutput> objectClass) throws ParseException {
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        if (dataStream == null) {
            return null;
        }
        try {
            return (TOutput) this.jsonSerDe.deserialize(dataStream, objectClass);
        } catch (JsonParseException e2) {
            throw new ParseException("Unable to parse the input stream into an object", e2);
        }
    }

    @Override // com.amazon.deposits.parser.IContentParser
    public <TOutput> TOutput parse(String dataString, Class<TOutput> objectClass) throws ParseException {
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        if (dataString == null) {
            return null;
        }
        try {
            JsonSerDe jsonSerDe = this.jsonSerDe;
            byte[] bytes = dataString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return (TOutput) jsonSerDe.deserialize(new ByteArrayInputStream(bytes), objectClass);
        } catch (SerDeException e2) {
            throw new ParseException("Unable to parse the input string into an Object", e2);
        }
    }
}
