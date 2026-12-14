package com.apollographql.apollo3.api.http;

import com.apollographql.apollo3.api.json.JsonWriter;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DefaultHttpRequestComposer.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class DefaultHttpRequestComposer$Companion$apqExtensionsWriter$1 extends Lambda implements Function1<JsonWriter, Unit> {
    public final /* synthetic */ String $id;
    public final /* synthetic */ boolean $sendApqExtensions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttpRequestComposer$Companion$apqExtensionsWriter$1(boolean z2, String str) {
        super(1);
        this.$sendApqExtensions = z2;
        this.$id = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(JsonWriter jsonWriter) throws IOException {
        JsonWriter jsonWriter2 = jsonWriter;
        Intrinsics.checkNotNullParameter(jsonWriter2, "$this$null");
        if (this.$sendApqExtensions) {
            jsonWriter2.name("extensions");
            jsonWriter2.beginObject();
            jsonWriter2.name("persistedQuery");
            jsonWriter2.beginObject();
            jsonWriter2.name("version").value(1);
            jsonWriter2.name("sha256Hash").value(this.$id);
            jsonWriter2.endObject();
            jsonWriter2.endObject();
        }
        return Unit.INSTANCE;
    }
}
