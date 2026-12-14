package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00100\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ApiInfrastructureResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "responseType", "Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ResponseType;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ResponseType;)V", "getResponseType", "()Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ResponseType;", "statusCode", "", "getStatusCode", "()I", "headers", "", "", "", "getHeaders", "()Ljava/util/Map;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ApiInfrastructureResponse<T> {
    private final ResponseType responseType;

    public ApiInfrastructureResponse(ResponseType responseType) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.responseType = responseType;
    }

    public abstract Map<String, List<String>> getHeaders();

    public final ResponseType getResponseType() {
        return this.responseType;
    }

    public abstract int getStatusCode();
}
