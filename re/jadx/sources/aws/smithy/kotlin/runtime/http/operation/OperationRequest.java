package aws.smithy.kotlin.runtime.http.operation;

import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OperationRequest<T> {
    public final ExecutionContext context;
    public final T subject;

    public OperationRequest() {
        throw null;
    }

    public OperationRequest(ExecutionContext context, T t2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.subject = t2;
    }

    public static OperationRequest copy$default(OperationRequest operationRequest, ExecutionContext context, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            context = operationRequest.context;
        }
        if ((i2 & 2) != 0) {
            obj = operationRequest.subject;
        }
        operationRequest.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        return new OperationRequest(context, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperationRequest)) {
            return false;
        }
        OperationRequest operationRequest = (OperationRequest) obj;
        return Intrinsics.areEqual(this.context, operationRequest.context) && Intrinsics.areEqual(this.subject, operationRequest.subject);
    }

    public final int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        T t2 = this.subject;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperationRequest(context=");
        sb.append(this.context);
        sb.append(", subject=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.subject, ')');
    }
}
