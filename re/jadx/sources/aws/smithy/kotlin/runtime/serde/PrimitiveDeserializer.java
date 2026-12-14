package aws.smithy.kotlin.runtime.serde;

import aws.smithy.kotlin.runtime.content.Document;
import aws.smithy.kotlin.runtime.time.Instant;
import aws.smithy.kotlin.runtime.time.TimestampFormat;

/* JADX INFO: compiled from: Deserializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface PrimitiveDeserializer {
    boolean deserializeBoolean();

    Document deserializeDocument();

    double deserializeDouble();

    float deserializeFloat();

    Instant deserializeInstant(TimestampFormat timestampFormat);

    int deserializeInt();

    long deserializeLong();

    String deserializeString();
}
