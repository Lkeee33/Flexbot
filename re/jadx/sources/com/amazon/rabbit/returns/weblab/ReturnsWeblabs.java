package com.amazon.rabbit.returns.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES' uses external variables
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
/* JADX INFO: compiled from: ReturnsWeblabs.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\n\u0010\u001b\u001a\u00020\u0004H\u0096\u0080\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/returns/weblab/ReturnsWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "RABBIT_AOS_SELF_SERVICE_CRETURNS", "RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES", "RABBIT_AOS_SSR_CRET_ELIGIBILITY", "RABBIT_LIGHTHOUSE_RAFIKI_RETURNS", "RABBIT_HOMECOMING_RAFIKI_RETURNS", "RABBIT_AOS_END_WORK_HELP_MENU_OPTION", "RABBIT_AOS_DELTAV_NEWSFEED", "RABBIT_ZAZU_RETURNS", "RABBIT_AOS_RETURNS_LOG_BEACON_EVENT", "FILTERED_MAGIC_STOP_CREATION", "RABBIT_AOS_DELTAV_FIXES", "RABBIT_AOS_DELTAV_ANR_FIXES", "RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION", "getDefaultTreatment", "getType", "getTag", "getName", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnsWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReturnsWeblabs[] $VALUES;
    public static final ReturnsWeblabs FILTERED_MAGIC_STOP_CREATION;
    public static final ReturnsWeblabs RABBIT_AOS_DELTAV_ANR_FIXES;
    public static final ReturnsWeblabs RABBIT_AOS_DELTAV_FIXES;
    public static final ReturnsWeblabs RABBIT_AOS_DELTAV_NEWSFEED;
    public static final ReturnsWeblabs RABBIT_AOS_END_WORK_HELP_MENU_OPTION;
    public static final ReturnsWeblabs RABBIT_AOS_RETURNS_LOG_BEACON_EVENT;
    public static final ReturnsWeblabs RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION;
    public static final ReturnsWeblabs RABBIT_AOS_SELF_SERVICE_CRETURNS = new ReturnsWeblabs("RABBIT_AOS_SELF_SERVICE_CRETURNS", 0, "RABBIT_AOS_SELF_SERVICE_CRETURNS_698921", null, null, 6, null);
    public static final ReturnsWeblabs RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES;
    public static final ReturnsWeblabs RABBIT_AOS_SSR_CRET_ELIGIBILITY;
    public static final ReturnsWeblabs RABBIT_HOMECOMING_RAFIKI_RETURNS;
    public static final ReturnsWeblabs RABBIT_LIGHTHOUSE_RAFIKI_RETURNS;
    public static final ReturnsWeblabs RABBIT_ZAZU_RETURNS;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ ReturnsWeblabs[] $values() {
        return new ReturnsWeblabs[]{RABBIT_AOS_SELF_SERVICE_CRETURNS, RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES, RABBIT_AOS_SSR_CRET_ELIGIBILITY, RABBIT_LIGHTHOUSE_RAFIKI_RETURNS, RABBIT_HOMECOMING_RAFIKI_RETURNS, RABBIT_AOS_END_WORK_HELP_MENU_OPTION, RABBIT_AOS_DELTAV_NEWSFEED, RABBIT_ZAZU_RETURNS, RABBIT_AOS_RETURNS_LOG_BEACON_EVENT, FILTERED_MAGIC_STOP_CREATION, RABBIT_AOS_DELTAV_FIXES, RABBIT_AOS_DELTAV_ANR_FIXES, RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES = new ReturnsWeblabs("RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES", 1, "RABBIT_AOS_SELF_SERVICE_CRETURNS_UPDATE_REASON_CODES_866933", objArr, null, 6, null);
        RABBIT_AOS_SSR_CRET_ELIGIBILITY = new ReturnsWeblabs("RABBIT_AOS_SSR_CRET_ELIGIBILITY", 2, "RABBIT_AOS_SSR_CRET_ELIGIBILITY_1421856", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_LIGHTHOUSE_RAFIKI_RETURNS = new ReturnsWeblabs("RABBIT_LIGHTHOUSE_RAFIKI_RETURNS", 3, "RABBIT_LIGHTHOUSE_RAFIKI_RETURNS_423655", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_HOMECOMING_RAFIKI_RETURNS = new ReturnsWeblabs("RABBIT_HOMECOMING_RAFIKI_RETURNS", 4, "RABBIT_HOMECOMING_RAFIKI_RETURNS_423654", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_END_WORK_HELP_MENU_OPTION = new ReturnsWeblabs("RABBIT_AOS_END_WORK_HELP_MENU_OPTION", 5, "RABBIT_AOS_END_WORK_HELP_MENU_OPTION_1000805", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_DELTAV_NEWSFEED = new ReturnsWeblabs("RABBIT_AOS_DELTAV_NEWSFEED", 6, "RABBIT_AOS_DELTAV_NEWSFEED_1190783", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_ZAZU_RETURNS = new ReturnsWeblabs("RABBIT_ZAZU_RETURNS", 7, "RABBIT_AOS_ZAZU_RETURNS_459921", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_RETURNS_LOG_BEACON_EVENT = new ReturnsWeblabs("RABBIT_AOS_RETURNS_LOG_BEACON_EVENT", 8, "RABBIT_AOS_RETURNS_LOG_BEACON_EVENT_695558", 0 == true ? 1 : 0, null, 6, null);
        FILTERED_MAGIC_STOP_CREATION = new ReturnsWeblabs("FILTERED_MAGIC_STOP_CREATION", 9, "RABBIT_AOS_FILTERED_MAGICSTOP_CREATION_721384", null, null, 6, null);
        RABBIT_AOS_DELTAV_FIXES = new ReturnsWeblabs("RABBIT_AOS_DELTAV_FIXES", 10, "RABBIT_AOS_DELTAV_FIXES_1087701", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_DELTAV_ANR_FIXES = new ReturnsWeblabs("RABBIT_AOS_DELTAV_ANR_FIXES", 11, "RABBIT_AOS_DELTAV_ANR_FIXES_1330195", 0 == true ? 1 : 0, null, 6, null);
        RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION = new ReturnsWeblabs("RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION", 12, "RABBIT_AOS_RRS_MESSAGEBUS_MIGRATION_1474827", 0 == true ? 1 : 0, null, 6, null);
        ReturnsWeblabs[] returnsWeblabsArr$values = $values();
        $VALUES = returnsWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(returnsWeblabsArr$values);
    }

    private ReturnsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ ReturnsWeblabs(String str, int i2, String str2, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? "C" : str3, (i3 & 4) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<ReturnsWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static ReturnsWeblabs valueOf(String str) {
        return (ReturnsWeblabs) Enum.valueOf(ReturnsWeblabs.class, str);
    }

    public static ReturnsWeblabs[] values() {
        return (ReturnsWeblabs[]) $VALUES.clone();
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

    @Override // java.lang.Enum
    public String toString() {
        return this.id;
    }
}
