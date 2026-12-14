package com.amazon.flex.rabbit.sentinel.statemachine.states.outputDataStore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutputDataStoreRouter.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/outputDataStore/OutputDataStoreTaskHandlerOutput;", "", "weblabs", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/outputDataStore/Weblabs;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/outputDataStore/Weblabs;)V", "getWeblabs", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/outputDataStore/Weblabs;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OutputDataStoreTaskHandlerOutput {
    public static final int $stable = 0;
    private final Weblabs weblabs;

    public OutputDataStoreTaskHandlerOutput(Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        this.weblabs = weblabs;
    }

    public static /* synthetic */ OutputDataStoreTaskHandlerOutput copy$default(OutputDataStoreTaskHandlerOutput outputDataStoreTaskHandlerOutput, Weblabs weblabs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            weblabs = outputDataStoreTaskHandlerOutput.weblabs;
        }
        return outputDataStoreTaskHandlerOutput.copy(weblabs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public final OutputDataStoreTaskHandlerOutput copy(Weblabs weblabs) {
        Intrinsics.checkNotNullParameter(weblabs, "weblabs");
        return new OutputDataStoreTaskHandlerOutput(weblabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OutputDataStoreTaskHandlerOutput) && Intrinsics.areEqual(this.weblabs, ((OutputDataStoreTaskHandlerOutput) other).weblabs);
    }

    public final Weblabs getWeblabs() {
        return this.weblabs;
    }

    public int hashCode() {
        return this.weblabs.hashCode();
    }

    public String toString() {
        return "OutputDataStoreTaskHandlerOutput(weblabs=" + this.weblabs + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
