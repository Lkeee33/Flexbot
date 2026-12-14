package com.amazon.rabbit.breaks.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BREAKS_FORCED_BACKEND_SYNC_PER_STOP' uses external variables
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
/* JADX INFO: compiled from: BreaksWeblabs.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/breaks/weblab/BreaksWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "BREAKS_ENABLE_FIPS_ITINERARY_ENRICHMENT", "BREAKS_FORCED_BACKEND_SYNC_PER_STOP", "BUNNY_ENABLE_HEAT_BREAK_REMINDERS", "DISABLE_TBAR_BREAKS_REMINDER", "HEAT_BREAKS_REMINDER", "RABBIT_ANDROID_3P_PAYROLL_INTEGRATION", "RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER", "RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC", "RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER", "RABBIT_DSPWT_PERKS_BREAKS_BANNER", "TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP", "TAKE_BREAKS_ENFORCEMENT", "TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE", "TAKE_BREAKS_POI", "TAKE_BREAKS_PUNCHLESS_EXPERIENCE", "TAKE_BREAKS_REMINDER_EXPERIENCE", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BreaksWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BreaksWeblabs[] $VALUES;
    public static final BreaksWeblabs BREAKS_ENABLE_FIPS_ITINERARY_ENRICHMENT = new BreaksWeblabs("BREAKS_ENABLE_FIPS_ITINERARY_ENRICHMENT", 0, "BREAKS_ENABLE_FIPS_ITINERARY_ENRICHMENT_415203", null, null, 6, null);
    public static final BreaksWeblabs BREAKS_FORCED_BACKEND_SYNC_PER_STOP;
    public static final BreaksWeblabs BUNNY_ENABLE_HEAT_BREAK_REMINDERS;
    public static final BreaksWeblabs DISABLE_TBAR_BREAKS_REMINDER;
    public static final BreaksWeblabs HEAT_BREAKS_REMINDER;
    public static final BreaksWeblabs RABBIT_ANDROID_3P_PAYROLL_INTEGRATION;
    public static final BreaksWeblabs RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER;
    public static final BreaksWeblabs RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC;
    public static final BreaksWeblabs RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER;
    public static final BreaksWeblabs RABBIT_DSPWT_PERKS_BREAKS_BANNER;
    public static final BreaksWeblabs TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP;
    public static final BreaksWeblabs TAKE_BREAKS_ENFORCEMENT;
    public static final BreaksWeblabs TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE;
    public static final BreaksWeblabs TAKE_BREAKS_POI;
    public static final BreaksWeblabs TAKE_BREAKS_PUNCHLESS_EXPERIENCE;
    public static final BreaksWeblabs TAKE_BREAKS_REMINDER_EXPERIENCE;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ BreaksWeblabs[] $values() {
        return new BreaksWeblabs[]{BREAKS_ENABLE_FIPS_ITINERARY_ENRICHMENT, BREAKS_FORCED_BACKEND_SYNC_PER_STOP, BUNNY_ENABLE_HEAT_BREAK_REMINDERS, DISABLE_TBAR_BREAKS_REMINDER, HEAT_BREAKS_REMINDER, RABBIT_ANDROID_3P_PAYROLL_INTEGRATION, RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER, RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC, RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER, RABBIT_DSPWT_PERKS_BREAKS_BANNER, TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP, TAKE_BREAKS_ENFORCEMENT, TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE, TAKE_BREAKS_POI, TAKE_BREAKS_PUNCHLESS_EXPERIENCE, TAKE_BREAKS_REMINDER_EXPERIENCE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        BREAKS_FORCED_BACKEND_SYNC_PER_STOP = new BreaksWeblabs("BREAKS_FORCED_BACKEND_SYNC_PER_STOP", 1, "BREAKS_FORCED_BACKEND_SYNC_PER_STOP_737720", objArr, null, 6, null);
        BUNNY_ENABLE_HEAT_BREAK_REMINDERS = new BreaksWeblabs("BUNNY_ENABLE_HEAT_BREAK_REMINDERS", 2, "BUNNY_ENABLE_HEAT_BREAK_REMINDERS_980284", 0 == true ? 1 : 0, null, 6, null);
        DISABLE_TBAR_BREAKS_REMINDER = new BreaksWeblabs("DISABLE_TBAR_BREAKS_REMINDER", 3, "RABBIT_ANDROID_DISABLE_TBAR_BREAKS_REMINDER_897375", 0 == true ? 1 : 0, null, 6, null);
        HEAT_BREAKS_REMINDER = new BreaksWeblabs("HEAT_BREAKS_REMINDER", 4, "RABBIT_ANDROID_HEAT_BREAKS_REMINDERS_910919", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_3P_PAYROLL_INTEGRATION = new BreaksWeblabs("RABBIT_ANDROID_3P_PAYROLL_INTEGRATION", 5, "RABBIT_ANDROID_3P_PAYROLL_INTEGRATION_1439954", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER = new BreaksWeblabs("RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER", 6, "RABBIT_ANDROID_BREAKS_ENFORCED_AND_OPTIONAL_REMINDER_375281", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC = new BreaksWeblabs("RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC", 7, "RABBIT_ANDROID_BREAKS_FIPS_STUB_SYNC_476863", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER = new BreaksWeblabs("RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER", 8, "RABBIT_ANDROID_BREAKS_OPTIONAL_REMINDER_354796", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_DSPWT_PERKS_BREAKS_BANNER = new BreaksWeblabs("RABBIT_DSPWT_PERKS_BREAKS_BANNER", 9, "RABBIT_DSPWT_PERKS_BREAKS_BANNER_1466951", null, null, 6, null);
        TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP = new BreaksWeblabs("TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP", 10, "RABBIT_ANDROID_TAKE_BREAKS_CHECK_STARTED_BREAK_TIMESTAMP_298029", 0 == true ? 1 : 0, null, 6, null);
        TAKE_BREAKS_ENFORCEMENT = new BreaksWeblabs("TAKE_BREAKS_ENFORCEMENT", 11, "RABBIT_DA_TAKE_BREAKS_ENFORCEMENT_260649", 0 == true ? 1 : 0, null, 6, null);
        TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE = new BreaksWeblabs("TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE", 12, "RABBIT_DA_TAKE_BREAKS_FORCE_BREAK_PUNCH_ALWAYS_AVAILABLE_282645", 0 == true ? 1 : 0, null, 6, null);
        TAKE_BREAKS_POI = new BreaksWeblabs("TAKE_BREAKS_POI", 13, "RABBIT_DA_TAKE_BREAKS_POI_215591", 0 == true ? 1 : 0, null, 6, null);
        Object[] objArr2 = 0 == true ? 1 : 0;
        TAKE_BREAKS_PUNCHLESS_EXPERIENCE = new BreaksWeblabs("TAKE_BREAKS_PUNCHLESS_EXPERIENCE", 14, "RABBIT_DA_TAKE_BREAKS_PUNCHLESS_EXPERIENCE_234759", 0 == true ? 1 : 0, null, 6, objArr2);
        Object[] objArr3 = 0 == true ? 1 : 0;
        TAKE_BREAKS_REMINDER_EXPERIENCE = new BreaksWeblabs("TAKE_BREAKS_REMINDER_EXPERIENCE", 15, "RABBIT_DA_TAKE_BREAKS_REMINDER_EXPERIENCE_221511", 0 == true ? 1 : 0, null, 6, objArr3);
        BreaksWeblabs[] breaksWeblabsArr$values = $values();
        $VALUES = breaksWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(breaksWeblabsArr$values);
    }

    private BreaksWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ BreaksWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<BreaksWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static BreaksWeblabs valueOf(String str) {
        return (BreaksWeblabs) Enum.valueOf(BreaksWeblabs.class, str);
    }

    public static BreaksWeblabs[] values() {
        return (BreaksWeblabs[]) $VALUES.clone();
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
