package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WithMigrationStatus.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class WithMigrationStatus<T> {
    public final boolean isForWarningOnly;
    public final T qualifier;

    public WithMigrationStatus(T t2, boolean z2) {
        this.qualifier = t2;
        this.isForWarningOnly = z2;
    }

    public /* synthetic */ WithMigrationStatus(Object obj, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WithMigrationStatus copy$default(WithMigrationStatus withMigrationStatus, Object obj, boolean z2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = withMigrationStatus.qualifier;
        }
        if ((i2 & 2) != 0) {
            z2 = withMigrationStatus.isForWarningOnly;
        }
        return withMigrationStatus.copy(obj, z2);
    }

    public final WithMigrationStatus<T> copy(T t2, boolean z2) {
        return new WithMigrationStatus<>(t2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WithMigrationStatus)) {
            return false;
        }
        WithMigrationStatus withMigrationStatus = (WithMigrationStatus) obj;
        return Intrinsics.areEqual(this.qualifier, withMigrationStatus.qualifier) && this.isForWarningOnly == withMigrationStatus.isForWarningOnly;
    }

    public final T getQualifier() {
        return this.qualifier;
    }

    public int hashCode() {
        T t2 = this.qualifier;
        return Boolean.hashCode(this.isForWarningOnly) + ((t2 == null ? 0 : t2.hashCode()) * 31);
    }

    public final boolean isForWarningOnly() {
        return this.isForWarningOnly;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WithMigrationStatus(qualifier=");
        sb.append(this.qualifier);
        sb.append(", isForWarningOnly=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.isForWarningOnly);
    }
}
