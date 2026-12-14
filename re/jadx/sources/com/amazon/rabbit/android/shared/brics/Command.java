package com.amazon.rabbit.android.shared.brics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbit.instruction.client.kotlin.Instruction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParentInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Command;", "", "<init>", "()V", "Execute", PickupPreReqMetricsDelegateImpl.FINISH, "Lcom/amazon/rabbit/android/shared/brics/Command$Execute;", "Lcom/amazon/rabbit/android/shared/brics/Command$Finish;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Command {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ParentInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Command$Execute;", "Lcom/amazon/rabbit/android/shared/brics/Command;", "instructions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "<init>", "(Ljava/util/List;)V", "getInstructions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Execute extends Command {
        public static final int $stable = 8;
        private final List<Instruction> instructions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Execute(List<Instruction> instructions) {
            super(null);
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            this.instructions = instructions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Execute copy$default(Execute execute, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = execute.instructions;
            }
            return execute.copy(list);
        }

        public final List<Instruction> component1() {
            return this.instructions;
        }

        public final Execute copy(List<Instruction> instructions) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            return new Execute(instructions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Execute) && Intrinsics.areEqual(this.instructions, ((Execute) other).instructions);
        }

        public final List<Instruction> getInstructions() {
            return this.instructions;
        }

        public int hashCode() {
            return this.instructions.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Execute(instructions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.instructions);
        }
    }

    /* JADX INFO: compiled from: ParentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/brics/Command$Finish;", "Lcom/amazon/rabbit/android/shared/brics/Command;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends Command {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    private Command() {
    }

    public /* synthetic */ Command(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
