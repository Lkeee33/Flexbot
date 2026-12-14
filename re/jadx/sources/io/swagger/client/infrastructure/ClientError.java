package io.swagger.client.infrastructure;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Lio/swagger/client/infrastructure/ClientError;", ExifInterface.GPS_DIRECTION_TRUE, "Lio/swagger/client/infrastructure/ApiInfrastructureResponse;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClientError<T> extends ApiInfrastructureResponse<T> {
    public final Object body;
    public final Map<String, List<String>> headers;

    public ClientError() {
        this(null, MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientError(String str, Map headers) {
        super(ResponseType.ClientError);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.body = str;
        this.headers = headers;
    }
}
