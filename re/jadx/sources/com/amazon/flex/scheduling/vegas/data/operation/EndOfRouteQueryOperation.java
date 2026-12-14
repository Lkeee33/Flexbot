package com.amazon.flex.scheduling.vegas.data.operation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.unified.endofroute.EndOfRouteModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteQueryOperation.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation$EndOfRouteResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "EndOfRouteResult", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EndOfRouteQueryOperation implements QueryOperation<EndOfRouteResult> {
    public static final int $stable = 0;
    public static final EndOfRouteQueryOperation INSTANCE = new EndOfRouteQueryOperation();

    /* JADX INFO: compiled from: EndOfRouteQueryOperation.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/EndOfRouteQueryOperation$EndOfRouteResult;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "endOfResultModel", "Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteModel;", "<init>", "(Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteModel;)V", "getEndOfResultModel", "()Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EndOfRouteResult implements QueryOperation.QueryResult {
        public static final int $stable = 8;
        private final EndOfRouteModel endOfResultModel;

        public EndOfRouteResult(EndOfRouteModel endOfResultModel) {
            Intrinsics.checkNotNullParameter(endOfResultModel, "endOfResultModel");
            this.endOfResultModel = endOfResultModel;
        }

        public static /* synthetic */ EndOfRouteResult copy$default(EndOfRouteResult endOfRouteResult, EndOfRouteModel endOfRouteModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endOfRouteModel = endOfRouteResult.endOfResultModel;
            }
            return endOfRouteResult.copy(endOfRouteModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndOfRouteModel getEndOfResultModel() {
            return this.endOfResultModel;
        }

        public final EndOfRouteResult copy(EndOfRouteModel endOfResultModel) {
            Intrinsics.checkNotNullParameter(endOfResultModel, "endOfResultModel");
            return new EndOfRouteResult(endOfResultModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EndOfRouteResult) && Intrinsics.areEqual(this.endOfResultModel, ((EndOfRouteResult) other).endOfResultModel);
        }

        public final EndOfRouteModel getEndOfResultModel() {
            return this.endOfResultModel;
        }

        public int hashCode() {
            return this.endOfResultModel.hashCode();
        }

        public String toString() {
            return "EndOfRouteResult(endOfResultModel=" + this.endOfResultModel + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private EndOfRouteQueryOperation() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof EndOfRouteQueryOperation);
    }

    public int hashCode() {
        return -1511237253;
    }

    public String toString() {
        return "EndOfRouteQueryOperation";
    }
}
