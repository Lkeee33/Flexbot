package com.amazon.flex.scheduling.network.service.headers;

import com.amazon.rabbit.android.guidance.MediaType;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DNS' uses external variables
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
/* JADX INFO: compiled from: UuidNamespace.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/network/service/headers/UuidNamespace;", "", "value", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;ILjava/util/UUID;)V", "getValue", "()Ljava/util/UUID;", "DNS", MediaType.URL, "OID", "X500", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UuidNamespace {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UuidNamespace[] $VALUES;
    public static final UuidNamespace DNS;
    public static final UuidNamespace OID;
    public static final UuidNamespace URL;
    public static final UuidNamespace X500;
    private final UUID value;

    private static final /* synthetic */ UuidNamespace[] $values() {
        return new UuidNamespace[]{DNS, URL, OID, X500};
    }

    static {
        UUID uuidFromString = UUID.fromString("6ba7b810-9dad-11d1-80b4-00c04fd430c8");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        DNS = new UuidNamespace("DNS", 0, uuidFromString);
        UUID uuidFromString2 = UUID.fromString("6ba7b811-9dad-11d1-80b4-00c04fd430c8");
        Intrinsics.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        URL = new UuidNamespace(MediaType.URL, 1, uuidFromString2);
        UUID uuidFromString3 = UUID.fromString("6ba7b812-9dad-11d1-80b4-00c04fd430c8");
        Intrinsics.checkNotNullExpressionValue(uuidFromString3, "fromString(...)");
        OID = new UuidNamespace("OID", 2, uuidFromString3);
        UUID uuidFromString4 = UUID.fromString("6ba7b814-9dad-11d1-80b4-00c04fd430c8");
        Intrinsics.checkNotNullExpressionValue(uuidFromString4, "fromString(...)");
        X500 = new UuidNamespace("X500", 3, uuidFromString4);
        UuidNamespace[] uuidNamespaceArr$values = $values();
        $VALUES = uuidNamespaceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(uuidNamespaceArr$values);
    }

    private UuidNamespace(String str, int i2, UUID uuid) {
        super(str, i2);
        this.value = uuid;
    }

    public static EnumEntries<UuidNamespace> getEntries() {
        return $ENTRIES;
    }

    public static UuidNamespace valueOf(String str) {
        return (UuidNamespace) Enum.valueOf(UuidNamespace.class, str);
    }

    public static UuidNamespace[] values() {
        return (UuidNamespace[]) $VALUES.clone();
    }

    public final UUID getValue() {
        return this.value;
    }
}
