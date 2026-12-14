package com.amazon.safeguard.speeding;

import com.amazon.transportstops.model.GeocodeConfidence;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Speeding.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/safeguard/speeding/SpeedingSeverityLevel;", "", "id", "", "level", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getLevel", "()I", "NONE", "LOW", "MODERATE", "SEVERE", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SpeedingSeverityLevel {
    NONE("none", 0),
    LOW(GeocodeConfidence.LOW, 1),
    MODERATE("moderate", 2),
    SEVERE("severe", 3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;
    private final int level;

    SpeedingSeverityLevel(String str, int i2) {
        this.id = str;
        this.level = i2;
    }

    public static EnumEntries<SpeedingSeverityLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final int getLevel() {
        return this.level;
    }
}
