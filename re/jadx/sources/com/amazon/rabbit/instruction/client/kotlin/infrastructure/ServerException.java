package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/ServerException;", "Ljava/lang/RuntimeException;", "message", "", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "()V", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Companion", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ServerException extends RuntimeException {
    private static final long serialVersionUID = 456;
    private final Integer code;

    public ServerException() {
        this(null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServerException(String message) {
        this(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public ServerException(String str, Integer num) {
        super(str);
        this.code = num;
    }

    public /* synthetic */ ServerException(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : num);
    }

    public final Integer getCode() {
        return this.code;
    }
}
