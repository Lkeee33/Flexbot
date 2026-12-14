package com.amazon.rabbit.pickuputilities.business.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlternateScannableId.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId;", "", "type", "Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId$Type;", "scannalbeId", "", "<init>", "(Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId$Type;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId$Type;", "getScannalbeId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "RabbitPickupUtilities-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AlternateScannableId {
    private final String scannalbeId;
    private final Type type;

    /* JADX INFO: compiled from: AlternateScannableId.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/pickuputilities/business/data/AlternateScannableId$Type;", "", "<init>", "(Ljava/lang/String;I)V", "GENERIC_LABEL", "SLAM_LABEL", "RabbitPickupUtilities-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        GENERIC_LABEL,
        SLAM_LABEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public AlternateScannableId(Type type, String scannalbeId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scannalbeId, "scannalbeId");
        this.type = type;
        this.scannalbeId = scannalbeId;
    }

    public static /* synthetic */ AlternateScannableId copy$default(AlternateScannableId alternateScannableId, Type type, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            type = alternateScannableId.type;
        }
        if ((i2 & 2) != 0) {
            str = alternateScannableId.scannalbeId;
        }
        return alternateScannableId.copy(type, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannalbeId() {
        return this.scannalbeId;
    }

    public final AlternateScannableId copy(Type type, String scannalbeId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scannalbeId, "scannalbeId");
        return new AlternateScannableId(type, scannalbeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlternateScannableId)) {
            return false;
        }
        AlternateScannableId alternateScannableId = (AlternateScannableId) other;
        return this.type == alternateScannableId.type && Intrinsics.areEqual(this.scannalbeId, alternateScannableId.scannalbeId);
    }

    public final String getScannalbeId() {
        return this.scannalbeId;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.scannalbeId.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "AlternateScannableId(type=" + this.type + ", scannalbeId=" + this.scannalbeId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
