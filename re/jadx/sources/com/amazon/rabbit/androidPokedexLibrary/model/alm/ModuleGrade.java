package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleGrade.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;", "", "hasPassed", "", "progressPercent", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getHasPassed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProgressPercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;", "equals", "other", "hashCode", "toString", "", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModuleGrade {
    private final Boolean hasPassed;
    private final Integer progressPercent;

    public ModuleGrade(Boolean bool, Integer num) {
        this.hasPassed = bool;
        this.progressPercent = num;
    }

    public static /* synthetic */ ModuleGrade copy$default(ModuleGrade moduleGrade, Boolean bool, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = moduleGrade.hasPassed;
        }
        if ((i2 & 2) != 0) {
            num = moduleGrade.progressPercent;
        }
        return moduleGrade.copy(bool, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHasPassed() {
        return this.hasPassed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getProgressPercent() {
        return this.progressPercent;
    }

    public final ModuleGrade copy(Boolean hasPassed, Integer progressPercent) {
        return new ModuleGrade(hasPassed, progressPercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleGrade)) {
            return false;
        }
        ModuleGrade moduleGrade = (ModuleGrade) other;
        return Intrinsics.areEqual(this.hasPassed, moduleGrade.hasPassed) && Intrinsics.areEqual(this.progressPercent, moduleGrade.progressPercent);
    }

    public final Boolean getHasPassed() {
        return this.hasPassed;
    }

    public final Integer getProgressPercent() {
        return this.progressPercent;
    }

    public int hashCode() {
        Boolean bool = this.hasPassed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.progressPercent;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ModuleGrade(hasPassed=" + this.hasPassed + ", progressPercent=" + this.progressPercent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
