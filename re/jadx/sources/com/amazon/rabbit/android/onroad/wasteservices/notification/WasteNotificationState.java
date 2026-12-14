package com.amazon.rabbit.android.onroad.wasteservices.notification;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteNotificationInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationState$Setup;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteNotificationState {

    /* JADX INFO: compiled from: WasteNotificationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationState$Setup;", "Lcom/amazon/rabbit/android/onroad/wasteservices/notification/WasteNotificationState;", "title", "", "numberOfPackageDelivered", "centerHeader", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getNumberOfPackageDelivered", "getCenterHeader", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends WasteNotificationState {
        private final String centerHeader;
        private final String numberOfPackageDelivered;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String title, String numberOfPackageDelivered, String centerHeader) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
            Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
            this.title = title;
            this.numberOfPackageDelivered = numberOfPackageDelivered;
            this.centerHeader = centerHeader;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.title;
            }
            if ((i2 & 2) != 0) {
                str2 = setup.numberOfPackageDelivered;
            }
            if ((i2 & 4) != 0) {
                str3 = setup.centerHeader;
            }
            return setup.copy(str, str2, str3);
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

        public final Setup copy(String title, String numberOfPackageDelivered, String centerHeader) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
            Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
            return new Setup(title, numberOfPackageDelivered, centerHeader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.title, setup.title) && Intrinsics.areEqual(this.numberOfPackageDelivered, setup.numberOfPackageDelivered) && Intrinsics.areEqual(this.centerHeader, setup.centerHeader);
        }

        public final String getCenterHeader() {
            return this.centerHeader;
        }

        public final String getNumberOfPackageDelivered() {
            return this.numberOfPackageDelivered;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.centerHeader.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.numberOfPackageDelivered);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.numberOfPackageDelivered;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Setup(title=", str, ", numberOfPackageDelivered=", str2, ", centerHeader="), this.centerHeader, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private WasteNotificationState() {
    }

    public /* synthetic */ WasteNotificationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
