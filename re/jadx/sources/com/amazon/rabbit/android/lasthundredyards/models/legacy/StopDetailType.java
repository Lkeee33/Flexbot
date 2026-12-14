package com.amazon.rabbit.android.lasthundredyards.models.legacy;

import com.amazon.rabbit.pickup.dasegrocery.metrics.DASEGroceryMetricsDelegate;
import com.amazon.transportstops.model.TransportVectorPickupInstruction;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PICKUP' uses external variables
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
/* JADX INFO: compiled from: StopDetailType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType;", "", "classification", "Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType$Classification;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType$Classification;)V", "getClassification", "()Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType$Classification;", "PICKUP", "MERCHANT_PICKUP", TransportVectorPickupInstruction.CUSTOMER_RETURN, "STATION_PICKUP", "LOCKER_PICKUP", "FSM_PICKUP", "DELIVERY", "REDIRECTED_DELIVERY", "LOCKER_DELIVERY", "NON_AMAZON_LOCKER_DELIVERY", "STORE_DELIVERY", "IN_HOME_DELIVERY", "GARAGE_DELIVERY", "IN_BOX_DELIVERY", "WAITING_AREA", "RETURN_ITEMS", DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION, "EXCHANGE", "INSTACHECK_EGREGIOUS", "Classification", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopDetailType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StopDetailType[] $VALUES;
    public static final StopDetailType CUSTOMER_RETURN;
    public static final StopDetailType DELIVERY;
    public static final StopDetailType EXCHANGE;
    public static final StopDetailType FSM_PICKUP;
    public static final StopDetailType GARAGE_DELIVERY;
    public static final StopDetailType INSTACHECK_EGREGIOUS;
    public static final StopDetailType IN_BOX_DELIVERY;
    public static final StopDetailType IN_HOME_DELIVERY;
    public static final StopDetailType LOCKER_DELIVERY;
    public static final StopDetailType LOCKER_PICKUP;
    public static final StopDetailType MERCHANT_PICKUP;
    public static final StopDetailType NON_AMAZON_LOCKER_DELIVERY;
    public static final StopDetailType PICKUP;
    public static final StopDetailType REDIRECTED_DELIVERY;
    public static final StopDetailType RETURN_ITEMS;
    public static final StopDetailType RETURN_TO_STATION;
    public static final StopDetailType STATION_PICKUP;
    public static final StopDetailType STORE_DELIVERY;
    public static final StopDetailType WAITING_AREA;
    private final Classification classification;

    /* JADX INFO: compiled from: StopDetailType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/models/legacy/StopDetailType$Classification;", "", "<init>", "(Ljava/lang/String;I)V", "DELIVERY", "PICKUP", "NONE", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Classification {
        DELIVERY,
        PICKUP,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Classification> getEntries() {
            return $ENTRIES;
        }
    }

    private static final /* synthetic */ StopDetailType[] $values() {
        return new StopDetailType[]{PICKUP, MERCHANT_PICKUP, CUSTOMER_RETURN, STATION_PICKUP, LOCKER_PICKUP, FSM_PICKUP, DELIVERY, REDIRECTED_DELIVERY, LOCKER_DELIVERY, NON_AMAZON_LOCKER_DELIVERY, STORE_DELIVERY, IN_HOME_DELIVERY, GARAGE_DELIVERY, IN_BOX_DELIVERY, WAITING_AREA, RETURN_ITEMS, RETURN_TO_STATION, EXCHANGE, INSTACHECK_EGREGIOUS};
    }

    static {
        Classification classification = Classification.PICKUP;
        PICKUP = new StopDetailType("PICKUP", 0, classification);
        MERCHANT_PICKUP = new StopDetailType("MERCHANT_PICKUP", 1, classification);
        CUSTOMER_RETURN = new StopDetailType(TransportVectorPickupInstruction.CUSTOMER_RETURN, 2, classification);
        STATION_PICKUP = new StopDetailType("STATION_PICKUP", 3, classification);
        LOCKER_PICKUP = new StopDetailType("LOCKER_PICKUP", 4, classification);
        FSM_PICKUP = new StopDetailType("FSM_PICKUP", 5, classification);
        Classification classification2 = Classification.DELIVERY;
        DELIVERY = new StopDetailType("DELIVERY", 6, classification2);
        REDIRECTED_DELIVERY = new StopDetailType("REDIRECTED_DELIVERY", 7, classification2);
        LOCKER_DELIVERY = new StopDetailType("LOCKER_DELIVERY", 8, classification2);
        NON_AMAZON_LOCKER_DELIVERY = new StopDetailType("NON_AMAZON_LOCKER_DELIVERY", 9, classification2);
        STORE_DELIVERY = new StopDetailType("STORE_DELIVERY", 10, classification2);
        IN_HOME_DELIVERY = new StopDetailType("IN_HOME_DELIVERY", 11, classification2);
        GARAGE_DELIVERY = new StopDetailType("GARAGE_DELIVERY", 12, classification2);
        IN_BOX_DELIVERY = new StopDetailType("IN_BOX_DELIVERY", 13, classification2);
        Classification classification3 = Classification.NONE;
        WAITING_AREA = new StopDetailType("WAITING_AREA", 14, classification3);
        RETURN_ITEMS = new StopDetailType("RETURN_ITEMS", 15, classification3);
        RETURN_TO_STATION = new StopDetailType(DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION, 16, classification3);
        EXCHANGE = new StopDetailType("EXCHANGE", 17, classification3);
        INSTACHECK_EGREGIOUS = new StopDetailType("INSTACHECK_EGREGIOUS", 18, classification2);
        StopDetailType[] stopDetailTypeArr$values = $values();
        $VALUES = stopDetailTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stopDetailTypeArr$values);
    }

    private StopDetailType(String str, int i2, Classification classification) {
        super(str, i2);
        this.classification = classification;
    }

    public static EnumEntries<StopDetailType> getEntries() {
        return $ENTRIES;
    }

    public static StopDetailType valueOf(String str) {
        return (StopDetailType) Enum.valueOf(StopDetailType.class, str);
    }

    public static StopDetailType[] values() {
        return (StopDetailType[]) $VALUES.clone();
    }

    public final Classification getClassification() {
        return this.classification;
    }
}
