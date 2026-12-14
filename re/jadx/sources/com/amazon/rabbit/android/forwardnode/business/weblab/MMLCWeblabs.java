package com.amazon.rabbit.android.forwardnode.business.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LOADING_GUIDANCE_OFF_ROUTE_METRIC' uses external variables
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
/* JADX INFO: compiled from: MMLCWeblabs.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/business/weblab/MMLCWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "WALKER_PICKUP_QR_VALIDATION_METRIC", "LOADING_GUIDANCE_OFF_ROUTE_METRIC", "CSPU_METHOD_TYPE_METRIC", "ROUTE_ALREADY_ASSIGNED_ALERT", "LOADING_SCREEN_WAIT_TIME_COPY", "MMLC_BACKEND_FAILURE_RESPONSE_METRIC", "getDefaultTreatment", "getType", "getTag", "getName", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MMLCWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MMLCWeblabs[] $VALUES;
    public static final MMLCWeblabs CSPU_METHOD_TYPE_METRIC;
    public static final MMLCWeblabs LOADING_GUIDANCE_OFF_ROUTE_METRIC;
    public static final MMLCWeblabs LOADING_SCREEN_WAIT_TIME_COPY;
    public static final MMLCWeblabs MMLC_BACKEND_FAILURE_RESPONSE_METRIC;
    public static final MMLCWeblabs ROUTE_ALREADY_ASSIGNED_ALERT;
    public static final MMLCWeblabs WALKER_PICKUP_QR_VALIDATION_METRIC = new MMLCWeblabs("WALKER_PICKUP_QR_VALIDATION_METRIC", 0, "WALKER_PICKUP_QR_VALIDATION_METRIC_1445905", null, null, 6, null);
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ MMLCWeblabs[] $values() {
        return new MMLCWeblabs[]{WALKER_PICKUP_QR_VALIDATION_METRIC, LOADING_GUIDANCE_OFF_ROUTE_METRIC, CSPU_METHOD_TYPE_METRIC, ROUTE_ALREADY_ASSIGNED_ALERT, LOADING_SCREEN_WAIT_TIME_COPY, MMLC_BACKEND_FAILURE_RESPONSE_METRIC};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        LOADING_GUIDANCE_OFF_ROUTE_METRIC = new MMLCWeblabs("LOADING_GUIDANCE_OFF_ROUTE_METRIC", 1, "RABBIT_ANDROID_MMLC_LOADING_GUIDANCE_OFF_ROUTE_METRIC_1466609", objArr, null, 6, null);
        CSPU_METHOD_TYPE_METRIC = new MMLCWeblabs("CSPU_METHOD_TYPE_METRIC", 2, "RABBIT_ANDROID_CSPU_METHOD_TYPE_METRIC_1484096", 0 == true ? 1 : 0, null, 6, null);
        ROUTE_ALREADY_ASSIGNED_ALERT = new MMLCWeblabs("ROUTE_ALREADY_ASSIGNED_ALERT", 3, "RABBIT_ANDROID_MMLC_ROUTE_ALREADY_ASSIGNED_ALERT_1469180", 0 == true ? 1 : 0, null, 6, null);
        LOADING_SCREEN_WAIT_TIME_COPY = new MMLCWeblabs("LOADING_SCREEN_WAIT_TIME_COPY", 4, "RABBIT_ANDROID_MMLC_LOADING_SCREEN_20SEC_STRING_1479054", 0 == true ? 1 : 0, null, 6, null);
        MMLC_BACKEND_FAILURE_RESPONSE_METRIC = new MMLCWeblabs("MMLC_BACKEND_FAILURE_RESPONSE_METRIC", 5, "RABBIT_ANDROID_MMLC_BACKEND_FAILURE_RESPONSE_METRIC_1484668", 0 == true ? 1 : 0, null, 6, null);
        MMLCWeblabs[] mMLCWeblabsArr$values = $values();
        $VALUES = mMLCWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mMLCWeblabsArr$values);
    }

    private MMLCWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ MMLCWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<MMLCWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static MMLCWeblabs valueOf(String str) {
        return (MMLCWeblabs) Enum.valueOf(MMLCWeblabs.class, str);
    }

    public static MMLCWeblabs[] values() {
        return (MMLCWeblabs[]) $VALUES.clone();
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
