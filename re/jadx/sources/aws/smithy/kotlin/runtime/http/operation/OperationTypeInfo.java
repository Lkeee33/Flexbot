package aws.smithy.kotlin.runtime.http.operation;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: SdkHttpOperation.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OperationTypeInfo {
    public final KClass<?> inputType;
    public final KClass<?> outputType;

    public OperationTypeInfo(KClass<?> inputType, KClass<?> outputType) {
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(outputType, "outputType");
        this.inputType = inputType;
        this.outputType = outputType;
    }

    public static OperationTypeInfo copy$default(OperationTypeInfo operationTypeInfo, KClass inputType, KClass outputType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inputType = operationTypeInfo.inputType;
        }
        if ((i2 & 2) != 0) {
            outputType = operationTypeInfo.outputType;
        }
        operationTypeInfo.getClass();
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        Intrinsics.checkNotNullParameter(outputType, "outputType");
        return new OperationTypeInfo(inputType, outputType);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperationTypeInfo)) {
            return false;
        }
        OperationTypeInfo operationTypeInfo = (OperationTypeInfo) obj;
        return Intrinsics.areEqual(this.inputType, operationTypeInfo.inputType) && Intrinsics.areEqual(this.outputType, operationTypeInfo.outputType);
    }

    public final int hashCode() {
        return this.outputType.hashCode() + (this.inputType.hashCode() * 31);
    }

    public final String toString() {
        return "OperationTypeInfo(inputType=" + this.inputType + ", outputType=" + this.outputType + ')';
    }
}
