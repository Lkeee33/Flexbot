package com.amazon.rabbit.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AWF_CONFIG_FETCH_DEFAULT_RECOVERY' uses external variables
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
/* JADX INFO: compiled from: UTRGatingWeblabs.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010+\u001a\u00020\u0004H\u0016J\b\u0010,\u001a\u00020\u0007H\u0016J\b\u0010-\u001a\u00020\u0004H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/weblab/UTRGatingWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "ARRIVAL_QR_SCAN_UPDATE_FOR_TEZ", "AWF_CONFIG_FETCH_DEFAULT_RECOVERY", "AWF_DP_KILLSWITCH", "BLOCK_LATE_QR_QC", "MODIFY_CSP_RESERVATION_DISPLAY_TIME", "NFC_CHECK_IN_VALIDATION", "RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN", "RABBIT_ANDROID_LSE_MODE", "RABBIT_ANDROID_PEGASUS_SDS_MIGRATION", "RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE", "RABBIT_AOS_BLOCK_PLUS", "RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS", "RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP", "RABBIT_AOS_CLEARDECK_ENHANCEMENTS", "RABBIT_AOS_CONFIGURABLE_RTS_WINDOWS", "RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS", "RABBIT_AOS_ENABLE_TEZ", "RABBIT_AOS_HOMESCREEN_ANR_FIXES", "RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES", "RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE", "RABBIT_AOS_MULTI_CYCLE_PICKUP", "RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS", "RABBIT_AOS_QC_ADDRESS_PREVIEW", "RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH", "RABBIT_AOS_QC_PICKUP_FIXES", "RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT", "RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION", "RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION", "RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING", "RABBIT_AOS_SCHEDULE_CRASH_FIX", "RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE", "RABBIT_AOS_TEZ_ENHANCEMENTS", "RABBIT_AOS_WORK_OFFER_METRICS_RECORDING", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UTRGatingWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UTRGatingWeblabs[] $VALUES;
    public static final UTRGatingWeblabs ARRIVAL_QR_SCAN_UPDATE_FOR_TEZ = new UTRGatingWeblabs("ARRIVAL_QR_SCAN_UPDATE_FOR_TEZ", 0, "ARRIVAL_QR_SCAN_UPDATE_FOR_TEZ_1296120", null, null, 6, null);
    public static final UTRGatingWeblabs AWF_CONFIG_FETCH_DEFAULT_RECOVERY;
    public static final UTRGatingWeblabs AWF_DP_KILLSWITCH;
    public static final UTRGatingWeblabs BLOCK_LATE_QR_QC;
    public static final UTRGatingWeblabs MODIFY_CSP_RESERVATION_DISPLAY_TIME;
    public static final UTRGatingWeblabs NFC_CHECK_IN_VALIDATION;
    public static final UTRGatingWeblabs RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN;
    public static final UTRGatingWeblabs RABBIT_ANDROID_LSE_MODE;
    public static final UTRGatingWeblabs RABBIT_ANDROID_PEGASUS_SDS_MIGRATION;
    public static final UTRGatingWeblabs RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE;
    public static final UTRGatingWeblabs RABBIT_AOS_BLOCK_PLUS;
    public static final UTRGatingWeblabs RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS;
    public static final UTRGatingWeblabs RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP;
    public static final UTRGatingWeblabs RABBIT_AOS_CLEARDECK_ENHANCEMENTS;
    public static final UTRGatingWeblabs RABBIT_AOS_CONFIGURABLE_RTS_WINDOWS;
    public static final UTRGatingWeblabs RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS;
    public static final UTRGatingWeblabs RABBIT_AOS_ENABLE_TEZ;
    public static final UTRGatingWeblabs RABBIT_AOS_HOMESCREEN_ANR_FIXES;
    public static final UTRGatingWeblabs RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES;
    public static final UTRGatingWeblabs RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE;
    public static final UTRGatingWeblabs RABBIT_AOS_MULTI_CYCLE_PICKUP;
    public static final UTRGatingWeblabs RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS;
    public static final UTRGatingWeblabs RABBIT_AOS_QC_ADDRESS_PREVIEW;
    public static final UTRGatingWeblabs RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH;
    public static final UTRGatingWeblabs RABBIT_AOS_QC_PICKUP_FIXES;
    public static final UTRGatingWeblabs RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT;
    public static final UTRGatingWeblabs RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION;
    public static final UTRGatingWeblabs RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION;
    public static final UTRGatingWeblabs RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING;
    public static final UTRGatingWeblabs RABBIT_AOS_SCHEDULE_CRASH_FIX;
    public static final UTRGatingWeblabs RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE;
    public static final UTRGatingWeblabs RABBIT_AOS_TEZ_ENHANCEMENTS;
    public static final UTRGatingWeblabs RABBIT_AOS_WORK_OFFER_METRICS_RECORDING;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ UTRGatingWeblabs[] $values() {
        return new UTRGatingWeblabs[]{ARRIVAL_QR_SCAN_UPDATE_FOR_TEZ, AWF_CONFIG_FETCH_DEFAULT_RECOVERY, AWF_DP_KILLSWITCH, BLOCK_LATE_QR_QC, MODIFY_CSP_RESERVATION_DISPLAY_TIME, NFC_CHECK_IN_VALIDATION, RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN, RABBIT_ANDROID_LSE_MODE, RABBIT_ANDROID_PEGASUS_SDS_MIGRATION, RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE, RABBIT_AOS_BLOCK_PLUS, RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS, RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP, RABBIT_AOS_CLEARDECK_ENHANCEMENTS, RABBIT_AOS_CONFIGURABLE_RTS_WINDOWS, RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS, RABBIT_AOS_ENABLE_TEZ, RABBIT_AOS_HOMESCREEN_ANR_FIXES, RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES, RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE, RABBIT_AOS_MULTI_CYCLE_PICKUP, RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS, RABBIT_AOS_QC_ADDRESS_PREVIEW, RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH, RABBIT_AOS_QC_PICKUP_FIXES, RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT, RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION, RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION, RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING, RABBIT_AOS_SCHEDULE_CRASH_FIX, RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE, RABBIT_AOS_TEZ_ENHANCEMENTS, RABBIT_AOS_WORK_OFFER_METRICS_RECORDING};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        AWF_CONFIG_FETCH_DEFAULT_RECOVERY = new UTRGatingWeblabs("AWF_CONFIG_FETCH_DEFAULT_RECOVERY", 1, "RABBIT_AOS_1464599", objArr, null, 6, null);
        AWF_DP_KILLSWITCH = new UTRGatingWeblabs("AWF_DP_KILLSWITCH", 2, "RABBIT_AOS_AWF_DP_KILLSWITCH_1477776", 0 == true ? 1 : 0, null, 6, null);
        BLOCK_LATE_QR_QC = new UTRGatingWeblabs("BLOCK_LATE_QR_QC", 3, "RABBIT_AOS_BLOCK_LATE_QR_QC_1385327", 0 == true ? 1 : 0, null, 6, null);
        MODIFY_CSP_RESERVATION_DISPLAY_TIME = new UTRGatingWeblabs("MODIFY_CSP_RESERVATION_DISPLAY_TIME", 4, "RABBIT_AOS_MODIFY_RESERVATION_DISPLAY_TIME_1312817", 0 == true ? 1 : 0, null, 6, null);
        NFC_CHECK_IN_VALIDATION = new UTRGatingWeblabs("NFC_CHECK_IN_VALIDATION", 5, "RABBIT_AOS_NFC_CHECK_IN_VALIDATION_1179137", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN = new UTRGatingWeblabs("RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN", 6, "RABBIT_ANDROID_AMZL_MMLC_MULTI_TURN_1448611", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_LSE_MODE = new UTRGatingWeblabs("RABBIT_ANDROID_LSE_MODE", 7, "RABBIT_ANDROID_LSE_MODE_1323964", 0 == true ? 1 : 0, null, 6, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        RABBIT_ANDROID_PEGASUS_SDS_MIGRATION = new UTRGatingWeblabs("RABBIT_ANDROID_PEGASUS_SDS_MIGRATION", 8, "RABBIT_ANDROID_PEGASUS_SDS_MIGRATION_1425857", 0 == true ? 1 : 0, null, 6, defaultConstructorMarker);
        RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE = new UTRGatingWeblabs("RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE", 9, "RABBIT_AOS_ALLOW_ARRIVAL_QR_AND_PICKUP_BY_ROUTE_1295229", null, null, 6, null);
        RABBIT_AOS_BLOCK_PLUS = new UTRGatingWeblabs("RABBIT_AOS_BLOCK_PLUS", 10, "RABBIT_AOS_BLOCK_PLUS_1022013", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS = new UTRGatingWeblabs("RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS", 11, "RABBIT_AOS_BUSINESS_TYPE_UTX_ENHANCEMENTS_1373413", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP = new UTRGatingWeblabs("RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP", 12, "RABBIT_AOS_CHECKIN_REQUISITES_FOR_DSP_1470195", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_CLEARDECK_ENHANCEMENTS = new UTRGatingWeblabs("RABBIT_AOS_CLEARDECK_ENHANCEMENTS", 13, "RABBIT_AOS_CLEARDECK_RETURNS_ENHANCEMENTS_1373208", 0 == true ? 1 : 0, null, 6, null);
        Object[] objArr2 = 0 == true ? 1 : 0;
        RABBIT_AOS_CONFIGURABLE_RTS_WINDOWS = new UTRGatingWeblabs("RABBIT_AOS_CONFIGURABLE_RTS_WINDOWS", 14, "RABBIT_AOS_CONFIGURATBLE_RTS_WINDOWS_1428171", 0 == true ? 1 : 0, null, 6, objArr2);
        Object[] objArr3 = 0 == true ? 1 : 0;
        RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS = new UTRGatingWeblabs("RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS", 15, "RABBIT_AOS_DO_NOT_CREATE_MAGIC_STOP_WITH_EMPTY_STOPS_772088", 0 == true ? 1 : 0, null, 6, objArr3);
        RABBIT_AOS_ENABLE_TEZ = new UTRGatingWeblabs("RABBIT_AOS_ENABLE_TEZ", 16, "RABBIT_AOS_ENABLE_TEZ_1238624", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_HOMESCREEN_ANR_FIXES = new UTRGatingWeblabs("RABBIT_AOS_HOMESCREEN_ANR_FIXES", 17, "RABBIT_AOS_HOMESCREEN_ANR_FIXES_1391161", 0 == true ? 1 : 0, null, 6, defaultConstructorMarker);
        RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES = new UTRGatingWeblabs("RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES", 18, "RABBIT_AOS_HOMESCREEN_HIDING_WORKED_SCHEDULES_1398223", null, null, 6, null);
        RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE = new UTRGatingWeblabs("RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE", 19, "RABBIT_AOS_LAUNCH_PICKUP_STATEMACHINE_944863", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_MULTI_CYCLE_PICKUP = new UTRGatingWeblabs("RABBIT_AOS_MULTI_CYCLE_PICKUP", 20, "RABBIT_AOS_MULTI_CYCLE_PICKUP_940568", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS = new UTRGatingWeblabs("RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS", 21, "RABBIT_AOS_PKG_OVERVIEW_ENHANCEMENTS_1321990", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_QC_ADDRESS_PREVIEW = new UTRGatingWeblabs("RABBIT_AOS_QC_ADDRESS_PREVIEW", 22, "RABBIT_AOS_QC_ADDRESS_PREVIEW_1371693", 0 == true ? 1 : 0, null, 6, null);
        Object[] objArr4 = 0 == true ? 1 : 0;
        RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH = new UTRGatingWeblabs("RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH", 23, "RABBIT_AOS_QC_FORCE_ITINERARY_REFRESH_1375744", 0 == true ? 1 : 0, null, 6, objArr4);
        Object[] objArr5 = 0 == true ? 1 : 0;
        RABBIT_AOS_QC_PICKUP_FIXES = new UTRGatingWeblabs("RABBIT_AOS_QC_PICKUP_FIXES", 24, "RABBIT_AOS_QC_PICKUP_FIXES_1386036", 0 == true ? 1 : 0, null, 6, objArr5);
        RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT = new UTRGatingWeblabs("RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT", 25, "RABBIT_AOS_QC_QUICK_DELIVERY_CALLOUT_1335161", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION = new UTRGatingWeblabs("RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION", 26, "RABBIT_AOS_QUICK_COMMERCE_SHORT_RESERVATION_1297501", 0 == true ? 1 : 0, null, 6, defaultConstructorMarker);
        RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION = new UTRGatingWeblabs("RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION", 27, "RABBIT_AOS_RECORD_ROUTE_END_NOTIFICATION_981960", null, null, 6, null);
        RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING = new UTRGatingWeblabs("RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING", 28, "RABBIT_AOS_ROUTE_ASSIGNMENT_GEOFENCE_TRACKING_1402521", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_SCHEDULE_CRASH_FIX = new UTRGatingWeblabs("RABBIT_AOS_SCHEDULE_CRASH_FIX", 29, "RABBIT_AOS_SCHEDULE_CRASH_FIX_1328735", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE = new UTRGatingWeblabs("RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE", 30, "RABBIT_AOS_TEZ_ENFORCE_OTR_UPDATE_1337756", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_TEZ_ENHANCEMENTS = new UTRGatingWeblabs("RABBIT_AOS_TEZ_ENHANCEMENTS", 31, "RABBIT_AOS_TEZ_ENHANCEMENTS_1321511", 0 == true ? 1 : 0, null, 6, null);
        Object[] objArr6 = 0 == true ? 1 : 0;
        RABBIT_AOS_WORK_OFFER_METRICS_RECORDING = new UTRGatingWeblabs("RABBIT_AOS_WORK_OFFER_METRICS_RECORDING", 32, "RABBIT_AOS_WORK_OFFER_METRICS_RECORDING_1494810", 0 == true ? 1 : 0, null, 6, objArr6);
        UTRGatingWeblabs[] uTRGatingWeblabsArr$values = $values();
        $VALUES = uTRGatingWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(uTRGatingWeblabsArr$values);
    }

    private UTRGatingWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ UTRGatingWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<UTRGatingWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static UTRGatingWeblabs valueOf(String str) {
        return (UTRGatingWeblabs) Enum.valueOf(UTRGatingWeblabs.class, str);
    }

    public static UTRGatingWeblabs[] values() {
        return (UTRGatingWeblabs[]) $VALUES.clone();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getDefaultTreatment() {
        return this.defaultTreatment;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.id;
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public String getTag() {
        return name();
    }

    @Override // com.amazon.rabbit.android.business.weblabs.WeblabId
    public WeblabClientType getType() {
        return this.type;
    }
}
