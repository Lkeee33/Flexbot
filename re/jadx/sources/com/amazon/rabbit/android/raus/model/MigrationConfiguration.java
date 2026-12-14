package com.amazon.rabbit.android.raus.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrationConfiguration.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/raus/model/MigrationConfiguration;", "", "documents", "", "", "Lcom/amazon/rabbit/android/raus/model/AssetConfiguration;", "syncStrategy", "Lcom/amazon/rabbit/android/raus/model/SyncStrategy;", "<init>", "(Ljava/util/Map;Lcom/amazon/rabbit/android/raus/model/SyncStrategy;)V", "getDocuments", "()Ljava/util/Map;", "getSyncStrategy", "()Lcom/amazon/rabbit/android/raus/model/SyncStrategy;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MigrationConfiguration {
    private final Map<String, AssetConfiguration> documents;
    private final SyncStrategy syncStrategy;

    public MigrationConfiguration(Map<String, AssetConfiguration> documents, SyncStrategy syncStrategy) {
        Intrinsics.checkNotNullParameter(documents, "documents");
        this.documents = documents;
        this.syncStrategy = syncStrategy;
    }

    public /* synthetic */ MigrationConfiguration(Map map, SyncStrategy syncStrategy, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? null : syncStrategy);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MigrationConfiguration copy$default(MigrationConfiguration migrationConfiguration, Map map, SyncStrategy syncStrategy, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = migrationConfiguration.documents;
        }
        if ((i2 & 2) != 0) {
            syncStrategy = migrationConfiguration.syncStrategy;
        }
        return migrationConfiguration.copy(map, syncStrategy);
    }

    public final Map<String, AssetConfiguration> component1() {
        return this.documents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }

    public final MigrationConfiguration copy(Map<String, AssetConfiguration> documents, SyncStrategy syncStrategy) {
        Intrinsics.checkNotNullParameter(documents, "documents");
        return new MigrationConfiguration(documents, syncStrategy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationConfiguration)) {
            return false;
        }
        MigrationConfiguration migrationConfiguration = (MigrationConfiguration) other;
        return Intrinsics.areEqual(this.documents, migrationConfiguration.documents) && Intrinsics.areEqual(this.syncStrategy, migrationConfiguration.syncStrategy);
    }

    public final Map<String, AssetConfiguration> getDocuments() {
        return this.documents;
    }

    public final SyncStrategy getSyncStrategy() {
        return this.syncStrategy;
    }

    public int hashCode() {
        int iHashCode = this.documents.hashCode() * 31;
        SyncStrategy syncStrategy = this.syncStrategy;
        return iHashCode + (syncStrategy == null ? 0 : syncStrategy.hashCode());
    }

    public String toString() {
        return "MigrationConfiguration(documents=" + this.documents + ", syncStrategy=" + this.syncStrategy + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
