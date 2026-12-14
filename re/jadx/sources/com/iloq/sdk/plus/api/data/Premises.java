package com.iloq.sdk.plus.api.data;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class Premises {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3377b;

    public Premises(String premisesId, String premisesName) {
        Intrinsics.checkNotNullParameter(premisesId, "premisesId");
        Intrinsics.checkNotNullParameter(premisesName, "premisesName");
        this.f3376a = premisesId;
        this.f3377b = premisesName;
    }

    public static Premises copy$default(Premises premises, String premisesId, String premisesName, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            premisesId = premises.f3376a;
        }
        if ((i2 & 2) != 0) {
            premisesName = premises.f3377b;
        }
        premises.getClass();
        Intrinsics.checkNotNullParameter(premisesId, "premisesId");
        Intrinsics.checkNotNullParameter(premisesName, "premisesName");
        return new Premises(premisesId, premisesName);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Premises)) {
            return false;
        }
        Premises premises = (Premises) obj;
        return Intrinsics.areEqual(this.f3376a, premises.f3376a) && Intrinsics.areEqual(this.f3377b, premises.f3377b);
    }

    public final int hashCode() {
        return this.f3377b.hashCode() + (this.f3376a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("Premises(premisesId=", this.f3376a, ", premisesName=", this.f3377b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
