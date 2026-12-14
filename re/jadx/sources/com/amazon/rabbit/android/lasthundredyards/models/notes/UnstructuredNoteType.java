package com.amazon.rabbit.android.lasthundredyards.models.notes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LOCATION_INFORMATION' uses external variables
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
/* JADX INFO: compiled from: StructuredNote.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/notes/UnstructuredNoteType;", "", "requiresTranslation", "", "<init>", "(Ljava/lang/String;IZ)V", "getRequiresTranslation", "()Z", "CUSTOMER_SUPPORT_NOTE", "ORDER_INSTRUCTIONS", "ADDRESS_INFORMATION", "ACCESSIBILITY_INSTRUCTIONS", "LOCATION_INFORMATION", "SHOPPING_INSTRUCTIONS", "PICKUP_INSTRUCTIONS", "IN_HOME_INSTRUCTIONS", "IN_GARAGE_INSTRUCTIONS", "DELIVERY_SERVICES", "DELIVER_TO", "IN_BOX_INSTRUCTIONS", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnstructuredNoteType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UnstructuredNoteType[] $VALUES;
    public static final UnstructuredNoteType IN_GARAGE_INSTRUCTIONS;
    public static final UnstructuredNoteType LOCATION_INFORMATION;
    public static final UnstructuredNoteType PICKUP_INSTRUCTIONS;
    private final boolean requiresTranslation;
    public static final UnstructuredNoteType CUSTOMER_SUPPORT_NOTE = new UnstructuredNoteType("CUSTOMER_SUPPORT_NOTE", 0, false, 1, null);
    public static final UnstructuredNoteType ORDER_INSTRUCTIONS = new UnstructuredNoteType("ORDER_INSTRUCTIONS", 1, false, 1, null);
    public static final UnstructuredNoteType ADDRESS_INFORMATION = new UnstructuredNoteType("ADDRESS_INFORMATION", 2, false, 1, null);
    public static final UnstructuredNoteType ACCESSIBILITY_INSTRUCTIONS = new UnstructuredNoteType("ACCESSIBILITY_INSTRUCTIONS", 3, false);
    public static final UnstructuredNoteType SHOPPING_INSTRUCTIONS = new UnstructuredNoteType("SHOPPING_INSTRUCTIONS", 5, false);
    public static final UnstructuredNoteType IN_HOME_INSTRUCTIONS = new UnstructuredNoteType("IN_HOME_INSTRUCTIONS", 7, false);
    public static final UnstructuredNoteType DELIVERY_SERVICES = new UnstructuredNoteType("DELIVERY_SERVICES", 9, false);
    public static final UnstructuredNoteType DELIVER_TO = new UnstructuredNoteType("DELIVER_TO", 10, false);
    public static final UnstructuredNoteType IN_BOX_INSTRUCTIONS = new UnstructuredNoteType("IN_BOX_INSTRUCTIONS", 11, false);

    private static final /* synthetic */ UnstructuredNoteType[] $values() {
        return new UnstructuredNoteType[]{CUSTOMER_SUPPORT_NOTE, ORDER_INSTRUCTIONS, ADDRESS_INFORMATION, ACCESSIBILITY_INSTRUCTIONS, LOCATION_INFORMATION, SHOPPING_INSTRUCTIONS, PICKUP_INSTRUCTIONS, IN_HOME_INSTRUCTIONS, IN_GARAGE_INSTRUCTIONS, DELIVERY_SERVICES, DELIVER_TO, IN_BOX_INSTRUCTIONS};
    }

    static {
        int i2 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        LOCATION_INFORMATION = new UnstructuredNoteType("LOCATION_INFORMATION", 4, z2, i2, defaultConstructorMarker);
        PICKUP_INSTRUCTIONS = new UnstructuredNoteType("PICKUP_INSTRUCTIONS", 6, z2, i2, defaultConstructorMarker);
        IN_GARAGE_INSTRUCTIONS = new UnstructuredNoteType("IN_GARAGE_INSTRUCTIONS", 8, z2, i2, defaultConstructorMarker);
        UnstructuredNoteType[] unstructuredNoteTypeArr$values = $values();
        $VALUES = unstructuredNoteTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(unstructuredNoteTypeArr$values);
    }

    private UnstructuredNoteType(String str, int i2, boolean z2) {
        super(str, i2);
        this.requiresTranslation = z2;
    }

    public /* synthetic */ UnstructuredNoteType(String str, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i3 & 1) != 0 ? true : z2);
    }

    public static EnumEntries<UnstructuredNoteType> getEntries() {
        return $ENTRIES;
    }

    public static UnstructuredNoteType valueOf(String str) {
        return (UnstructuredNoteType) Enum.valueOf(UnstructuredNoteType.class, str);
    }

    public static UnstructuredNoteType[] values() {
        return (UnstructuredNoteType[]) $VALUES.clone();
    }

    public final boolean getRequiresTranslation() {
        return this.requiresTranslation;
    }
}
