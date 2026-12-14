package com.amazon.rabbit.android.itinerary.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ITINERARY_RESILIENCY_DATA_SAFE_HANDLING' uses external variables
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
/* JADX INFO: compiled from: ItineraryWeblabs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/weblab/ItineraryWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "EWAY_BILL_SECURE_STORE_KILLSWITCH", "ITINERARY_RESILIENCY_DATA_SAFE_HANDLING", "ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING", "ITINERARY_RESILIENCY_LHY_FALLBACK", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ItineraryWeblabs[] $VALUES;
    public static final ItineraryWeblabs EWAY_BILL_SECURE_STORE_KILLSWITCH = new ItineraryWeblabs("EWAY_BILL_SECURE_STORE_KILLSWITCH", 0, "RABBIT_ANDROID_EWAY_SECURE_STORE_KILLSWITCH_1432400", null, null, 6, null);
    public static final ItineraryWeblabs ITINERARY_RESILIENCY_DATA_SAFE_HANDLING;
    public static final ItineraryWeblabs ITINERARY_RESILIENCY_LHY_FALLBACK;
    public static final ItineraryWeblabs ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ ItineraryWeblabs[] $values() {
        return new ItineraryWeblabs[]{EWAY_BILL_SECURE_STORE_KILLSWITCH, ITINERARY_RESILIENCY_DATA_SAFE_HANDLING, ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING, ITINERARY_RESILIENCY_LHY_FALLBACK};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        ITINERARY_RESILIENCY_DATA_SAFE_HANDLING = new ItineraryWeblabs("ITINERARY_RESILIENCY_DATA_SAFE_HANDLING", 1, "RABBIT_ANDROID_ITINERARY_RESILIENCY_PHASE2_DATA_SAFE_HANDLING_1444484", objArr, null, 6, null);
        ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING = new ItineraryWeblabs("ITINERARY_RESILIENCY_VALIDATION_ERROR_HANDLING", 2, "RABBIT_ANDROID_ITINERARY_RESILIENCY_PHASE2_VALIDATION_ERROR_HANDLING_1444488", 0 == true ? 1 : 0, null, 6, null);
        ITINERARY_RESILIENCY_LHY_FALLBACK = new ItineraryWeblabs("ITINERARY_RESILIENCY_LHY_FALLBACK", 3, "RABBIT_ANDROID_ITINERARY_RESILIENCY_PHASE2_LHY_FALLBACK_1444487", 0 == true ? 1 : 0, null, 6, null);
        ItineraryWeblabs[] itineraryWeblabsArr$values = $values();
        $VALUES = itineraryWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(itineraryWeblabsArr$values);
    }

    private ItineraryWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ ItineraryWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<ItineraryWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static ItineraryWeblabs valueOf(String str) {
        return (ItineraryWeblabs) Enum.valueOf(ItineraryWeblabs.class, str);
    }

    public static ItineraryWeblabs[] values() {
        return (ItineraryWeblabs[]) $VALUES.clone();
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
