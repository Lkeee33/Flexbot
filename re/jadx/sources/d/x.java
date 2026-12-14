package d;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7822b;

    public x(String id, String name) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f7821a = id;
        this.f7822b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.f7821a, xVar.f7821a) && Intrinsics.areEqual(this.f7822b, xVar.f7822b);
    }

    public final int hashCode() {
        return this.f7822b.hashCode() + (this.f7821a.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("PremisesDataModel(id=", this.f7821a, ", name=", this.f7822b, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
