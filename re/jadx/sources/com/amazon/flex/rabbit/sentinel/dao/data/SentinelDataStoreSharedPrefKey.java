package com.amazon.flex.rabbit.sentinel.dao.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY' uses external variables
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
/* JADX INFO: compiled from: SentinelDataStoreSharedPrefKey.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/dao/data/SentinelDataStoreSharedPrefKey;", "", "keyName", "", "storageType", "Ljava/lang/Class;", "returnType", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V", "getKeyName", "()Ljava/lang/String;", "getStorageType", "()Ljava/lang/Class;", "getReturnType", "SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY", "SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelDataStoreSharedPrefKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SentinelDataStoreSharedPrefKey[] $VALUES;
    public static final SentinelDataStoreSharedPrefKey SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY;
    public static final SentinelDataStoreSharedPrefKey SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY;
    private final String keyName;
    private final Class<?> returnType;
    private final Class<?> storageType;

    private static final /* synthetic */ SentinelDataStoreSharedPrefKey[] $values() {
        return new SentinelDataStoreSharedPrefKey[]{SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY, SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY};
    }

    static {
        Class cls = Boolean.TYPE;
        SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY = new SentinelDataStoreSharedPrefKey("SHOULD_TAKE_SELFIE_FOR_HUB_DURING_CHECK_IN_KEY", 0, "shouldTakeSelfieForHubDuringCheckIn", String.class, cls);
        SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY = new SentinelDataStoreSharedPrefKey("SHOULD_TAKE_SELFIE_FOR_HUB_DURING_OOR_KEY", 1, "shouldTakeSelfieForHubDuringOOR", String.class, cls);
        SentinelDataStoreSharedPrefKey[] sentinelDataStoreSharedPrefKeyArr$values = $values();
        $VALUES = sentinelDataStoreSharedPrefKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sentinelDataStoreSharedPrefKeyArr$values);
    }

    private SentinelDataStoreSharedPrefKey(String str, int i2, String str2, Class cls, Class cls2) {
        super(str, i2);
        this.keyName = str2;
        this.storageType = cls;
        this.returnType = cls2;
    }

    public static EnumEntries<SentinelDataStoreSharedPrefKey> getEntries() {
        return $ENTRIES;
    }

    public static SentinelDataStoreSharedPrefKey valueOf(String str) {
        return (SentinelDataStoreSharedPrefKey) Enum.valueOf(SentinelDataStoreSharedPrefKey.class, str);
    }

    public static SentinelDataStoreSharedPrefKey[] values() {
        return (SentinelDataStoreSharedPrefKey[]) $VALUES.clone();
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public final Class<?> getReturnType() {
        return this.returnType;
    }

    public final Class<?> getStorageType() {
        return this.storageType;
    }
}
