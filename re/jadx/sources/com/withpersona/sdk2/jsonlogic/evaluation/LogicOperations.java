package com.withpersona.sdk2.jsonlogic.evaluation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.jsonlogic.operation.FunctionalLogicOperation;
import com.withpersona.sdk2.jsonlogic.operation.StandardLogicOperation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogicOperations.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/jsonlogic/evaluation/LogicOperations;", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LogicOperations {
    public final Map<String, FunctionalLogicOperation> functionalOperations;
    public final Map<String, StandardLogicOperation> standardOperations;

    public LogicOperations() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LogicOperations(Map<String, ? extends StandardLogicOperation> standardOperations, Map<String, ? extends FunctionalLogicOperation> functionalOperations) {
        Intrinsics.checkNotNullParameter(standardOperations, "standardOperations");
        Intrinsics.checkNotNullParameter(functionalOperations, "functionalOperations");
        this.standardOperations = standardOperations;
        this.functionalOperations = functionalOperations;
    }

    public static LogicOperations copy$default(LogicOperations logicOperations, Map standardOperations, Map functionalOperations, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            standardOperations = logicOperations.standardOperations;
        }
        if ((i2 & 2) != 0) {
            functionalOperations = logicOperations.functionalOperations;
        }
        logicOperations.getClass();
        Intrinsics.checkNotNullParameter(standardOperations, "standardOperations");
        Intrinsics.checkNotNullParameter(functionalOperations, "functionalOperations");
        return new LogicOperations(standardOperations, functionalOperations);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogicOperations)) {
            return false;
        }
        LogicOperations logicOperations = (LogicOperations) obj;
        return Intrinsics.areEqual(this.standardOperations, logicOperations.standardOperations) && Intrinsics.areEqual(this.functionalOperations, logicOperations.functionalOperations);
    }

    public final int hashCode() {
        return this.functionalOperations.hashCode() + (this.standardOperations.hashCode() * 31);
    }

    public final String toString() {
        return "LogicOperations(standardOperations=" + this.standardOperations + ", functionalOperations=" + this.functionalOperations + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
