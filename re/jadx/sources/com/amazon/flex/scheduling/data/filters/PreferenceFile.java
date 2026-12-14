package com.amazon.flex.scheduling.data.filters;

import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderFiltersPreferenceFiles.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/data/filters/PreferenceFile;", "", "fileName", "", "preference", "Landroid/content/SharedPreferences;", "<init>", "(Ljava/lang/String;Landroid/content/SharedPreferences;)V", "getFileName", "()Ljava/lang/String;", "getPreference", "()Landroid/content/SharedPreferences;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreferenceFile {
    public static final int $stable = 8;
    private final String fileName;
    private final SharedPreferences preference;

    public PreferenceFile(String fileName, SharedPreferences preference) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(preference, "preference");
        this.fileName = fileName;
        this.preference = preference;
    }

    public static /* synthetic */ PreferenceFile copy$default(PreferenceFile preferenceFile, String str, SharedPreferences sharedPreferences, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preferenceFile.fileName;
        }
        if ((i2 & 2) != 0) {
            sharedPreferences = preferenceFile.preference;
        }
        return preferenceFile.copy(str, sharedPreferences);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedPreferences getPreference() {
        return this.preference;
    }

    public final PreferenceFile copy(String fileName, SharedPreferences preference) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(preference, "preference");
        return new PreferenceFile(fileName, preference);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceFile)) {
            return false;
        }
        PreferenceFile preferenceFile = (PreferenceFile) other;
        return Intrinsics.areEqual(this.fileName, preferenceFile.fileName) && Intrinsics.areEqual(this.preference, preferenceFile.preference);
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final SharedPreferences getPreference() {
        return this.preference;
    }

    public int hashCode() {
        return this.preference.hashCode() + (this.fileName.hashCode() * 31);
    }

    public String toString() {
        return "PreferenceFile(fileName=" + this.fileName + ", preference=" + this.preference + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
