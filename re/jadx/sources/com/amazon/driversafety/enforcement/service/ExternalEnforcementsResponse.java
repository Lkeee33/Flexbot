package com.amazon.driversafety.enforcement.service;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.driversafety.enforcement.models.Enforcement;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetradyneRequestHandler.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/ExternalEnforcementsResponse;", "", "uuid", "", "enforcements", "", "Lcom/amazon/driversafety/enforcement/models/Enforcement;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUuid", "()Ljava/lang/String;", "getEnforcements", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExternalEnforcementsResponse {
    private final List<Enforcement> enforcements;
    private final String uuid;

    public ExternalEnforcementsResponse(String uuid, List<Enforcement> enforcements) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        this.uuid = uuid;
        this.enforcements = enforcements;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExternalEnforcementsResponse copy$default(ExternalEnforcementsResponse externalEnforcementsResponse, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = externalEnforcementsResponse.uuid;
        }
        if ((i2 & 2) != 0) {
            list = externalEnforcementsResponse.enforcements;
        }
        return externalEnforcementsResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final List<Enforcement> component2() {
        return this.enforcements;
    }

    public final ExternalEnforcementsResponse copy(String uuid, List<Enforcement> enforcements) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        return new ExternalEnforcementsResponse(uuid, enforcements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalEnforcementsResponse)) {
            return false;
        }
        ExternalEnforcementsResponse externalEnforcementsResponse = (ExternalEnforcementsResponse) other;
        return Intrinsics.areEqual(this.uuid, externalEnforcementsResponse.uuid) && Intrinsics.areEqual(this.enforcements, externalEnforcementsResponse.enforcements);
    }

    public final List<Enforcement> getEnforcements() {
        return this.enforcements;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return this.enforcements.hashCode() + (this.uuid.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("ExternalEnforcementsResponse(uuid=", this.uuid, ", enforcements=", CrashDetailKeys.CLOSED_PARENTHESIS, this.enforcements);
    }
}
