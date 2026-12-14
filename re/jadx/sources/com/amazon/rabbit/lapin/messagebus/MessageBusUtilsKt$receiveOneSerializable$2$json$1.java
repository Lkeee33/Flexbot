package com.amazon.rabbit.lapin.messagebus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: MessageBusUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
public final class MessageBusUtilsKt$receiveOneSerializable$2$json$1 implements Function1<JsonBuilder, Unit> {
    public static final MessageBusUtilsKt$receiveOneSerializable$2$json$1 INSTANCE = new MessageBusUtilsKt$receiveOneSerializable$2$json$1();

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
        invoke2(jsonBuilder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.ignoreUnknownKeys = true;
    }
}
