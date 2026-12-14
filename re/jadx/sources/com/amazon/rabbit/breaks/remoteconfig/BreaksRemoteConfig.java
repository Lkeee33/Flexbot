package com.amazon.rabbit.breaks.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES' uses external variables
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
/* JADX INFO: compiled from: BreaksRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/breaks/remoteconfig/BreaksRemoteConfig;", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "", "configName", "", "valueType", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;", "recordMetric", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigValueType;Z)V", "THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID", "THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES", "THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES", "getName", "getValueType", "getRecordMetric", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BreaksRemoteConfig implements RemoteConfigId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BreaksRemoteConfig[] $VALUES;
    public static final BreaksRemoteConfig THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES;
    public static final BreaksRemoteConfig THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID = new BreaksRemoteConfig("THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID", 0, "THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID", null, false, 6, null);
    public static final BreaksRemoteConfig THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES;
    private final String configName;
    private final boolean recordMetric;
    private final RemoteConfigValueType valueType;

    private static final /* synthetic */ BreaksRemoteConfig[] $values() {
        return new BreaksRemoteConfig[]{THIRD_PARTY_PAYROLL_INTEGRATION_ANDROID, THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES, THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES};
    }

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.DOUBLE;
        THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES = new BreaksRemoteConfig("THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES", 1, "THIRD_PARTY_PAYROLL_ALERT_SUPPRESSION_MINUTES", remoteConfigValueType, false, 4, null);
        THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES = new BreaksRemoteConfig("THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES", 2, "THIRD_PARTY_PAYROLL_REFRESH_GUARD_MINUTES", remoteConfigValueType, false, 4, null);
        BreaksRemoteConfig[] breaksRemoteConfigArr$values = $values();
        $VALUES = breaksRemoteConfigArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(breaksRemoteConfigArr$values);
    }

    private BreaksRemoteConfig(String str, int i2, String str2, RemoteConfigValueType remoteConfigValueType, boolean z2) {
        super(str, i2);
        this.configName = str2;
        this.valueType = remoteConfigValueType;
        this.recordMetric = z2;
    }

    public /* synthetic */ BreaksRemoteConfig(String str, int i2, String str2, RemoteConfigValueType remoteConfigValueType, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? RemoteConfigValueType.BOOLEAN : remoteConfigValueType, (i3 & 4) != 0 ? false : z2);
    }

    public static EnumEntries<BreaksRemoteConfig> getEntries() {
        return $ENTRIES;
    }

    public static BreaksRemoteConfig valueOf(String str) {
        return (BreaksRemoteConfig) Enum.valueOf(BreaksRemoteConfig.class, str);
    }

    public static BreaksRemoteConfig[] values() {
        return (BreaksRemoteConfig[]) $VALUES.clone();
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getId() {
        return this.configName;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    public boolean getRecordMetric() {
        return this.recordMetric;
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId
    public RemoteConfigValueType getValueType() {
        return this.valueType;
    }
}
