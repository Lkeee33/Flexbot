package io.swagger.client.infrastructure;

import kotlin.Metadata;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/swagger/client/infrastructure/ServerException;", "Ljava/lang/RuntimeException;", "<init>", "()V", "Companion", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ServerException extends RuntimeException {
    private static final long serialVersionUID = 456;
    public final Integer code;

    public ServerException() {
        this(null, null);
    }

    public ServerException(String str, Integer num) {
        super(str);
        this.code = num;
    }
}
