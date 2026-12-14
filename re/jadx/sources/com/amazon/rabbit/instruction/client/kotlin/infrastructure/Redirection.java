package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/Redirection;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ApiInfrastructureResponse;", "statusCode", "", "headers", "", "", "", "<init>", "(ILjava/util/Map;)V", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Redirection<T> extends ApiInfrastructureResponse<T> {
    private final Map<String, List<String>> headers;
    private final int statusCode;

    /* JADX WARN: Multi-variable type inference failed */
    public Redirection() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Redirection(int i2, Map<String, ? extends List<String>> headers) {
        super(ResponseType.Redirection);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.statusCode = i2;
        this.headers = headers;
    }

    public /* synthetic */ Redirection(int i2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i2, (i3 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public int getStatusCode() {
        return this.statusCode;
    }
}
