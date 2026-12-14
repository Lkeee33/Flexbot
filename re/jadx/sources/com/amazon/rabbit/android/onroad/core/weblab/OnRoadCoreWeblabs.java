package com.amazon.rabbit.android.onroad.core.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'QC_BACKEND_DRIVEN_VISIBILITY' uses external variables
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
/* JADX INFO: compiled from: OnRoadCoreWeblabs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/weblab/OnRoadCoreWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "DYNAMO_REDIRECT", "QC_BACKEND_DRIVEN_VISIBILITY", "DEFER_ITINERARY_TOGGLE_SETUP", "DEFER_NAVIGATION_EAGER_INFLATION", "DEFER_SCREEN_INFLATION", "DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION", "DISABLE_MAP_TEARDOWN_ANR_FIX", "INSTALLATION_LICENSED_LABEL", "BLOCK_COUNTER_MANUAL_GROUPING", "DISABLE_GROUP_STOP_METRICS", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnRoadCoreWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OnRoadCoreWeblabs[] $VALUES;
    public static final OnRoadCoreWeblabs BLOCK_COUNTER_MANUAL_GROUPING;
    public static final OnRoadCoreWeblabs DEFER_ITINERARY_TOGGLE_SETUP;
    public static final OnRoadCoreWeblabs DEFER_NAVIGATION_EAGER_INFLATION;
    public static final OnRoadCoreWeblabs DEFER_SCREEN_INFLATION;
    public static final OnRoadCoreWeblabs DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION;
    public static final OnRoadCoreWeblabs DISABLE_GROUP_STOP_METRICS;
    public static final OnRoadCoreWeblabs DISABLE_MAP_TEARDOWN_ANR_FIX;
    public static final OnRoadCoreWeblabs DYNAMO_REDIRECT = new OnRoadCoreWeblabs("DYNAMO_REDIRECT", 0, "RABBIT_ANDROID_DYNAMO_REDIRECT_1437640", null, null, 6, null);
    public static final OnRoadCoreWeblabs INSTALLATION_LICENSED_LABEL;
    public static final OnRoadCoreWeblabs QC_BACKEND_DRIVEN_VISIBILITY;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ OnRoadCoreWeblabs[] $values() {
        return new OnRoadCoreWeblabs[]{DYNAMO_REDIRECT, QC_BACKEND_DRIVEN_VISIBILITY, DEFER_ITINERARY_TOGGLE_SETUP, DEFER_NAVIGATION_EAGER_INFLATION, DEFER_SCREEN_INFLATION, DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION, DISABLE_MAP_TEARDOWN_ANR_FIX, INSTALLATION_LICENSED_LABEL, BLOCK_COUNTER_MANUAL_GROUPING, DISABLE_GROUP_STOP_METRICS};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        QC_BACKEND_DRIVEN_VISIBILITY = new OnRoadCoreWeblabs("QC_BACKEND_DRIVEN_VISIBILITY", 1, "RABBIT_ANDROID_QC_BACKEND_DRIVEN_VISIBILITY_1441090", objArr, null, 6, null);
        DEFER_ITINERARY_TOGGLE_SETUP = new OnRoadCoreWeblabs("DEFER_ITINERARY_TOGGLE_SETUP", 2, "RABBIT_ANDROID_DEFER_ITINERARY_TOGGLE_SETUP_1441901", 0 == true ? 1 : 0, null, 6, null);
        DEFER_NAVIGATION_EAGER_INFLATION = new OnRoadCoreWeblabs("DEFER_NAVIGATION_EAGER_INFLATION", 3, "RABBIT_ANDROID_DEFER_NAVIGATION_EAGER_INFLATION_1461896", 0 == true ? 1 : 0, null, 6, null);
        DEFER_SCREEN_INFLATION = new OnRoadCoreWeblabs("DEFER_SCREEN_INFLATION", 4, "RABBIT_ANDROID_DEFER_INFLATION_1484142", 0 == true ? 1 : 0, null, 6, null);
        DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION = new OnRoadCoreWeblabs("DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION", 5, "RABBIT_ANDROID_DISABLE_FULFILLMENT_STALE_COMPLETION_STATUS_NORMALIZATION_1441548", 0 == true ? 1 : 0, null, 6, null);
        DISABLE_MAP_TEARDOWN_ANR_FIX = new OnRoadCoreWeblabs("DISABLE_MAP_TEARDOWN_ANR_FIX", 6, "RABBIT_ANDROID_DISABLE_MAP_TEARDOWN_ANR_FIX_1467033", 0 == true ? 1 : 0, null, 6, null);
        INSTALLATION_LICENSED_LABEL = new OnRoadCoreWeblabs("INSTALLATION_LICENSED_LABEL", 7, "RABBIT_ANDROID_INSTALLATION_LICENSED_LABEL_1466522", 0 == true ? 1 : 0, null, 6, null);
        BLOCK_COUNTER_MANUAL_GROUPING = new OnRoadCoreWeblabs("BLOCK_COUNTER_MANUAL_GROUPING", 8, "RABBIT_ANDROID_BLOCK_COUNTER_MANUAL_GROUPING_1486445", 0 == true ? 1 : 0, null, 6, null);
        DISABLE_GROUP_STOP_METRICS = new OnRoadCoreWeblabs("DISABLE_GROUP_STOP_METRICS", 9, "RABBIT_ANDROID_DISABLE_GROUP_STOP_METRICS_1494485", null, null, 6, null);
        OnRoadCoreWeblabs[] onRoadCoreWeblabsArr$values = $values();
        $VALUES = onRoadCoreWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(onRoadCoreWeblabsArr$values);
    }

    private OnRoadCoreWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ OnRoadCoreWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<OnRoadCoreWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static OnRoadCoreWeblabs valueOf(String str) {
        return (OnRoadCoreWeblabs) Enum.valueOf(OnRoadCoreWeblabs.class, str);
    }

    public static OnRoadCoreWeblabs[] values() {
        return (OnRoadCoreWeblabs[]) $VALUES.clone();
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
