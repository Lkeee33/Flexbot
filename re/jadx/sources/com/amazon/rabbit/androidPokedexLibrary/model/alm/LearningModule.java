package com.amazon.rabbit.androidPokedexLibrary.model.alm;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningModule.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010!\u001a\u00020\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\bHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u001d\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u001f\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b \u0010\u0015¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningModule;", "", "moduleGrade", "Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;", "locale", "", "name", "authorDesiredDurationInSeconds", "", "<init>", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getModuleGrade", "()Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;", "getLocale", "()Ljava/lang/String;", "getName", "getAuthorDesiredDurationInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "progressPercent", "getProgressPercent", "()I", "isNotStarted", "", "()Z", "isInProgress", "isCompleted", "totalSeconds", "getTotalSeconds", "secondsLeft", "getSecondsLeft", "minutesLeft", "getMinutesLeft", "hasValidDuration", "component1", "component2", "component3", "component4", "copy", "(Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/ModuleGrade;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/androidPokedexLibrary/model/alm/LearningModule;", "equals", "other", "hashCode", "toString", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LearningModule {
    private final Integer authorDesiredDurationInSeconds;
    private final String locale;
    private final ModuleGrade moduleGrade;
    private final String name;

    public LearningModule(ModuleGrade moduleGrade, String str, String str2, Integer num) {
        this.moduleGrade = moduleGrade;
        this.locale = str;
        this.name = str2;
        this.authorDesiredDurationInSeconds = num;
    }

    public static /* synthetic */ LearningModule copy$default(LearningModule learningModule, ModuleGrade moduleGrade, String str, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            moduleGrade = learningModule.moduleGrade;
        }
        if ((i2 & 2) != 0) {
            str = learningModule.locale;
        }
        if ((i2 & 4) != 0) {
            str2 = learningModule.name;
        }
        if ((i2 & 8) != 0) {
            num = learningModule.authorDesiredDurationInSeconds;
        }
        return learningModule.copy(moduleGrade, str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModuleGrade getModuleGrade() {
        return this.moduleGrade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAuthorDesiredDurationInSeconds() {
        return this.authorDesiredDurationInSeconds;
    }

    public final LearningModule copy(ModuleGrade moduleGrade, String locale, String name, Integer authorDesiredDurationInSeconds) {
        return new LearningModule(moduleGrade, locale, name, authorDesiredDurationInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearningModule)) {
            return false;
        }
        LearningModule learningModule = (LearningModule) other;
        return Intrinsics.areEqual(this.moduleGrade, learningModule.moduleGrade) && Intrinsics.areEqual(this.locale, learningModule.locale) && Intrinsics.areEqual(this.name, learningModule.name) && Intrinsics.areEqual(this.authorDesiredDurationInSeconds, learningModule.authorDesiredDurationInSeconds);
    }

    public final Integer getAuthorDesiredDurationInSeconds() {
        return this.authorDesiredDurationInSeconds;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final int getMinutesLeft() {
        return getSecondsLeft() / 60;
    }

    public final ModuleGrade getModuleGrade() {
        return this.moduleGrade;
    }

    public final String getName() {
        return this.name;
    }

    public final int getProgressPercent() {
        Integer progressPercent;
        ModuleGrade moduleGrade = this.moduleGrade;
        if (moduleGrade == null || (progressPercent = moduleGrade.getProgressPercent()) == null) {
            return 0;
        }
        return progressPercent.intValue();
    }

    public final int getSecondsLeft() {
        return ((100 - getProgressPercent()) * getTotalSeconds()) / 100;
    }

    public final int getTotalSeconds() {
        Integer num = this.authorDesiredDurationInSeconds;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean hasValidDuration() {
        Integer num = this.authorDesiredDurationInSeconds;
        return num != null && num.intValue() > 0;
    }

    public int hashCode() {
        ModuleGrade moduleGrade = this.moduleGrade;
        int iHashCode = (moduleGrade == null ? 0 : moduleGrade.hashCode()) * 31;
        String str = this.locale;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.authorDesiredDurationInSeconds;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final boolean isCompleted() {
        Boolean hasPassed;
        ModuleGrade moduleGrade = this.moduleGrade;
        if (moduleGrade == null || (hasPassed = moduleGrade.getHasPassed()) == null) {
            return false;
        }
        return hasPassed.booleanValue();
    }

    public final boolean isInProgress() {
        return (isNotStarted() || isCompleted()) ? false : true;
    }

    public final boolean isNotStarted() {
        return getProgressPercent() == 0;
    }

    public String toString() {
        return "LearningModule(moduleGrade=" + this.moduleGrade + ", locale=" + this.locale + ", name=" + this.name + ", authorDesiredDurationInSeconds=" + this.authorDesiredDurationInSeconds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
