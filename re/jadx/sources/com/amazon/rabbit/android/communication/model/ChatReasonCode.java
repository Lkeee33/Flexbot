package com.amazon.rabbit.android.communication.model;

import com.amazon.rabbit.android.communication.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CANT_FIND_ADDRESS' uses external variables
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
/* JADX INFO: compiled from: ChatReasonCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/ChatReasonCode;", "", "identifier", "", "message", "type", "Lcom/amazon/rabbit/android/communication/model/ChatReasonType;", "<init>", "(Ljava/lang/String;IIILcom/amazon/rabbit/android/communication/model/ChatReasonType;)V", "getIdentifier", "()I", "getMessage", "getType", "()Lcom/amazon/rabbit/android/communication/model/ChatReasonType;", "CANT_FIND_ADDRESS", "CANT_FIND_ADDRESS_1", "CANT_FIND_ADDRESS_2", "CANT_GET_ACCESS", "CANT_GET_ACCESS_1", "CANT_GET_ACCESS_2", "CANT_FIND_SAFE_LOCATION", "CANT_FIND_SAFE_LOCATION_1", "CANT_CONTACT_CUSTOMER", "NOTIFY_OF_ARRIVAL", "NOTIFY_OF_ARRIVAL_PICKUP", "NOTIFY_OF_ARRIVAL_SMILE_LIGHT", "NOTIFY_OF_ARRIVAL_SWA_PICKUP", "NOTIFY_OF_ARRIVAL_OTP", "OTHER", "MENA_CANT_FIND_LOCATION", "MENA_CANT_FIND_BUILDING_NAME", "MENA_CANT_FIND_UNIT_NUMBER", "MENA_NOTIFY_OF_ARRIVAL", "MENA_CANT_FIND_SAFE_LOCATION", "IN_CANT_GET_ACCESS", "IN_CANT_CONTACT_CUSTOMER", "BR_CANT_GET_ACCESS", "BR_CANT_FIND_SAFE_LOCATION", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChatReasonCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChatReasonCode[] $VALUES;
    public static final ChatReasonCode BR_CANT_FIND_SAFE_LOCATION;
    public static final ChatReasonCode BR_CANT_GET_ACCESS;
    public static final ChatReasonCode CANT_CONTACT_CUSTOMER;
    public static final ChatReasonCode CANT_FIND_ADDRESS;
    public static final ChatReasonCode CANT_FIND_ADDRESS_1;
    public static final ChatReasonCode CANT_FIND_ADDRESS_2;
    public static final ChatReasonCode CANT_FIND_SAFE_LOCATION;
    public static final ChatReasonCode CANT_FIND_SAFE_LOCATION_1;
    public static final ChatReasonCode CANT_GET_ACCESS;
    public static final ChatReasonCode CANT_GET_ACCESS_1;
    public static final ChatReasonCode CANT_GET_ACCESS_2;
    public static final ChatReasonCode IN_CANT_CONTACT_CUSTOMER;
    public static final ChatReasonCode IN_CANT_GET_ACCESS;
    public static final ChatReasonCode MENA_CANT_FIND_BUILDING_NAME;
    public static final ChatReasonCode MENA_CANT_FIND_LOCATION;
    public static final ChatReasonCode MENA_CANT_FIND_SAFE_LOCATION;
    public static final ChatReasonCode MENA_CANT_FIND_UNIT_NUMBER;
    public static final ChatReasonCode MENA_NOTIFY_OF_ARRIVAL;
    public static final ChatReasonCode NOTIFY_OF_ARRIVAL;
    public static final ChatReasonCode NOTIFY_OF_ARRIVAL_OTP;
    public static final ChatReasonCode NOTIFY_OF_ARRIVAL_PICKUP;
    public static final ChatReasonCode NOTIFY_OF_ARRIVAL_SMILE_LIGHT;
    public static final ChatReasonCode NOTIFY_OF_ARRIVAL_SWA_PICKUP;
    public static final ChatReasonCode OTHER;
    private final int identifier;
    private final int message;
    private final ChatReasonType type;

    private static final /* synthetic */ ChatReasonCode[] $values() {
        return new ChatReasonCode[]{CANT_FIND_ADDRESS, CANT_FIND_ADDRESS_1, CANT_FIND_ADDRESS_2, CANT_GET_ACCESS, CANT_GET_ACCESS_1, CANT_GET_ACCESS_2, CANT_FIND_SAFE_LOCATION, CANT_FIND_SAFE_LOCATION_1, CANT_CONTACT_CUSTOMER, NOTIFY_OF_ARRIVAL, NOTIFY_OF_ARRIVAL_PICKUP, NOTIFY_OF_ARRIVAL_SMILE_LIGHT, NOTIFY_OF_ARRIVAL_SWA_PICKUP, NOTIFY_OF_ARRIVAL_OTP, OTHER, MENA_CANT_FIND_LOCATION, MENA_CANT_FIND_BUILDING_NAME, MENA_CANT_FIND_UNIT_NUMBER, MENA_NOTIFY_OF_ARRIVAL, MENA_CANT_FIND_SAFE_LOCATION, IN_CANT_GET_ACCESS, IN_CANT_CONTACT_CUSTOMER, BR_CANT_GET_ACCESS, BR_CANT_FIND_SAFE_LOCATION};
    }

    static {
        int i2 = R.string.cant_find_address_identifier;
        int i3 = R.string.cant_find_address_message;
        ChatReasonType chatReasonType = ChatReasonType.CANT_FIND_ADDRESS;
        CANT_FIND_ADDRESS = new ChatReasonCode("CANT_FIND_ADDRESS", 0, i2, i3, chatReasonType);
        CANT_FIND_ADDRESS_1 = new ChatReasonCode("CANT_FIND_ADDRESS_1", 1, R.string.cant_find_address_identifier, R.string.cant_find_address_message_variant_1, chatReasonType);
        CANT_FIND_ADDRESS_2 = new ChatReasonCode("CANT_FIND_ADDRESS_2", 2, R.string.cant_find_address_identifier, R.string.cant_find_address_message_variant_2, chatReasonType);
        int i4 = R.string.cant_get_access_identifier;
        int i5 = R.string.cant_get_access_message;
        ChatReasonType chatReasonType2 = ChatReasonType.CANT_GET_ACCESS;
        CANT_GET_ACCESS = new ChatReasonCode("CANT_GET_ACCESS", 3, i4, i5, chatReasonType2);
        CANT_GET_ACCESS_1 = new ChatReasonCode("CANT_GET_ACCESS_1", 4, R.string.cant_get_access_identifier, R.string.cant_get_access_message_variant_1, chatReasonType2);
        CANT_GET_ACCESS_2 = new ChatReasonCode("CANT_GET_ACCESS_2", 5, R.string.cant_get_access_identifier, R.string.cant_get_access_message_variant_2, chatReasonType2);
        int i6 = R.string.cant_find_safe_location_identifier;
        int i7 = R.string.cant_find_safe_location_message;
        ChatReasonType chatReasonType3 = ChatReasonType.CANT_FIND_SAFE_LOCATION;
        CANT_FIND_SAFE_LOCATION = new ChatReasonCode("CANT_FIND_SAFE_LOCATION", 6, i6, i7, chatReasonType3);
        CANT_FIND_SAFE_LOCATION_1 = new ChatReasonCode("CANT_FIND_SAFE_LOCATION_1", 7, R.string.cant_find_safe_location_identifier, R.string.cant_find_safe_location_message_variant_1, chatReasonType3);
        CANT_CONTACT_CUSTOMER = new ChatReasonCode("CANT_CONTACT_CUSTOMER", 8, R.string.cant_contact_customer_identifier, R.string.cant_contact_customer_message, ChatReasonType.CANT_CONTACT_CUSTOMER);
        int i8 = R.string.notify_of_arrival_identifier;
        int i9 = R.string.notify_of_arrival_message;
        ChatReasonType chatReasonType4 = ChatReasonType.NOTIFY_OF_ARRIVAL;
        NOTIFY_OF_ARRIVAL = new ChatReasonCode("NOTIFY_OF_ARRIVAL", 9, i8, i9, chatReasonType4);
        NOTIFY_OF_ARRIVAL_PICKUP = new ChatReasonCode("NOTIFY_OF_ARRIVAL_PICKUP", 10, R.string.notify_of_arrival_identifier, R.string.notify_of_arrival_pickup_message, ChatReasonType.NOTIFY_OF_ARRIVAL_PICKUP);
        NOTIFY_OF_ARRIVAL_SMILE_LIGHT = new ChatReasonCode("NOTIFY_OF_ARRIVAL_SMILE_LIGHT", 11, R.string.notify_of_arrival_identifier, R.string.notify_of_arrival_message_smile_light, chatReasonType4);
        NOTIFY_OF_ARRIVAL_SWA_PICKUP = new ChatReasonCode("NOTIFY_OF_ARRIVAL_SWA_PICKUP", 12, R.string.notify_of_arrival_identifier, R.string.notify_of_arrival_swa_pickup_message, ChatReasonType.NOTIFY_OF_ARRIVAL_SWA_PICKUP);
        NOTIFY_OF_ARRIVAL_OTP = new ChatReasonCode("NOTIFY_OF_ARRIVAL_OTP", 13, R.string.notify_of_arrival_identifier, R.string.notify_of_arrival_otp_message, chatReasonType4);
        OTHER = new ChatReasonCode("OTHER", 14, R.string.other_message_identifier, R.string.other_method_text_hint, ChatReasonType.OTHER);
        MENA_CANT_FIND_LOCATION = new ChatReasonCode("MENA_CANT_FIND_LOCATION", 15, R.string.mena_cant_find_location_identifier, R.string.mena_cant_find_location_message, ChatReasonType.MENA_CANT_FIND_LOCATION);
        MENA_CANT_FIND_BUILDING_NAME = new ChatReasonCode("MENA_CANT_FIND_BUILDING_NAME", 16, R.string.mena_cant_find_building_name_identifier, R.string.mena_cant_find_building_name_message, ChatReasonType.MENA_CANT_FIND_BUILDING_NAME);
        MENA_CANT_FIND_UNIT_NUMBER = new ChatReasonCode("MENA_CANT_FIND_UNIT_NUMBER", 17, R.string.mena_cant_find_unit_number_identifier, R.string.mena_cant_find_unit_number_message, ChatReasonType.MENA_CANT_FIND_UNIT_NUMBER);
        MENA_NOTIFY_OF_ARRIVAL = new ChatReasonCode("MENA_NOTIFY_OF_ARRIVAL", 18, R.string.mena_notify_of_arrival_identifier, R.string.mena_notify_of_arrival_message, ChatReasonType.MENA_NOTIFY_OF_ARRIVAL);
        MENA_CANT_FIND_SAFE_LOCATION = new ChatReasonCode("MENA_CANT_FIND_SAFE_LOCATION", 19, R.string.mena_cant_find_safe_location_identifier, R.string.mena_cant_find_safe_location_message, ChatReasonType.MENA_CANT_FIND_SAFE_LOCATION);
        IN_CANT_GET_ACCESS = new ChatReasonCode("IN_CANT_GET_ACCESS", 20, R.string.cant_get_access_identifier, R.string.cant_get_access_message_variant_3, ChatReasonType.IN_CANT_GET_ACCESS);
        IN_CANT_CONTACT_CUSTOMER = new ChatReasonCode("IN_CANT_CONTACT_CUSTOMER", 21, R.string.cant_contact_customer_identifier, R.string.cant_contact_customer_message_variant_1, ChatReasonType.IN_CANT_CONTACT_CUSTOMER);
        BR_CANT_GET_ACCESS = new ChatReasonCode("BR_CANT_GET_ACCESS", 22, R.string.cant_get_access_identifier, R.string.cant_get_access_message_variant_3, ChatReasonType.BR_CANT_GET_ACCESS);
        BR_CANT_FIND_SAFE_LOCATION = new ChatReasonCode("BR_CANT_FIND_SAFE_LOCATION", 23, R.string.cant_find_safe_location_identifier, R.string.cant_find_safe_location_message_variant_1, ChatReasonType.BR_CANT_FIND_SAFE_LOCATION);
        ChatReasonCode[] chatReasonCodeArr$values = $values();
        $VALUES = chatReasonCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chatReasonCodeArr$values);
    }

    private ChatReasonCode(String str, int i2, int i3, int i4, ChatReasonType chatReasonType) {
        super(str, i2);
        this.identifier = i3;
        this.message = i4;
        this.type = chatReasonType;
    }

    public static EnumEntries<ChatReasonCode> getEntries() {
        return $ENTRIES;
    }

    public static ChatReasonCode valueOf(String str) {
        return (ChatReasonCode) Enum.valueOf(ChatReasonCode.class, str);
    }

    public static ChatReasonCode[] values() {
        return (ChatReasonCode[]) $VALUES.clone();
    }

    public final int getIdentifier() {
        return this.identifier;
    }

    public final int getMessage() {
        return this.message;
    }

    public final ChatReasonType getType() {
        return this.type;
    }
}
