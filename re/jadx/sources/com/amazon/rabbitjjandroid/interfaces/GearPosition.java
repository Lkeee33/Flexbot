package com.amazon.rabbitjjandroid.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConnectedDevicesDeliveryEventHub.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/GearPosition;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "PARK", "REVERSE", "NEUTRAL", "DRIVE", "UNRECOGNIZED", "Companion", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GearPosition {
    UNKNOWN(0),
    PARK(1),
    REVERSE(2),
    NEUTRAL(3),
    DRIVE(4),
    UNRECOGNIZED(-1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ConnectedDevicesDeliveryEventHub.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbitjjandroid/interfaces/GearPosition$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/rabbitjjandroid/interfaces/GearPosition;", "value", "", "RabbitJJAndroid-Interfaces_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final GearPosition fromValue(int value) {
            for (GearPosition gearPosition : GearPosition.values()) {
                if (gearPosition.getValue() == value) {
                    if (gearPosition == null) {
                        return GearPosition.UNRECOGNIZED;
                    }
                    return gearPosition;
                }
            }
            gearPosition = null;
            if (gearPosition == null) {
                return GearPosition.UNRECOGNIZED;
            }
            return gearPosition;
        }
    }

    GearPosition(int i2) {
        this.value = i2;
    }

    public static EnumEntries<GearPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
