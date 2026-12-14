package com.amazon.rabbit.gson;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.io.Reader;
import kotlin.Metadata;

/* JADX INFO: compiled from: JsonPrimitiveFactory.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/gson/JsonPrimitiveFactory;", "", "createKey", "", "key", "createString", "Lcom/google/gson/JsonPrimitive;", "string", "createNumber", InquiryField.FloatField.TYPE2, "", "createBoolean", "boolean", "", "parse", "Lcom/google/gson/JsonElement;", "reader", "Ljava/io/Reader;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JsonPrimitiveFactory {
    JsonPrimitive createBoolean(boolean z2);

    String createKey(String key);

    JsonPrimitive createNumber(Number number);

    JsonPrimitive createNumber(String string);

    JsonPrimitive createString(String string);

    JsonElement parse(Reader reader);
}
