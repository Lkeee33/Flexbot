package com.amazon.rabbit.routeassignment.inappalert;

import com.amazon.rds.alert.RDSAlertType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: InAppAlertDelegate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010JZ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/inappalert/InAppAlertDelegate;", "", "showInAppAlert", "", "title", "", "message", "alertType", "Lcom/amazon/rds/alert/RDSAlertType;", "isCloseButtonVisible", "", "timeoutDuration", "", "onAlertClick", "Lkotlin/Function0;", "onCloseClick", "Companion", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InAppAlertDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final long DEFAULT_ALERT_TIMEOUT = 5000;
    public static final long INDEFINITE_ALERT_TIMEOUT = 0;

    /* JADX INFO: compiled from: InAppAlertDelegate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/routeassignment/inappalert/InAppAlertDelegate$Companion;", "", "<init>", "()V", "DEFAULT_ALERT_TIMEOUT", "", "INDEFINITE_ALERT_TIMEOUT", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final long DEFAULT_ALERT_TIMEOUT = 5000;
        public static final long INDEFINITE_ALERT_TIMEOUT = 0;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: InAppAlertDelegate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showInAppAlert$default(InAppAlertDelegate inAppAlertDelegate, String str, String str2, RDSAlertType rDSAlertType, boolean z2, long j2, Function0 function0, Function0 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInAppAlert");
        }
        if ((i2 & 4) != 0) {
            rDSAlertType = RDSAlertType.Warning;
        }
        RDSAlertType rDSAlertType2 = rDSAlertType;
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        inAppAlertDelegate.showInAppAlert(str, str2, rDSAlertType2, z2, (i2 & 16) != 0 ? 5000L : j2, (i2 & 32) != 0 ? null : function0, (i2 & 64) != 0 ? null : function1);
    }

    void showInAppAlert(String title, String message, RDSAlertType alertType, boolean isCloseButtonVisible, long timeoutDuration, Function0<Unit> onAlertClick, Function0<Unit> onCloseClick);
}
