package com.amazon.rabbit.android.shared;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: SDSIngressPoint.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "", "id", "", "isDslp", "", "<init>", "(Ljava/lang/String;IIZ)V", "getId", "()I", "()Z", "UNKNOWN", "HAMBURGER_MENU_DRIVER_SUPPORT", "HAMBURGER_MENU_HELP", "HAMBURGER_MENU_HELP_CONTACT_US", "TOOLBAR_HELP_OPTION_DRIVER_SUPPORT", "HAMBURGER_MENU_FEEDBACK", "EARNINGS_DETAILS_REPORT_A_PROBLEM", "TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US", "MESSAGE_CENTER_CHAT", "UTR_CANCEL", "RETURN_RESTRICTION", "ISSUE_CENTER", "OLSEN_POC", "END_BLOCK_DRIVER_SUPPORT", "AMXL_SERVICES_CALL_SUPPORT", "CHECK_IN_HELP_DRIVER_SUPPORT", "NFC_LATE_CHECKIN_CALL_SUPPORT", "DISCHARGE_HELP_DRIVER_SUPPORT", "AUTO_ASSIGN_WAIT_HELP_DRIVER_SUPPORT", "FSM_PICKUP_HELP_DRIVER_SUPPORT", "DEEPLINK_EMAIL_AUTO_REPLY", "DEEPLINK_STATION_QR_CODE", "DEEPLINK_WEB_SUPPORT_PAGE", "ROBOT_DELIVERY_DRIVER_SUPPORT", "DEFAULT_DRIVER_SUPPORT", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SDSIngressPoint {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDSIngressPoint[] $VALUES;
    public static final SDSIngressPoint CHECK_IN_HELP_DRIVER_SUPPORT;
    public static final SDSIngressPoint END_BLOCK_DRIVER_SUPPORT;
    public static final SDSIngressPoint OLSEN_POC;
    public static final SDSIngressPoint RETURN_RESTRICTION;
    public static final SDSIngressPoint ROBOT_DELIVERY_DRIVER_SUPPORT;
    public static final SDSIngressPoint TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US;
    private final int id;
    private final boolean isDslp;
    public static final SDSIngressPoint UNKNOWN = new SDSIngressPoint("UNKNOWN", 0, 0, false, 2, null);
    public static final SDSIngressPoint HAMBURGER_MENU_DRIVER_SUPPORT = new SDSIngressPoint("HAMBURGER_MENU_DRIVER_SUPPORT", 1, 1, false, 2, null);
    public static final SDSIngressPoint HAMBURGER_MENU_HELP = new SDSIngressPoint("HAMBURGER_MENU_HELP", 2, 2, false, 2, null);
    public static final SDSIngressPoint HAMBURGER_MENU_HELP_CONTACT_US = new SDSIngressPoint("HAMBURGER_MENU_HELP_CONTACT_US", 3, 3, false, 2, null);
    public static final SDSIngressPoint TOOLBAR_HELP_OPTION_DRIVER_SUPPORT = new SDSIngressPoint("TOOLBAR_HELP_OPTION_DRIVER_SUPPORT", 4, 4, false, 2, null);
    public static final SDSIngressPoint HAMBURGER_MENU_FEEDBACK = new SDSIngressPoint("HAMBURGER_MENU_FEEDBACK", 5, 5, false, 2, null);
    public static final SDSIngressPoint EARNINGS_DETAILS_REPORT_A_PROBLEM = new SDSIngressPoint("EARNINGS_DETAILS_REPORT_A_PROBLEM", 6, 6, false, 2, null);
    public static final SDSIngressPoint MESSAGE_CENTER_CHAT = new SDSIngressPoint("MESSAGE_CENTER_CHAT", 8, 8, false);
    public static final SDSIngressPoint UTR_CANCEL = new SDSIngressPoint("UTR_CANCEL", 9, 9, false, 2, null);
    public static final SDSIngressPoint ISSUE_CENTER = new SDSIngressPoint("ISSUE_CENTER", 11, 11, false);
    public static final SDSIngressPoint AMXL_SERVICES_CALL_SUPPORT = new SDSIngressPoint("AMXL_SERVICES_CALL_SUPPORT", 14, 18, false, 2, null);
    public static final SDSIngressPoint NFC_LATE_CHECKIN_CALL_SUPPORT = new SDSIngressPoint("NFC_LATE_CHECKIN_CALL_SUPPORT", 16, 20, false, 2, null);
    public static final SDSIngressPoint DISCHARGE_HELP_DRIVER_SUPPORT = new SDSIngressPoint("DISCHARGE_HELP_DRIVER_SUPPORT", 17, 21, false, 2, null);
    public static final SDSIngressPoint AUTO_ASSIGN_WAIT_HELP_DRIVER_SUPPORT = new SDSIngressPoint("AUTO_ASSIGN_WAIT_HELP_DRIVER_SUPPORT", 18, 22, false, 2, null);
    public static final SDSIngressPoint FSM_PICKUP_HELP_DRIVER_SUPPORT = new SDSIngressPoint("FSM_PICKUP_HELP_DRIVER_SUPPORT", 19, 23, false, 2, null);
    public static final SDSIngressPoint DEEPLINK_EMAIL_AUTO_REPLY = new SDSIngressPoint("DEEPLINK_EMAIL_AUTO_REPLY", 20, 24, false, 2, null);
    public static final SDSIngressPoint DEEPLINK_STATION_QR_CODE = new SDSIngressPoint("DEEPLINK_STATION_QR_CODE", 21, 25, false, 2, null);
    public static final SDSIngressPoint DEEPLINK_WEB_SUPPORT_PAGE = new SDSIngressPoint("DEEPLINK_WEB_SUPPORT_PAGE", 22, 26, false, 2, null);
    public static final SDSIngressPoint DEFAULT_DRIVER_SUPPORT = new SDSIngressPoint("DEFAULT_DRIVER_SUPPORT", 24, 30, false, 2, null);

    private static final /* synthetic */ SDSIngressPoint[] $values() {
        return new SDSIngressPoint[]{UNKNOWN, HAMBURGER_MENU_DRIVER_SUPPORT, HAMBURGER_MENU_HELP, HAMBURGER_MENU_HELP_CONTACT_US, TOOLBAR_HELP_OPTION_DRIVER_SUPPORT, HAMBURGER_MENU_FEEDBACK, EARNINGS_DETAILS_REPORT_A_PROBLEM, TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US, MESSAGE_CENTER_CHAT, UTR_CANCEL, RETURN_RESTRICTION, ISSUE_CENTER, OLSEN_POC, END_BLOCK_DRIVER_SUPPORT, AMXL_SERVICES_CALL_SUPPORT, CHECK_IN_HELP_DRIVER_SUPPORT, NFC_LATE_CHECKIN_CALL_SUPPORT, DISCHARGE_HELP_DRIVER_SUPPORT, AUTO_ASSIGN_WAIT_HELP_DRIVER_SUPPORT, FSM_PICKUP_HELP_DRIVER_SUPPORT, DEEPLINK_EMAIL_AUTO_REPLY, DEEPLINK_STATION_QR_CODE, DEEPLINK_WEB_SUPPORT_PAGE, ROBOT_DELIVERY_DRIVER_SUPPORT, DEFAULT_DRIVER_SUPPORT};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US = new SDSIngressPoint("TOOLBAR_HELP_OPTION_ONBOARDING_CONTACT_US", 7, 7, false, 2, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        RETURN_RESTRICTION = new SDSIngressPoint("RETURN_RESTRICTION", 10, 10, false, 2, defaultConstructorMarker2);
        int i2 = 13;
        OLSEN_POC = new SDSIngressPoint("OLSEN_POC", 12, i2, false, 2, null);
        END_BLOCK_DRIVER_SUPPORT = new SDSIngressPoint("END_BLOCK_DRIVER_SUPPORT", i2, 16, false, 2, defaultConstructorMarker2);
        CHECK_IN_HELP_DRIVER_SUPPORT = new SDSIngressPoint("CHECK_IN_HELP_DRIVER_SUPPORT", 15, 19, false, 2, defaultConstructorMarker);
        ROBOT_DELIVERY_DRIVER_SUPPORT = new SDSIngressPoint("ROBOT_DELIVERY_DRIVER_SUPPORT", 23, 28, false, 2, defaultConstructorMarker);
        SDSIngressPoint[] sDSIngressPointArr$values = $values();
        $VALUES = sDSIngressPointArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sDSIngressPointArr$values);
    }

    private SDSIngressPoint(String str, int i2, int i3, boolean z2) {
        super(str, i2);
        this.id = i3;
        this.isDslp = z2;
    }

    public /* synthetic */ SDSIngressPoint(String str, int i2, int i3, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, (i4 & 2) != 0 ? true : z2);
    }

    public static EnumEntries<SDSIngressPoint> getEntries() {
        return $ENTRIES;
    }

    public static SDSIngressPoint valueOf(String str) {
        return (SDSIngressPoint) Enum.valueOf(SDSIngressPoint.class, str);
    }

    public static SDSIngressPoint[] values() {
        return (SDSIngressPoint[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: isDslp, reason: from getter */
    public final boolean getIsDslp() {
        return this.isDslp;
    }
}
