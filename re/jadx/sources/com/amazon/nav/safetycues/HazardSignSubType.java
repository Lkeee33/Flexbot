package com.amazon.nav.safetycues;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: HazardSignSubType.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/nav/safetycues/HazardSignSubType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ANIMAL_CROSSING", "CHILDREN", "CURVE", "CURVES", "DANGEROUS_JUNCTION", "FROST_HEAVE", "GROUND_CLEARANCE", "ICE", "ROADS_NARROW", "SLIPPERY", "TURN", "TURNS", "UNKNOWN", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum HazardSignSubType {
    ANIMAL_CROSSING("animal_crossing"),
    CHILDREN("children"),
    CURVE("curve"),
    CURVES("curves"),
    DANGEROUS_JUNCTION("dangerous_junction"),
    FROST_HEAVE("frost_heave"),
    GROUND_CLEARANCE("ground_clearance"),
    ICE("ice"),
    ROADS_NARROW("roads_narrow"),
    SLIPPERY("slippery"),
    TURN("turn"),
    TURNS("turns"),
    UNKNOWN("unknown");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    HazardSignSubType(String str) {
        this.value = str;
    }

    public static EnumEntries<HazardSignSubType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
