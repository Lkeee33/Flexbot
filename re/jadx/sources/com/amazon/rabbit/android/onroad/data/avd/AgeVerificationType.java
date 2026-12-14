package com.amazon.rabbit.android.onroad.data.avd;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AgeVerificationType.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/avd/AgeVerificationType;", "", "attributeName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAttributeName", "()Ljava/lang/String;", "CHALLENGE_AGE", "ID_SCAN", "MANUAL_ENTRY", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AgeVerificationType {
    CHALLENGE_AGE("challenge_age"),
    ID_SCAN("id_scan"),
    MANUAL_ENTRY("manual_entry");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String attributeName;

    AgeVerificationType(String str) {
        this.attributeName = str;
    }

    public static EnumEntries<AgeVerificationType> getEntries() {
        return $ENTRIES;
    }

    public final String getAttributeName() {
        return this.attributeName;
    }
}
