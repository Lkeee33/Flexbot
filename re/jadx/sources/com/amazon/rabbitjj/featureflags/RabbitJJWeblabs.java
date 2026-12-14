package com.amazon.rabbitjj.featureflags;

import com.amazon.rabbit.android.business.weblabs.WeblabClientType;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CLEAR_RECORD' uses external variables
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
/* JADX INFO: compiled from: RabbitJJWeblabs.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbitjj/featureflags/RabbitJJWeblabs;", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "", "id", "", "consumer", "Lcom/amazon/rabbitjj/featureflags/WeblabConsumer;", "defaultTreatment", "type", "Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbitjj/featureflags/WeblabConsumer;Ljava/lang/String;Lcom/amazon/rabbit/android/business/weblabs/WeblabClientType;)V", "getConsumer", "()Lcom/amazon/rabbitjj/featureflags/WeblabConsumer;", "CLEAR_RECORD", "SEAMLESS_SIGNATURE", "WHATS_NEW", "BT_DISCONNECT_HARD_BLOCKING_UI", "MENU_MODE_UI", "DELIVERY_SHIELD", "ROBOT_DELIVERY_ASSIST", "TRAINING_GATE", "TR_INSTRUCTIONS_CONFIG", "HUB_STOP_ACTIVATION", "getDefaultTreatment", "getType", "getTag", "getName", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitJJWeblabs implements WeblabId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RabbitJJWeblabs[] $VALUES;
    public static final RabbitJJWeblabs BT_DISCONNECT_HARD_BLOCKING_UI;
    public static final RabbitJJWeblabs CLEAR_RECORD;
    public static final RabbitJJWeblabs DELIVERY_SHIELD;
    public static final RabbitJJWeblabs HUB_STOP_ACTIVATION;
    public static final RabbitJJWeblabs MENU_MODE_UI;
    public static final RabbitJJWeblabs ROBOT_DELIVERY_ASSIST;
    public static final RabbitJJWeblabs SEAMLESS_SIGNATURE;
    public static final RabbitJJWeblabs TRAINING_GATE;
    public static final RabbitJJWeblabs TR_INSTRUCTIONS_CONFIG;
    public static final RabbitJJWeblabs WHATS_NEW;
    private final WeblabConsumer consumer;
    private final String defaultTreatment;
    private final String id;
    private final WeblabClientType type;

    private static final /* synthetic */ RabbitJJWeblabs[] $values() {
        return new RabbitJJWeblabs[]{CLEAR_RECORD, SEAMLESS_SIGNATURE, WHATS_NEW, BT_DISCONNECT_HARD_BLOCKING_UI, MENU_MODE_UI, DELIVERY_SHIELD, ROBOT_DELIVERY_ASSIST, TRAINING_GATE, TR_INSTRUCTIONS_CONFIG, HUB_STOP_ACTIVATION};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        WeblabConsumer weblabConsumer = WeblabConsumer.BOTH;
        CLEAR_RECORD = new RabbitJJWeblabs("CLEAR_RECORD", 0, "RABBIT_ANDROID_JACKJACK_CLEAR_RECORD_1447731", weblabConsumer, null, null, 12, null);
        WeblabConsumer weblabConsumer2 = WeblabConsumer.RABBIT;
        SEAMLESS_SIGNATURE = new RabbitJJWeblabs("SEAMLESS_SIGNATURE", 1, "RABBIT_ANDROID_JACKJACK_SEAMLESS_SIGNATURE_1454219", weblabConsumer2, null, null, 12, null);
        Object[] objArr = 0 == true ? 1 : 0;
        WHATS_NEW = new RabbitJJWeblabs("WHATS_NEW", 2, "RABBIT_ANDROID_JACKJACK_WHATS_NEW_1461899", weblabConsumer2, objArr, null, 12, null);
        WeblabConsumer weblabConsumer3 = WeblabConsumer.JACKJACK;
        BT_DISCONNECT_HARD_BLOCKING_UI = new RabbitJJWeblabs("BT_DISCONNECT_HARD_BLOCKING_UI", 3, "JACKJACK_BT_DISCONNECT_HARD_BLOCKING_UI_1463575", weblabConsumer3, null, null, 12, null);
        int i2 = 12;
        DefaultConstructorMarker defaultConstructorMarker = null;
        WeblabClientType weblabClientType = null;
        MENU_MODE_UI = new RabbitJJWeblabs("MENU_MODE_UI", 4, "RABBIT_ANDROID_JACKJACK_MENU_MODE_UI_1466295", weblabConsumer3, 0 == true ? 1 : 0, weblabClientType, i2, defaultConstructorMarker);
        DELIVERY_SHIELD = new RabbitJJWeblabs("DELIVERY_SHIELD", 5, "RABBIT_ANDROID_JACKJACK_DELIVERY_SHIELD_1471781", weblabConsumer3, 0 == true ? 1 : 0, weblabClientType, i2, defaultConstructorMarker);
        ROBOT_DELIVERY_ASSIST = new RabbitJJWeblabs("ROBOT_DELIVERY_ASSIST", 6, "RABBIT_ANDROID_JACKJACK_ADR_ASSIST_1471883", weblabConsumer, null, null, 12, null);
        int i3 = 12;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str = null;
        WeblabClientType weblabClientType2 = null;
        TRAINING_GATE = new RabbitJJWeblabs("TRAINING_GATE", 7, "RABBIT_ANDROID_JACKJACK_TRAINING_GATE_1477613", weblabConsumer2, str, weblabClientType2, i3, defaultConstructorMarker2);
        TR_INSTRUCTIONS_CONFIG = new RabbitJJWeblabs("TR_INSTRUCTIONS_CONFIG", 8, "RABBIT_ANDROID_JACKJACK_TR_INSTRUCTIONS_CONFIG_1488120", weblabConsumer2, str, weblabClientType2, i3, defaultConstructorMarker2);
        HUB_STOP_ACTIVATION = new RabbitJJWeblabs("HUB_STOP_ACTIVATION", 9, "RABBIT_ANDROID_JACKJACK_HUB_STOP_ACTIVATION_1489732", weblabConsumer2, str, weblabClientType2, i3, defaultConstructorMarker2);
        RabbitJJWeblabs[] rabbitJJWeblabsArr$values = $values();
        $VALUES = rabbitJJWeblabsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rabbitJJWeblabsArr$values);
    }

    private RabbitJJWeblabs(String str, int i2, String str2, WeblabConsumer weblabConsumer, String str3, WeblabClientType weblabClientType) {
        super(str, i2);
        this.id = str2;
        this.consumer = weblabConsumer;
        this.defaultTreatment = str3;
        this.type = weblabClientType;
    }

    public /* synthetic */ RabbitJJWeblabs(String str, int i2, String str2, WeblabConsumer weblabConsumer, String str3, WeblabClientType weblabClientType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, weblabConsumer, (i3 & 4) != 0 ? "C" : str3, (i3 & 8) != 0 ? WeblabClientType.LEGACY : weblabClientType);
    }

    public static EnumEntries<RabbitJJWeblabs> getEntries() {
        return $ENTRIES;
    }

    public static RabbitJJWeblabs valueOf(String str) {
        return (RabbitJJWeblabs) Enum.valueOf(RabbitJJWeblabs.class, str);
    }

    public static RabbitJJWeblabs[] values() {
        return (RabbitJJWeblabs[]) $VALUES.clone();
    }

    public final WeblabConsumer getConsumer() {
        return this.consumer;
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
