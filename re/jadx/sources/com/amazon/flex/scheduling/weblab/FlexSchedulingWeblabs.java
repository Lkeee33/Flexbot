package com.amazon.flex.scheduling.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RABBIT_ANDROID_INCREMENTAL_OFFER' uses external variables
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
/* JADX INFO: compiled from: FlexSchedulingWeblabs.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u00112\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0011B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/weblab/FlexSchedulingWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "RABBIT_ANDROID_ATLAS_EXPERIENCE_GATE", "RABBIT_ANDROID_INCREMENTAL_OFFER", "SCHEDULING_NAVIGATION_SHELL", "getDefaultTreatment", "getType", "getTag", "getName", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlexSchedulingWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlexSchedulingWeblabs[] $VALUES;
    public static final FlexSchedulingWeblabs RABBIT_ANDROID_ATLAS_EXPERIENCE_GATE = new FlexSchedulingWeblabs("RABBIT_ANDROID_ATLAS_EXPERIENCE_GATE", 0, "RABBIT_ANDROID_ATLAS_EXPERIENCE_GATE_1445746", null, null, 6, null);
    public static final FlexSchedulingWeblabs RABBIT_ANDROID_INCREMENTAL_OFFER;
    public static final FlexSchedulingWeblabs SCHEDULING_NAVIGATION_SHELL;
    public static final String TREATMENT_CONTROL = "C";
    public static final String TREATMENT_FIFTH_VARIATION = "T5";
    public static final String TREATMENT_FIRST_VARIATION = "T1";
    public static final String TREATMENT_FOURTH_VARIATION = "T4";
    public static final String TREATMENT_SECOND_VARIATION = "T2";
    public static final String TREATMENT_THIRD_VARIATION = "T3";
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ FlexSchedulingWeblabs[] $values() {
        return new FlexSchedulingWeblabs[]{RABBIT_ANDROID_ATLAS_EXPERIENCE_GATE, RABBIT_ANDROID_INCREMENTAL_OFFER, SCHEDULING_NAVIGATION_SHELL};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        RABBIT_ANDROID_INCREMENTAL_OFFER = new FlexSchedulingWeblabs("RABBIT_ANDROID_INCREMENTAL_OFFER", 1, "RABBIT_ANDROID_INCREMENTAL_OFFER_1471692", objArr, null, 6, null);
        SCHEDULING_NAVIGATION_SHELL = new FlexSchedulingWeblabs("SCHEDULING_NAVIGATION_SHELL", 2, "RABBIT_ANDROID_SCHEDULING_DASHBOARD_1480003", 0 == true ? 1 : 0, null, 6, null);
        FlexSchedulingWeblabs[] flexSchedulingWeblabsArr$values = $values();
        $VALUES = flexSchedulingWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flexSchedulingWeblabsArr$values);
        INSTANCE = new Companion(null);
    }

    private FlexSchedulingWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ FlexSchedulingWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<FlexSchedulingWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static FlexSchedulingWeblabs valueOf(String str) {
        return (FlexSchedulingWeblabs) Enum.valueOf(FlexSchedulingWeblabs.class, str);
    }

    public static FlexSchedulingWeblabs[] values() {
        return (FlexSchedulingWeblabs[]) $VALUES.clone();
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
