package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncompatibleVersionErrorData.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class IncompatibleVersionErrorData<T> {
    public final T actualVersion;
    public final T compilerVersion;
    public final T expectedVersion;
    public final String filePath;
    public final T languageVersion;

    public IncompatibleVersionErrorData(T t2, T t3, T t4, T t5, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.actualVersion = t2;
        this.compilerVersion = t3;
        this.languageVersion = t4;
        this.expectedVersion = t5;
        this.filePath = filePath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncompatibleVersionErrorData)) {
            return false;
        }
        IncompatibleVersionErrorData incompatibleVersionErrorData = (IncompatibleVersionErrorData) obj;
        return Intrinsics.areEqual(this.actualVersion, incompatibleVersionErrorData.actualVersion) && Intrinsics.areEqual(this.compilerVersion, incompatibleVersionErrorData.compilerVersion) && Intrinsics.areEqual(this.languageVersion, incompatibleVersionErrorData.languageVersion) && Intrinsics.areEqual(this.expectedVersion, incompatibleVersionErrorData.expectedVersion) && Intrinsics.areEqual(this.filePath, incompatibleVersionErrorData.filePath);
    }

    public int hashCode() {
        T t2 = this.actualVersion;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        T t3 = this.compilerVersion;
        int iHashCode2 = (iHashCode + (t3 == null ? 0 : t3.hashCode())) * 31;
        T t4 = this.languageVersion;
        int iHashCode3 = (iHashCode2 + (t4 == null ? 0 : t4.hashCode())) * 31;
        T t5 = this.expectedVersion;
        return this.filePath.hashCode() + ((iHashCode3 + (t5 != null ? t5.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IncompatibleVersionErrorData(actualVersion=");
        sb.append(this.actualVersion);
        sb.append(", compilerVersion=");
        sb.append(this.compilerVersion);
        sb.append(", languageVersion=");
        sb.append(this.languageVersion);
        sb.append(", expectedVersion=");
        sb.append(this.expectedVersion);
        sb.append(", filePath=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.filePath, sb);
    }
}
