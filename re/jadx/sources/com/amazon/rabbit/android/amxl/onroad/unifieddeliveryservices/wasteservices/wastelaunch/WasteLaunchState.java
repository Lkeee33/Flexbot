package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastelaunch;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsHelpOptions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteLaunchInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchState$Setup;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteLaunchState {

    /* JADX INFO: compiled from: WasteLaunchInteractor.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchState$Setup;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchState;", "title", "", "numberOfPackageDelivered", "centerHeader", "helpOptions", "", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsHelpOptions;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getNumberOfPackageDelivered", "getCenterHeader", "getHelpOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends WasteLaunchState {
        private final String centerHeader;
        private final List<UdsHelpOptions> helpOptions;
        private final String numberOfPackageDelivered;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Setup(String title, String numberOfPackageDelivered, String centerHeader, List<? extends UdsHelpOptions> helpOptions) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
            Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
            Intrinsics.checkNotNullParameter(helpOptions, "helpOptions");
            this.title = title;
            this.numberOfPackageDelivered = numberOfPackageDelivered;
            this.centerHeader = centerHeader;
            this.helpOptions = helpOptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Setup copy$default(Setup setup, String str, String str2, String str3, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.title;
            }
            if ((i2 & 2) != 0) {
                str2 = setup.numberOfPackageDelivered;
            }
            if ((i2 & 4) != 0) {
                str3 = setup.centerHeader;
            }
            if ((i2 & 8) != 0) {
                list = setup.helpOptions;
            }
            return setup.copy(str, str2, str3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNumberOfPackageDelivered() {
            return this.numberOfPackageDelivered;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCenterHeader() {
            return this.centerHeader;
        }

        public final List<UdsHelpOptions> component4() {
            return this.helpOptions;
        }

        public final Setup copy(String title, String numberOfPackageDelivered, String centerHeader, List<? extends UdsHelpOptions> helpOptions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
            Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
            Intrinsics.checkNotNullParameter(helpOptions, "helpOptions");
            return new Setup(title, numberOfPackageDelivered, centerHeader, helpOptions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.title, setup.title) && Intrinsics.areEqual(this.numberOfPackageDelivered, setup.numberOfPackageDelivered) && Intrinsics.areEqual(this.centerHeader, setup.centerHeader) && Intrinsics.areEqual(this.helpOptions, setup.helpOptions);
        }

        public final String getCenterHeader() {
            return this.centerHeader;
        }

        public final List<UdsHelpOptions> getHelpOptions() {
            return this.helpOptions;
        }

        public final String getNumberOfPackageDelivered() {
            return this.numberOfPackageDelivered;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.helpOptions.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.numberOfPackageDelivered), 31, this.centerHeader);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.numberOfPackageDelivered;
            return Z$$ExternalSyntheticOutline0.m(this.centerHeader, ", helpOptions=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("Setup(title=", str, ", numberOfPackageDelivered=", str2, ", centerHeader="), this.helpOptions);
        }
    }

    private WasteLaunchState() {
    }

    public /* synthetic */ WasteLaunchState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
