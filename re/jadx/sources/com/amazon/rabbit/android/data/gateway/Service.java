package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.presentation.communication.InAppChatPushNotificationHandler;
import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegateImpl;
import com.amazon.rabbit.service.fips.FlexItineraryProviderExternalService;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OMW_DEVICE_COMMUNICATION_SERVICE' uses external variables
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
/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4¨\u00065"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/Service;", "", "acronym", "", "androidCoralCoralClientInterfaceType", "Ljava/lang/Class;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;)V", "getAcronym", "()Ljava/lang/String;", "getAndroidCoralCoralClientInterfaceType", "()Ljava/lang/Class;", "P2P_TRANSPORT_REQUEST_SERVICE", "TRANSPORTER_ATTRIBUTES_SERVICE", "GEO_TRACE_SERVICE", "TRANS_COMMUNICATION_SERVICE", "LMTC_SERVICE", "LMTC_WEBVIEW_SERVICE", "PROVIDER_CHAT_SERVICE", "OMW_DEVICE_COMMUNICATION_SERVICE", "P2P_TRANSPORT_REQUEST_ASSIGNMENT_SERVICE", "MOBILE_APP_DISTRIBUTION_SERVICE", "SECURE_PHOTO_STORAGE_SERVICE", "BUSEY_SERVICE", "FRAT_SERVICE", "TRANSPORTER_ACCOUNT_MANAGEMENT_SERVICE", "INVOICE_TRANSACTION_AGGREGATOR_SERVICE", "BELIZE_SERVICE", "OMW_SEQUENCE_SERVICE", "EXECUTION_EVENT_SERVICE", "TRANSPORTER_SESSION_MANAGEMENT_SERVICE", "ACCESS_GATEWAY_SERVICE", "FLEX_PORTAL_ONBOARDING_SERVICE", "RETAIL_WEBSITE_SERVICE", "DELIVERY_EXECUTION_GATEWAY", "FLEX_TELEPHONY_AUDITING_SERVICE", "RABBIT_INSTRUCTION_SERVICE", "RABBIT_MESSAGE_BROKER", "BOTTLE_REFUNDS_INITIATOR", "RABBIT_HUDDLE_SERVICE", "SAFETY_DVIC_SERVICE", "FIRM_PROJECT", "SAFETY_ENFORCEMENT_CONFIG_SERVICE", "PERPETUA_SAFETY_EVENTS_SERVICE", "RABBIT_CONFIGURATION_SERVICE", "CS_AUXILIUM_SERVICE", "ENFORCEMENT_AT_STOP_CONFIG_SERVICE", "ENFORCEMENT_AT_STOP_CONFIG_SERVICE_V2", "KEY_GATEWAY_SERVICE", "DSP_WORKFORCE_SERVICE", "PRIVACY_NOTICE", "CITIBOX_SERVICE", "PACKAGE_TELEPHONY_MANAGEMENT_SERVICE", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Service {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Service[] $VALUES;
    public static final Service BELIZE_SERVICE;
    public static final Service CS_AUXILIUM_SERVICE;
    public static final Service FLEX_TELEPHONY_AUDITING_SERVICE;
    public static final Service OMW_DEVICE_COMMUNICATION_SERVICE;
    public static final Service RABBIT_MESSAGE_BROKER;
    public static final Service RETAIL_WEBSITE_SERVICE;
    private final String acronym;
    private final Class<?> androidCoralCoralClientInterfaceType;
    public static final Service P2P_TRANSPORT_REQUEST_SERVICE = new Service("P2P_TRANSPORT_REQUEST_SERVICE", 0, "PTRS", null, 2, null);
    public static final Service TRANSPORTER_ATTRIBUTES_SERVICE = new Service("TRANSPORTER_ATTRIBUTES_SERVICE", 1, "TAS", null, 2, null);
    public static final Service GEO_TRACE_SERVICE = new Service("GEO_TRACE_SERVICE", 2, "GeoTraceService", null, 2, null);
    public static final Service TRANS_COMMUNICATION_SERVICE = new Service("TRANS_COMMUNICATION_SERVICE", 3, "TCS", null, 2, null);
    public static final Service LMTC_SERVICE = new Service("LMTC_SERVICE", 4, InAppChatPushNotificationHandler.CHAT_SERVICE_LMTC, null, 2, null);
    public static final Service LMTC_WEBVIEW_SERVICE = new Service("LMTC_WEBVIEW_SERVICE", 5, "LMTCWebview", null, 2, null);
    public static final Service PROVIDER_CHAT_SERVICE = new Service("PROVIDER_CHAT_SERVICE", 6, "PCS", null, 2, null);
    public static final Service P2P_TRANSPORT_REQUEST_ASSIGNMENT_SERVICE = new Service("P2P_TRANSPORT_REQUEST_ASSIGNMENT_SERVICE", 8, "PTRAS", null, 2, null);
    public static final Service MOBILE_APP_DISTRIBUTION_SERVICE = new Service("MOBILE_APP_DISTRIBUTION_SERVICE", 9, "MADS", null, 2, null);
    public static final Service SECURE_PHOTO_STORAGE_SERVICE = new Service("SECURE_PHOTO_STORAGE_SERVICE", 10, "SecurePhotoStorageService", null, 2, null);
    public static final Service BUSEY_SERVICE = new Service("BUSEY_SERVICE", 11, "BUSEY", null, 2, null);
    public static final Service FRAT_SERVICE = new Service("FRAT_SERVICE", 12, "FRAT", null, 2, null);
    public static final Service TRANSPORTER_ACCOUNT_MANAGEMENT_SERVICE = new Service("TRANSPORTER_ACCOUNT_MANAGEMENT_SERVICE", 13, "TAMS", null, 2, 0 == true ? 1 : 0);
    public static final Service INVOICE_TRANSACTION_AGGREGATOR_SERVICE = new Service("INVOICE_TRANSACTION_AGGREGATOR_SERVICE", 14, "ITAS", null, 2, null);
    public static final Service OMW_SEQUENCE_SERVICE = new Service("OMW_SEQUENCE_SERVICE", 16, "OSS", null, 2, null);
    public static final Service EXECUTION_EVENT_SERVICE = new Service("EXECUTION_EVENT_SERVICE", 17, OnRoadExtras.SOURCE_EES, null, 2, null);
    public static final Service TRANSPORTER_SESSION_MANAGEMENT_SERVICE = new Service("TRANSPORTER_SESSION_MANAGEMENT_SERVICE", 18, "TSMS", null, 2, null);
    public static final Service ACCESS_GATEWAY_SERVICE = new Service("ACCESS_GATEWAY_SERVICE", 19, "AGS", null, 2, null);
    public static final Service FLEX_PORTAL_ONBOARDING_SERVICE = new Service("FLEX_PORTAL_ONBOARDING_SERVICE", 20, "FPOS", null, 2, null);
    public static final Service DELIVERY_EXECUTION_GATEWAY = new Service("DELIVERY_EXECUTION_GATEWAY", 22, OnRoadExtras.SOURCE_FIPS, FlexItineraryProviderExternalService.class);
    public static final Service RABBIT_INSTRUCTION_SERVICE = new Service("RABBIT_INSTRUCTION_SERVICE", 24, "RISe", null, 2, null);
    public static final Service BOTTLE_REFUNDS_INITIATOR = new Service("BOTTLE_REFUNDS_INITIATOR", 26, "DepositsRefunds", null, 2, null);
    public static final Service RABBIT_HUDDLE_SERVICE = new Service("RABBIT_HUDDLE_SERVICE", 27, "Huddle", null, 2, null);
    public static final Service SAFETY_DVIC_SERVICE = new Service("SAFETY_DVIC_SERVICE", 28, "DVDS", null, 2, null);
    public static final Service FIRM_PROJECT = new Service("FIRM_PROJECT", 29, "FIRM", null, 2, null);
    public static final Service SAFETY_ENFORCEMENT_CONFIG_SERVICE = new Service("SAFETY_ENFORCEMENT_CONFIG_SERVICE", 30, "SECS", null, 2, null);
    public static final Service PERPETUA_SAFETY_EVENTS_SERVICE = new Service("PERPETUA_SAFETY_EVENTS_SERVICE", 31, "PSES", null, 2, 0 == true ? 1 : 0);
    public static final Service RABBIT_CONFIGURATION_SERVICE = new Service("RABBIT_CONFIGURATION_SERVICE", 32, "RFCS", null, 2, null);
    public static final Service ENFORCEMENT_AT_STOP_CONFIG_SERVICE = new Service("ENFORCEMENT_AT_STOP_CONFIG_SERVICE", 34, "EASCS", null, 2, null);
    public static final Service ENFORCEMENT_AT_STOP_CONFIG_SERVICE_V2 = new Service("ENFORCEMENT_AT_STOP_CONFIG_SERVICE_V2", 35, "EASCS_V2", null, 2, null);
    public static final Service KEY_GATEWAY_SERVICE = new Service("KEY_GATEWAY_SERVICE", 36, "KGS", null, 2, null);
    public static final Service DSP_WORKFORCE_SERVICE = new Service("DSP_WORKFORCE_SERVICE", 37, "DWS", null, 2, null);
    public static final Service PRIVACY_NOTICE = new Service("PRIVACY_NOTICE", 38, "PrivacyNotice", null, 2, null);
    public static final Service CITIBOX_SERVICE = new Service("CITIBOX_SERVICE", 39, "Citibox", null, 2, 0 == true ? 1 : 0);
    public static final Service PACKAGE_TELEPHONY_MANAGEMENT_SERVICE = new Service("PACKAGE_TELEPHONY_MANAGEMENT_SERVICE", 40, "PTMS", null, 2, null);

    private static final /* synthetic */ Service[] $values() {
        return new Service[]{P2P_TRANSPORT_REQUEST_SERVICE, TRANSPORTER_ATTRIBUTES_SERVICE, GEO_TRACE_SERVICE, TRANS_COMMUNICATION_SERVICE, LMTC_SERVICE, LMTC_WEBVIEW_SERVICE, PROVIDER_CHAT_SERVICE, OMW_DEVICE_COMMUNICATION_SERVICE, P2P_TRANSPORT_REQUEST_ASSIGNMENT_SERVICE, MOBILE_APP_DISTRIBUTION_SERVICE, SECURE_PHOTO_STORAGE_SERVICE, BUSEY_SERVICE, FRAT_SERVICE, TRANSPORTER_ACCOUNT_MANAGEMENT_SERVICE, INVOICE_TRANSACTION_AGGREGATOR_SERVICE, BELIZE_SERVICE, OMW_SEQUENCE_SERVICE, EXECUTION_EVENT_SERVICE, TRANSPORTER_SESSION_MANAGEMENT_SERVICE, ACCESS_GATEWAY_SERVICE, FLEX_PORTAL_ONBOARDING_SERVICE, RETAIL_WEBSITE_SERVICE, DELIVERY_EXECUTION_GATEWAY, FLEX_TELEPHONY_AUDITING_SERVICE, RABBIT_INSTRUCTION_SERVICE, RABBIT_MESSAGE_BROKER, BOTTLE_REFUNDS_INITIATOR, RABBIT_HUDDLE_SERVICE, SAFETY_DVIC_SERVICE, FIRM_PROJECT, SAFETY_ENFORCEMENT_CONFIG_SERVICE, PERPETUA_SAFETY_EVENTS_SERVICE, RABBIT_CONFIGURATION_SERVICE, CS_AUXILIUM_SERVICE, ENFORCEMENT_AT_STOP_CONFIG_SERVICE, ENFORCEMENT_AT_STOP_CONFIG_SERVICE_V2, KEY_GATEWAY_SERVICE, DSP_WORKFORCE_SERVICE, PRIVACY_NOTICE, CITIBOX_SERVICE, PACKAGE_TELEPHONY_MANAGEMENT_SERVICE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        OMW_DEVICE_COMMUNICATION_SERVICE = new Service("OMW_DEVICE_COMMUNICATION_SERVICE", 7, RouteAssignmentMetricsDelegateImpl.ODCS, null, 2, defaultConstructorMarker);
        BELIZE_SERVICE = new Service("BELIZE_SERVICE", 15, "BELIZE_SERVICE", null, 2, defaultConstructorMarker);
        int i2 = 2;
        Class cls = null;
        RETAIL_WEBSITE_SERVICE = new Service("RETAIL_WEBSITE_SERVICE", 21, "DOTCOM", cls, i2, 0 == true ? 1 : 0);
        FLEX_TELEPHONY_AUDITING_SERVICE = new Service("FLEX_TELEPHONY_AUDITING_SERVICE", 23, "FTAS", cls, i2, 0 == true ? 1 : 0);
        RABBIT_MESSAGE_BROKER = new Service("RABBIT_MESSAGE_BROKER", 25, "MessageBroker", null, 2, defaultConstructorMarker);
        CS_AUXILIUM_SERVICE = new Service("CS_AUXILIUM_SERVICE", 33, "SDS", null, 2, defaultConstructorMarker);
        Service[] serviceArr$values = $values();
        $VALUES = serviceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceArr$values);
    }

    private Service(String str, int i2, String str2, Class cls) {
        super(str, i2);
        this.acronym = str2;
        this.androidCoralCoralClientInterfaceType = cls;
    }

    public /* synthetic */ Service(String str, int i2, String str2, Class cls, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? null : cls);
    }

    public static EnumEntries<Service> getEntries() {
        return $ENTRIES;
    }

    public static Service valueOf(String str) {
        return (Service) Enum.valueOf(Service.class, str);
    }

    public static Service[] values() {
        return (Service[]) $VALUES.clone();
    }

    public final String getAcronym() {
        return this.acronym;
    }

    public final Class<?> getAndroidCoralCoralClientInterfaceType() {
        return this.androidCoralCoralClientInterfaceType;
    }
}
