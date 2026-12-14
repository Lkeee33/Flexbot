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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/Informational;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ApiInfrastructureResponse;", "statusText", "", "statusCode", "", "headers", "", "", "<init>", "(Ljava/lang/String;ILjava/util/Map;)V", "getStatusText", "()Ljava/lang/String;", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Informational<T> extends ApiInfrastructureResponse<T> {
    private final Map<String, List<String>> headers;
    private final int statusCode;
    private final String statusText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Informational(String statusText, int i2, Map<String, ? extends List<String>> headers) {
        super(ResponseType.Informational);
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.statusText = statusText;
        this.statusCode = i2;
        this.headers = headers;
    }

    public /* synthetic */ Informational(String str, int i2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusText() {
        return this.statusText;
    }
}
