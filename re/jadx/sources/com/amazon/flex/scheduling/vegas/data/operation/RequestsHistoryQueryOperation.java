package com.amazon.flex.scheduling.vegas.data.operation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestsHistoryQueryOperation.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation$RequestsHistoryResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RequestsHistoryResult", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestsHistoryQueryOperation implements QueryOperation<RequestsHistoryResult> {
    public static final int $stable = 0;
    public static final RequestsHistoryQueryOperation INSTANCE = new RequestsHistoryQueryOperation();

    /* JADX INFO: compiled from: RequestsHistoryQueryOperation.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/RequestsHistoryQueryOperation$RequestsHistoryResult;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "navigationTitle", "", "containerListSections", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getNavigationTitle", "()Ljava/lang/String;", "getContainerListSections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RequestsHistoryResult implements QueryOperation.QueryResult {
        public static final int $stable = 8;
        private final List<VegasRow> containerListSections;
        private final String navigationTitle;

        /* JADX WARN: Multi-variable type inference failed */
        public RequestsHistoryResult(String navigationTitle, List<? extends VegasRow> containerListSections) {
            Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
            Intrinsics.checkNotNullParameter(containerListSections, "containerListSections");
            this.navigationTitle = navigationTitle;
            this.containerListSections = containerListSections;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestsHistoryResult copy$default(RequestsHistoryResult requestsHistoryResult, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = requestsHistoryResult.navigationTitle;
            }
            if ((i2 & 2) != 0) {
                list = requestsHistoryResult.containerListSections;
            }
            return requestsHistoryResult.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        public final List<VegasRow> component2() {
            return this.containerListSections;
        }

        public final RequestsHistoryResult copy(String navigationTitle, List<? extends VegasRow> containerListSections) {
            Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
            Intrinsics.checkNotNullParameter(containerListSections, "containerListSections");
            return new RequestsHistoryResult(navigationTitle, containerListSections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestsHistoryResult)) {
                return false;
            }
            RequestsHistoryResult requestsHistoryResult = (RequestsHistoryResult) other;
            return Intrinsics.areEqual(this.navigationTitle, requestsHistoryResult.navigationTitle) && Intrinsics.areEqual(this.containerListSections, requestsHistoryResult.containerListSections);
        }

        public final List<VegasRow> getContainerListSections() {
            return this.containerListSections;
        }

        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        public int hashCode() {
            return this.containerListSections.hashCode() + (this.navigationTitle.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("RequestsHistoryResult(navigationTitle=", this.navigationTitle, ", containerListSections=", CrashDetailKeys.CLOSED_PARENTHESIS, this.containerListSections);
        }
    }

    private RequestsHistoryQueryOperation() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof RequestsHistoryQueryOperation);
    }

    public int hashCode() {
        return -326155734;
    }

    public String toString() {
        return "RequestsHistoryQueryOperation";
    }
}
