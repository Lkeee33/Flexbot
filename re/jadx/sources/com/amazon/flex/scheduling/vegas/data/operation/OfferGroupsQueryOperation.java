package com.amazon.flex.scheduling.vegas.data.operation;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferGroupsQueryOperation.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/OfferGroupsQueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation;", "Lcom/amazon/flex/scheduling/vegas/data/operation/OfferGroupsQueryOperation$OfferGroupsResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "OfferGroupsResult", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferGroupsQueryOperation implements QueryOperation<OfferGroupsResult> {
    public static final int $stable = 0;
    public static final OfferGroupsQueryOperation INSTANCE = new OfferGroupsQueryOperation();

    /* JADX INFO: compiled from: OfferGroupsQueryOperation.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/data/operation/OfferGroupsQueryOperation$OfferGroupsResult;", "Lcom/amazon/flex/scheduling/vegas/data/operation/QueryOperation$QueryResult;", "navigationTitle", "", "headerText", "containerListSections", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getNavigationTitle", "()Ljava/lang/String;", "getHeaderText", "getContainerListSections", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OfferGroupsResult implements QueryOperation.QueryResult {
        public static final int $stable = 8;
        private final List<VegasRow> containerListSections;
        private final String headerText;
        private final String navigationTitle;

        /* JADX WARN: Multi-variable type inference failed */
        public OfferGroupsResult(String navigationTitle, String str, List<? extends VegasRow> containerListSections) {
            Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
            Intrinsics.checkNotNullParameter(containerListSections, "containerListSections");
            this.navigationTitle = navigationTitle;
            this.headerText = str;
            this.containerListSections = containerListSections;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OfferGroupsResult copy$default(OfferGroupsResult offerGroupsResult, String str, String str2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = offerGroupsResult.navigationTitle;
            }
            if ((i2 & 2) != 0) {
                str2 = offerGroupsResult.headerText;
            }
            if ((i2 & 4) != 0) {
                list = offerGroupsResult.containerListSections;
            }
            return offerGroupsResult.copy(str, str2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        public final List<VegasRow> component3() {
            return this.containerListSections;
        }

        public final OfferGroupsResult copy(String navigationTitle, String headerText, List<? extends VegasRow> containerListSections) {
            Intrinsics.checkNotNullParameter(navigationTitle, "navigationTitle");
            Intrinsics.checkNotNullParameter(containerListSections, "containerListSections");
            return new OfferGroupsResult(navigationTitle, headerText, containerListSections);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferGroupsResult)) {
                return false;
            }
            OfferGroupsResult offerGroupsResult = (OfferGroupsResult) other;
            return Intrinsics.areEqual(this.navigationTitle, offerGroupsResult.navigationTitle) && Intrinsics.areEqual(this.headerText, offerGroupsResult.headerText) && Intrinsics.areEqual(this.containerListSections, offerGroupsResult.containerListSections);
        }

        public final List<VegasRow> getContainerListSections() {
            return this.containerListSections;
        }

        public final String getHeaderText() {
            return this.headerText;
        }

        public final String getNavigationTitle() {
            return this.navigationTitle;
        }

        public int hashCode() {
            int iHashCode = this.navigationTitle.hashCode() * 31;
            String str = this.headerText;
            return this.containerListSections.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            String str = this.navigationTitle;
            String str2 = this.headerText;
            return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("OfferGroupsResult(navigationTitle=", str, ", headerText=", str2, ", containerListSections="), this.containerListSections, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private OfferGroupsQueryOperation() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof OfferGroupsQueryOperation);
    }

    public int hashCode() {
        return 1881129674;
    }

    public String toString() {
        return "OfferGroupsQueryOperation";
    }
}
