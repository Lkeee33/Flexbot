package com.amazon.rabbit.android.business.maps;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RESTRICTED_CROSSING_CONTEXTUAL_CUES' uses external variables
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
/* JADX INFO: compiled from: MapsWeblabs.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/business/maps/MapsWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "CELL_BASED_MAPS", "RESTRICTED_CROSSING_CONTEXTUAL_CUES", "RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON", "MAPS_ANDROID_SYMBOL_ERROR_REPORT", "MAPS_ANDROID_ASYNC_RENDERER_CLEANUP", "TRIP_SAFETY_PILLS", "TRIP_SAFETY_REPORT_INCIDENT_PILL", "RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY", "GEOSTUDIO_INCIDENT_INGRESS", "USER_ML_DRIVING_CONFLATION_ANDROID", "RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION", "MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MapsWeblabs[] $VALUES;
    public static final MapsWeblabs CELL_BASED_MAPS = new MapsWeblabs("CELL_BASED_MAPS", 0, "RABBIT_ANDROID_CELL_BASED_MAPS_1248612", null, null, 6, null);
    public static final MapsWeblabs GEOSTUDIO_INCIDENT_INGRESS;
    public static final MapsWeblabs MAPS_ANDROID_ASYNC_RENDERER_CLEANUP;
    public static final MapsWeblabs MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT;
    public static final MapsWeblabs MAPS_ANDROID_SYMBOL_ERROR_REPORT;
    public static final MapsWeblabs RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON;
    public static final MapsWeblabs RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION;
    public static final MapsWeblabs RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY;
    public static final MapsWeblabs RESTRICTED_CROSSING_CONTEXTUAL_CUES;
    public static final MapsWeblabs TRIP_SAFETY_PILLS;
    public static final MapsWeblabs TRIP_SAFETY_REPORT_INCIDENT_PILL;
    public static final MapsWeblabs USER_ML_DRIVING_CONFLATION_ANDROID;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ MapsWeblabs[] $values() {
        return new MapsWeblabs[]{CELL_BASED_MAPS, RESTRICTED_CROSSING_CONTEXTUAL_CUES, RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON, MAPS_ANDROID_SYMBOL_ERROR_REPORT, MAPS_ANDROID_ASYNC_RENDERER_CLEANUP, TRIP_SAFETY_PILLS, TRIP_SAFETY_REPORT_INCIDENT_PILL, RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY, GEOSTUDIO_INCIDENT_INGRESS, USER_ML_DRIVING_CONFLATION_ANDROID, RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION, MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        RESTRICTED_CROSSING_CONTEXTUAL_CUES = new MapsWeblabs("RESTRICTED_CROSSING_CONTEXTUAL_CUES", 1, "RABBIT_ANDROID_RESTRICTED_CROSSINGS_1458576", objArr, null, 6, null);
        RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON = new MapsWeblabs("RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON", 2, "RABBIT_ANDROID_ALTERNATE_PRIMARY_PARKING_ICON_1461241", 0 == true ? 1 : 0, null, 6, null);
        MAPS_ANDROID_SYMBOL_ERROR_REPORT = new MapsWeblabs("MAPS_ANDROID_SYMBOL_ERROR_REPORT", 3, "MAPS_ANDROID_SYMBOL_ERROR_REPORT_1463867", 0 == true ? 1 : 0, null, 6, null);
        MAPS_ANDROID_ASYNC_RENDERER_CLEANUP = new MapsWeblabs("MAPS_ANDROID_ASYNC_RENDERER_CLEANUP", 4, "MAPS_ANDROID_ASYNC_RENDERER_CLEANUP_1461342", 0 == true ? 1 : 0, null, 6, null);
        TRIP_SAFETY_PILLS = new MapsWeblabs("TRIP_SAFETY_PILLS", 5, "RABBIT_ANDROID_TRIP_SAFETY_PILLS_1465720", 0 == true ? 1 : 0, null, 6, null);
        TRIP_SAFETY_REPORT_INCIDENT_PILL = new MapsWeblabs("TRIP_SAFETY_REPORT_INCIDENT_PILL", 6, "RABBIT_ANDROID_TRIP_SAFETY_INCIDENT_PILL_1465725", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY = new MapsWeblabs("RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY", 7, "RABBIT_ANDROID_NAVIGATION_DEST_PNF_RECOVERY_1466900", 0 == true ? 1 : 0, null, 6, null);
        GEOSTUDIO_INCIDENT_INGRESS = new MapsWeblabs("GEOSTUDIO_INCIDENT_INGRESS", 8, "RABBIT_ANDROID_GEOSTUDIO_INCIDENT_INGRESS_1465069", 0 == true ? 1 : 0, null, 6, null);
        USER_ML_DRIVING_CONFLATION_ANDROID = new MapsWeblabs("USER_ML_DRIVING_CONFLATION_ANDROID", 9, "USER_ML_DRIVING_CONFLATION_ANDROID_1468582", null, null, 6, null);
        RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION = new MapsWeblabs("RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION", 10, "RABBIT_ANDROID_ASYNC_NAV_NOTIFICATION_1468596", 0 == true ? 1 : 0, null, 6, null);
        MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT = new MapsWeblabs("MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT", 11, "MAPS_ANDROID_PARKING_MARKER_ROUTE_ALIGNMENT_1470309", 0 == true ? 1 : 0, null, 6, null);
        MapsWeblabs[] mapsWeblabsArr$values = $values();
        $VALUES = mapsWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mapsWeblabsArr$values);
    }

    private MapsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ MapsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<MapsWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static MapsWeblabs valueOf(String str) {
        return (MapsWeblabs) Enum.valueOf(MapsWeblabs.class, str);
    }

    public static MapsWeblabs[] values() {
        return (MapsWeblabs[]) $VALUES.clone();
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
