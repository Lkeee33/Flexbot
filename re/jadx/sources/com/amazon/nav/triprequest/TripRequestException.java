package com.amazon.nav.triprequest;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripRequestException.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000b\u001a\u00020\u0006H\u0096\u0080\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/nav/triprequest/TripRequestException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "failureReason", "Lcom/amazon/nav/triprequest/TripRequestException$FailureReason;", "message", "", "<init>", "(Lcom/amazon/nav/triprequest/TripRequestException$FailureReason;Ljava/lang/String;)V", "getFailureReason", "()Lcom/amazon/nav/triprequest/TripRequestException$FailureReason;", "toString", "FailureReason", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripRequestException extends RuntimeException {
    private final FailureReason failureReason;

    /* JADX INFO: compiled from: TripRequestException.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/nav/triprequest/TripRequestException$FailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "NETWORK_CONNECTIVITY", "CURRENT_LOCATION_FAILED", "LOCATION_SERVICES_DISABLED", "WAYPOINT_NOT_FOUND", "ROUTE_NOT_FOUND", "ROUTE_TOO_LONG", "START_EQUALS_END", "PT_TIME_CONSTRAINT", "EXTERNAL_SERVICE_ISSUE", "NO_AMAZON_ACCOUNT", "BAD_DESTINATION", "BAD_ORIGIN", "CANNOT_ROUTE", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FailureReason {
        NETWORK_CONNECTIVITY,
        CURRENT_LOCATION_FAILED,
        LOCATION_SERVICES_DISABLED,
        WAYPOINT_NOT_FOUND,
        ROUTE_NOT_FOUND,
        ROUTE_TOO_LONG,
        START_EQUALS_END,
        PT_TIME_CONSTRAINT,
        EXTERNAL_SERVICE_ISSUE,
        NO_AMAZON_ACCOUNT,
        BAD_DESTINATION,
        BAD_ORIGIN,
        CANNOT_ROUTE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FailureReason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripRequestException(FailureReason failureReason, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.failureReason = failureReason;
    }

    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return Camera2CameraImpl$$ExternalSyntheticOutline1.m("TripRequestException: ", this.failureReason.name(), " ", getMessage());
    }
}
