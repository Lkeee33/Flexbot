package com.amazon.rabbitkirchhoff.adapters.messagebus;

import com.amazon.lastmilesensordataschema.protos.DataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageBusAdapter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusRequest;", "", "collection", "Lcom/amazon/lastmilesensordataschema/protos/DataCollection;", "dataType", "Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusAdapter$DataType;", "<init>", "(Lcom/amazon/lastmilesensordataschema/protos/DataCollection;Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusAdapter$DataType;)V", "getCollection", "()Lcom/amazon/lastmilesensordataschema/protos/DataCollection;", "getDataType", "()Lcom/amazon/rabbitkirchhoff/adapters/messagebus/MessageBusAdapter$DataType;", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusRequest {
    private final DataCollection collection;
    private final MessageBusAdapter.DataType dataType;

    public MessageBusRequest(DataCollection collection, MessageBusAdapter.DataType dataType) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        this.collection = collection;
        this.dataType = dataType;
    }

    public final DataCollection getCollection() {
        return this.collection;
    }

    public final MessageBusAdapter.DataType getDataType() {
        return this.dataType;
    }
}
