package com.amazon.rabbit.android.shared.intrinsics;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.amazon.weblab.metrics.MetricConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplyOperatorTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 2)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001d\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u001d\u0010\r\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u000e\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u000f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/tasks/Task;", "<init>", "()V", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "add", "value1", "value2", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "subtract", "multiply", "divide", "mod", "Contract", MetricConstants.MetricKey.OPERATION, "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ApplyOperatorTask<T> implements Task {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ApplyOperatorTask.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00028\u0001HÀ\u0003¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00028\u0001HÀ\u0003¢\u0006\u0004\b\u0014\u0010\fJ2\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00028\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00028\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Contract;", ExifInterface.GPS_DIRECTION_TRUE, "", "operation", "Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Operation;", "value1", "value2", "<init>", "(Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Operation;Ljava/lang/Object;Ljava/lang/Object;)V", "getOperation$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Operation;", "getValue1$RabbitAndroidCommon_release", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getValue2$RabbitAndroidCommon_release", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "copy", "(Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Operation;Ljava/lang/Object;Ljava/lang/Object;)Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Contract;", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Contract<T> {
        public static final int $stable = 0;
        private final Operation operation;
        private final T value1;
        private final T value2;

        public Contract(Operation operation, T t2, T t3) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            this.value1 = t2;
            this.value2 = t3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Contract copy$default(Contract contract, Operation operation, Object obj, Object obj2, int i2, Object obj3) {
            if ((i2 & 1) != 0) {
                operation = contract.operation;
            }
            if ((i2 & 2) != 0) {
                obj = contract.value1;
            }
            if ((i2 & 4) != 0) {
                obj2 = contract.value2;
            }
            return contract.copy(operation, obj, obj2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final Operation getOperation() {
            return this.operation;
        }

        public final T component2$RabbitAndroidCommon_release() {
            return this.value1;
        }

        public final T component3$RabbitAndroidCommon_release() {
            return this.value2;
        }

        public final Contract<T> copy(Operation operation, T value1, T value2) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return new Contract<>(operation, value1, value2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Contract)) {
                return false;
            }
            Contract contract = (Contract) other;
            return this.operation == contract.operation && Intrinsics.areEqual(this.value1, contract.value1) && Intrinsics.areEqual(this.value2, contract.value2);
        }

        public final Operation getOperation$RabbitAndroidCommon_release() {
            return this.operation;
        }

        public final T getValue1$RabbitAndroidCommon_release() {
            return this.value1;
        }

        public final T getValue2$RabbitAndroidCommon_release() {
            return this.value2;
        }

        public int hashCode() {
            int iHashCode = this.operation.hashCode() * 31;
            T t2 = this.value1;
            int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
            T t3 = this.value2;
            return iHashCode2 + (t3 != null ? t3.hashCode() : 0);
        }

        public String toString() {
            Operation operation = this.operation;
            T t2 = this.value1;
            T t3 = this.value2;
            StringBuilder sb = new StringBuilder("Contract(operation=");
            sb.append(operation);
            sb.append(", value1=");
            sb.append(t2);
            sb.append(", value2=");
            return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, t3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ApplyOperatorTask.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/ApplyOperatorTask$Operation;", "", "<init>", "(Ljava/lang/String;I)V", "ADD", "SUBTRACT", "MULTIPLY", "DIVIDE", "MODULO", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Operation {
        ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE,
        MODULO;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Operation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ApplyOperatorTask.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Operation.values().length];
            try {
                iArr[Operation.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Operation.SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Operation.MULTIPLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Operation.DIVIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Operation.MODULO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract T add(T value1, T value2);

    public abstract T divide(T value1, T value2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        Object objAdd;
        Intrinsics.checkNotNullParameter(input, "input");
        Gson gson = new Gson();
        Contract contract = (Contract) gson.fromJson(input, (Type) new TypeToken<Contract<T>>() { // from class: com.amazon.rabbit.android.shared.intrinsics.ApplyOperatorTask$execute$contract$1
        }.getRawType());
        int i2 = WhenMappings.$EnumSwitchMapping$0[contract.getOperation$RabbitAndroidCommon_release().ordinal()];
        if (i2 == 1) {
            objAdd = add(contract.getValue1$RabbitAndroidCommon_release(), contract.getValue2$RabbitAndroidCommon_release());
        } else if (i2 == 2) {
            objAdd = subtract(contract.getValue1$RabbitAndroidCommon_release(), contract.getValue2$RabbitAndroidCommon_release());
        } else if (i2 == 3) {
            objAdd = multiply(contract.getValue1$RabbitAndroidCommon_release(), contract.getValue2$RabbitAndroidCommon_release());
        } else if (i2 == 4) {
            objAdd = divide(contract.getValue1$RabbitAndroidCommon_release(), contract.getValue2$RabbitAndroidCommon_release());
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            objAdd = mod(contract.getValue1$RabbitAndroidCommon_release(), contract.getValue2$RabbitAndroidCommon_release());
        }
        JsonElement jsonTree = gson.toJsonTree(objAdd);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        return jsonTree;
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }

    public abstract T mod(T value1, T value2);

    public abstract T multiply(T value1, T value2);

    public abstract T subtract(T value1, T value2);
}
