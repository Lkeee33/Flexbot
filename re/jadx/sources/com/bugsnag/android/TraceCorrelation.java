package com.bugsnag.android;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: TraceCorrelation.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class TraceCorrelation implements JsonStream.Streamable {
    public final long spanId;
    public final UUID traceId;

    public TraceCorrelation(UUID uuid, long j2) {
        this.traceId = uuid;
        this.spanId = j2;
    }

    public static TraceCorrelation copy$default(TraceCorrelation traceCorrelation, UUID uuid, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uuid = traceCorrelation.traceId;
        }
        if ((i2 & 2) != 0) {
            j2 = traceCorrelation.spanId;
        }
        traceCorrelation.getClass();
        return new TraceCorrelation(uuid, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TraceCorrelation)) {
            return false;
        }
        TraceCorrelation traceCorrelation = (TraceCorrelation) obj;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.traceId, traceCorrelation.traceId) && this.spanId == traceCorrelation.spanId;
    }

    public final int hashCode() {
        return Long.hashCode(this.spanId) + (this.traceId.hashCode() * 31);
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        jsonStream.beginObject();
        jsonStream.name("traceId");
        UUID uuid = this.traceId;
        String str = String.format("%016x%016x", Arrays.copyOf(new Object[]{Long.valueOf(uuid.getMostSignificantBits()), Long.valueOf(uuid.getLeastSignificantBits())}, 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        jsonStream.value(str);
        jsonStream.name("spanId");
        String str2 = String.format("%016x", Arrays.copyOf(new Object[]{Long.valueOf(this.spanId)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(this, *args)");
        jsonStream.value(str2);
        jsonStream.endObject();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceCorrelation(traceId=");
        sb.append(this.traceId);
        sb.append(", spanId=");
        return BackEventCompat$$ExternalSyntheticOutline3.m(sb, this.spanId, ')');
    }
}
