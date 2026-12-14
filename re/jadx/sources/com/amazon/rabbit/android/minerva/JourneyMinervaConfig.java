package com.amazon.rabbit.android.minerva;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JourneyMinervaConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\f\u001a\u0004\u0018\u00010\u0006R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/minerva/JourneyMinervaConfig;", "", "<init>", "()V", "ref", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/amazon/rabbit/android/minerva/JourneyMinervaConfig$Coordinates;", "set", "", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "get", "Coordinates", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JourneyMinervaConfig {
    public static final int $stable = 8;
    private final AtomicReference<Coordinates> ref = new AtomicReference<>(null);

    /* JADX INFO: compiled from: JourneyMinervaConfig.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/minerva/JourneyMinervaConfig$Coordinates;", "", "groupId", "", MetricsConfigurationConstants.SCHEMA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getSchemaId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Coordinates {
        public static final int $stable = 0;
        private final String groupId;
        private final String schemaId;

        public Coordinates(String groupId, String schemaId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(schemaId, "schemaId");
            this.groupId = groupId;
            this.schemaId = schemaId;
        }

        public static /* synthetic */ Coordinates copy$default(Coordinates coordinates, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = coordinates.groupId;
            }
            if ((i2 & 2) != 0) {
                str2 = coordinates.schemaId;
            }
            return coordinates.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSchemaId() {
            return this.schemaId;
        }

        public final Coordinates copy(String groupId, String schemaId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(schemaId, "schemaId");
            return new Coordinates(groupId, schemaId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Intrinsics.areEqual(this.groupId, coordinates.groupId) && Intrinsics.areEqual(this.schemaId, coordinates.schemaId);
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getSchemaId() {
            return this.schemaId;
        }

        public int hashCode() {
            return this.schemaId.hashCode() + (this.groupId.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Coordinates(groupId=", this.groupId, ", schemaId=", this.schemaId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @Inject
    public JourneyMinervaConfig() {
    }

    public final Coordinates get() {
        return this.ref.get();
    }

    public final void set(String groupId, String schemaId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        this.ref.set(new Coordinates(groupId, schemaId));
    }
}
