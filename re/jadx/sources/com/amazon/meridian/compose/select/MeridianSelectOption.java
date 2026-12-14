package com.amazon.meridian.compose.select;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianSelect.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/meridian/compose/select/MeridianSelectOption;", "", "label", "", "enabled", "", "<init>", "(Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getEnabled", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MeridianSelectOption {
    public static final int $stable = 0;
    private final boolean enabled;
    private final String label;

    public MeridianSelectOption(String label, boolean z2) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.enabled = z2;
    }

    public /* synthetic */ MeridianSelectOption(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? true : z2);
    }

    public static /* synthetic */ MeridianSelectOption copy$default(MeridianSelectOption meridianSelectOption, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = meridianSelectOption.label;
        }
        if ((i2 & 2) != 0) {
            z2 = meridianSelectOption.enabled;
        }
        return meridianSelectOption.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final MeridianSelectOption copy(String label, boolean enabled) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new MeridianSelectOption(label, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeridianSelectOption)) {
            return false;
        }
        MeridianSelectOption meridianSelectOption = (MeridianSelectOption) other;
        return Intrinsics.areEqual(this.label, meridianSelectOption.label) && this.enabled == meridianSelectOption.enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enabled) + (this.label.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("MeridianSelectOption(label=", this.label, ", enabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.enabled);
    }
}
