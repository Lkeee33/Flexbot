package com.amazon.rabbit.android.raus;

import com.amazon.transportstops.model.TransportVectorObjectState;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Migrator.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/raus/MigrationError;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "NOT_MIGRATED", TransportVectorObjectState.NOT_READY, "READ_FAILURE", "SYNCHRONIZE_FAILURE", "SYNC_ALL_DOC_FAILURE", "PARSE_FAILURE", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum MigrationError {
    NOT_MIGRATED("Not Migrated"),
    NOT_READY("Not Ready"),
    READ_FAILURE("Read Failure"),
    SYNCHRONIZE_FAILURE("Synchronize Failure"),
    SYNC_ALL_DOC_FAILURE("Sync all Docs Failure"),
    PARSE_FAILURE("Json Parse Failure");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    MigrationError(String str) {
        this.type = str;
    }

    public static EnumEntries<MigrationError> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
