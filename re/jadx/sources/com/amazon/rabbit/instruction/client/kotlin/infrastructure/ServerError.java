package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiInfrastructureResponse.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ServerError;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ApiInfrastructureResponse;", "message", "", ExtendedNewsfeedRow.BODY, "", "statusCode", "", "headers", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/Object;ILjava/util/Map;)V", "getMessage", "()Ljava/lang/String;", "getBody", "()Ljava/lang/Object;", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServerError<T> extends ApiInfrastructureResponse<T> {
    private final Object body;
    private final Map<String, List<String>> headers;
    private final String message;
    private final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ServerError(String str, Object obj, int i2, Map<String, ? extends List<String>> headers) {
        super(ResponseType.ServerError);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.message = str;
        this.body = obj;
        this.statusCode = i2;
        this.headers = headers;
    }

    public /* synthetic */ ServerError(String str, Object obj, int i2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : obj, (i3 & 4) != 0 ? -1 : i2, map);
    }

    public final Object getBody() {
        return this.body;
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiInfrastructureResponse
    public int getStatusCode() {
        return this.statusCode;
    }
}
