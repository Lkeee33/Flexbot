package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsRowEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowEvent;", "", "<init>", "()V", "ServicesCheckboxSelectionEvent", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowEvent$ServicesCheckboxSelectionEvent;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UdsRowEvent {

    /* JADX INFO: compiled from: UdsRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowEvent$ServicesCheckboxSelectionEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowEvent;", "checkboxId", "", "packageIds", "", "headerDescription", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCheckboxId", "()Ljava/lang/String;", "getPackageIds", "()Ljava/util/List;", "getHeaderDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ServicesCheckboxSelectionEvent extends UdsRowEvent {
        private final String checkboxId;
        private final String headerDescription;
        private final List<String> packageIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServicesCheckboxSelectionEvent(String checkboxId, List<String> packageIds, String headerDescription) {
            super(null);
            Intrinsics.checkNotNullParameter(checkboxId, "checkboxId");
            Intrinsics.checkNotNullParameter(packageIds, "packageIds");
            Intrinsics.checkNotNullParameter(headerDescription, "headerDescription");
            this.checkboxId = checkboxId;
            this.packageIds = packageIds;
            this.headerDescription = headerDescription;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ServicesCheckboxSelectionEvent copy$default(ServicesCheckboxSelectionEvent servicesCheckboxSelectionEvent, String str, List list, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = servicesCheckboxSelectionEvent.checkboxId;
            }
            if ((i2 & 2) != 0) {
                list = servicesCheckboxSelectionEvent.packageIds;
            }
            if ((i2 & 4) != 0) {
                str2 = servicesCheckboxSelectionEvent.headerDescription;
            }
            return servicesCheckboxSelectionEvent.copy(str, list, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCheckboxId() {
            return this.checkboxId;
        }

        public final List<String> component2() {
            return this.packageIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeaderDescription() {
            return this.headerDescription;
        }

        public final ServicesCheckboxSelectionEvent copy(String checkboxId, List<String> packageIds, String headerDescription) {
            Intrinsics.checkNotNullParameter(checkboxId, "checkboxId");
            Intrinsics.checkNotNullParameter(packageIds, "packageIds");
            Intrinsics.checkNotNullParameter(headerDescription, "headerDescription");
            return new ServicesCheckboxSelectionEvent(checkboxId, packageIds, headerDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServicesCheckboxSelectionEvent)) {
                return false;
            }
            ServicesCheckboxSelectionEvent servicesCheckboxSelectionEvent = (ServicesCheckboxSelectionEvent) other;
            return Intrinsics.areEqual(this.checkboxId, servicesCheckboxSelectionEvent.checkboxId) && Intrinsics.areEqual(this.packageIds, servicesCheckboxSelectionEvent.packageIds) && Intrinsics.areEqual(this.headerDescription, servicesCheckboxSelectionEvent.headerDescription);
        }

        public final String getCheckboxId() {
            return this.checkboxId;
        }

        public final String getHeaderDescription() {
            return this.headerDescription;
        }

        public final List<String> getPackageIds() {
            return this.packageIds;
        }

        public int hashCode() {
            return this.headerDescription.hashCode() + B$$ExternalSyntheticOutline0.m(this.checkboxId.hashCode() * 31, 31, this.packageIds);
        }

        public String toString() {
            String str = this.checkboxId;
            List<String> list = this.packageIds;
            return G$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("ServicesCheckboxSelectionEvent(checkboxId=", str, ", packageIds=", ", headerDescription=", list), this.headerDescription, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private UdsRowEvent() {
    }

    public /* synthetic */ UdsRowEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
