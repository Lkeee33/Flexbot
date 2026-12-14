package com.amazon.rabbit.android.business.gating.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'REVAMP_M2_MAP_FILTER' uses external variables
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
/* JADX INFO: compiled from: ItineraryCommonWeblabs.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/weblab/ItineraryCommonWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "EXCLUDE_STATION_PICKUP_STOP", "REVAMP_M2_MAP_FILTER", "RECONCILE_CLEARED_STOPS", "REVAMP_M1_HIDE_SORT_ZONE_LABEL", "REVAMP_M3_DELIVEREASE_EXPANSION", "REVAMP_M4_BUILDING_NOTES_ACCESS_CODE", "DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL", "PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN", "ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S", "DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY", "RABBIT_BULK_DELIVERY_VISIBILITY", "PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS", "getDefaultTreatment", "getType", "getTag", "getName", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryCommonWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ItineraryCommonWeblabs[] $VALUES;
    public static final ItineraryCommonWeblabs DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL;
    public static final ItineraryCommonWeblabs DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY;
    public static final ItineraryCommonWeblabs EXCLUDE_STATION_PICKUP_STOP = new ItineraryCommonWeblabs("EXCLUDE_STATION_PICKUP_STOP", 0, "RABBIT_ANDROID_EXCLUDE_STATION_PICKUP_STOP_1459851", null, null, 6, null);
    public static final ItineraryCommonWeblabs PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN;
    public static final ItineraryCommonWeblabs PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS;
    public static final ItineraryCommonWeblabs RABBIT_BULK_DELIVERY_VISIBILITY;
    public static final ItineraryCommonWeblabs RECONCILE_CLEARED_STOPS;
    public static final ItineraryCommonWeblabs REVAMP_M1_HIDE_SORT_ZONE_LABEL;
    public static final ItineraryCommonWeblabs REVAMP_M2_MAP_FILTER;
    public static final ItineraryCommonWeblabs REVAMP_M3_DELIVEREASE_EXPANSION;
    public static final ItineraryCommonWeblabs REVAMP_M4_BUILDING_NOTES_ACCESS_CODE;
    public static final ItineraryCommonWeblabs ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ ItineraryCommonWeblabs[] $values() {
        return new ItineraryCommonWeblabs[]{EXCLUDE_STATION_PICKUP_STOP, REVAMP_M2_MAP_FILTER, RECONCILE_CLEARED_STOPS, REVAMP_M1_HIDE_SORT_ZONE_LABEL, REVAMP_M3_DELIVEREASE_EXPANSION, REVAMP_M4_BUILDING_NOTES_ACCESS_CODE, DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL, PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN, ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S, DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY, RABBIT_BULK_DELIVERY_VISIBILITY, PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        REVAMP_M2_MAP_FILTER = new ItineraryCommonWeblabs("REVAMP_M2_MAP_FILTER", 1, "RABBIT_ANDROID_REVAMP_M2_MAP_FILTER_1449654", objArr, null, 6, null);
        RECONCILE_CLEARED_STOPS = new ItineraryCommonWeblabs("RECONCILE_CLEARED_STOPS", 2, "RABBIT_ANDROID_RECONCILE_CLEARED_STOPS_1450420", 0 == true ? 1 : 0, null, 6, null);
        REVAMP_M1_HIDE_SORT_ZONE_LABEL = new ItineraryCommonWeblabs("REVAMP_M1_HIDE_SORT_ZONE_LABEL", 3, "RABBIT_ANDROID_REVAMP_M1_HIDE_SORT_ZONE_LABEL_1469458", 0 == true ? 1 : 0, null, 6, null);
        REVAMP_M3_DELIVEREASE_EXPANSION = new ItineraryCommonWeblabs("REVAMP_M3_DELIVEREASE_EXPANSION", 4, "RABBIT_ANDROID_REVAMP_M3_DELIVEREASE_EXPANSION_1452021", 0 == true ? 1 : 0, null, 6, null);
        REVAMP_M4_BUILDING_NOTES_ACCESS_CODE = new ItineraryCommonWeblabs("REVAMP_M4_BUILDING_NOTES_ACCESS_CODE", 5, "RABBIT_ANDROID_REVAMP_M4_BUILDING_NOTES_ACCESS_CODE_1452024", 0 == true ? 1 : 0, null, 6, null);
        DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL = new ItineraryCommonWeblabs("DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL", 6, "RABBIT_ANDROID_DISABLE_PLACE_ENRICHMENT_READ_LOCK_REMOVAL_1467626", 0 == true ? 1 : 0, null, 6, null);
        PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN = new ItineraryCommonWeblabs("PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN", 7, "RABBIT_ANDROID_PIONEER_ITINERARY_SUMMARY_LOCATIONS_BREAKDOWN_1427288", 0 == true ? 1 : 0, null, 6, null);
        ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S = new ItineraryCommonWeblabs("ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S", 8, "RABBIT_ANDROID_ROUTE_ASSIGNMENT_CLIENT_TIMEOUT_20S_1468367", 0 == true ? 1 : 0, null, 6, null);
        DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY = new ItineraryCommonWeblabs("DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY", 9, "RABBIT_ANDROID_DONT_USE_CREATE_SESSION_PARM_ON_REFRESH_ITINERARY_1428785", null, null, 6, null);
        RABBIT_BULK_DELIVERY_VISIBILITY = new ItineraryCommonWeblabs("RABBIT_BULK_DELIVERY_VISIBILITY", 10, "RABBIT_ANDROID_BULK_DELIVERY_VISIBILITY_1482467", 0 == true ? 1 : 0, null, 6, null);
        PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS = new ItineraryCommonWeblabs("PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS", 11, "RABBIT_ANDROID_PREVENT_RECORD_ITINERARY_ACTION_DATA_LOSS_1486382", 0 == true ? 1 : 0, null, 6, null);
        ItineraryCommonWeblabs[] itineraryCommonWeblabsArr$values = $values();
        $VALUES = itineraryCommonWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(itineraryCommonWeblabsArr$values);
    }

    private ItineraryCommonWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ ItineraryCommonWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<ItineraryCommonWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static ItineraryCommonWeblabs valueOf(String str) {
        return (ItineraryCommonWeblabs) Enum.valueOf(ItineraryCommonWeblabs.class, str);
    }

    public static ItineraryCommonWeblabs[] values() {
        return (ItineraryCommonWeblabs[]) $VALUES.clone();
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
