package com.amazon.flex.scheduling.data.filters;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderFiltersPreferenceFiles.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/data/filters/FilterPreferenceFiles;", "", "key", "", "selectedFiltersPreferenceFile", "Lcom/amazon/flex/scheduling/data/filters/PreferenceFile;", "filterOptionsPreferenceFile", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/data/filters/PreferenceFile;Lcom/amazon/flex/scheduling/data/filters/PreferenceFile;)V", "getKey", "()Ljava/lang/String;", "getSelectedFiltersPreferenceFile", "()Lcom/amazon/flex/scheduling/data/filters/PreferenceFile;", "getFilterOptionsPreferenceFile", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FilterPreferenceFiles {
    public static final int $stable = 8;
    private final PreferenceFile filterOptionsPreferenceFile;
    private final String key;
    private final PreferenceFile selectedFiltersPreferenceFile;

    public FilterPreferenceFiles(String key, PreferenceFile selectedFiltersPreferenceFile, PreferenceFile filterOptionsPreferenceFile) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(selectedFiltersPreferenceFile, "selectedFiltersPreferenceFile");
        Intrinsics.checkNotNullParameter(filterOptionsPreferenceFile, "filterOptionsPreferenceFile");
        this.key = key;
        this.selectedFiltersPreferenceFile = selectedFiltersPreferenceFile;
        this.filterOptionsPreferenceFile = filterOptionsPreferenceFile;
    }

    public static /* synthetic */ FilterPreferenceFiles copy$default(FilterPreferenceFiles filterPreferenceFiles, String str, PreferenceFile preferenceFile, PreferenceFile preferenceFile2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = filterPreferenceFiles.key;
        }
        if ((i2 & 2) != 0) {
            preferenceFile = filterPreferenceFiles.selectedFiltersPreferenceFile;
        }
        if ((i2 & 4) != 0) {
            preferenceFile2 = filterPreferenceFiles.filterOptionsPreferenceFile;
        }
        return filterPreferenceFiles.copy(str, preferenceFile, preferenceFile2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PreferenceFile getSelectedFiltersPreferenceFile() {
        return this.selectedFiltersPreferenceFile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreferenceFile getFilterOptionsPreferenceFile() {
        return this.filterOptionsPreferenceFile;
    }

    public final FilterPreferenceFiles copy(String key, PreferenceFile selectedFiltersPreferenceFile, PreferenceFile filterOptionsPreferenceFile) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(selectedFiltersPreferenceFile, "selectedFiltersPreferenceFile");
        Intrinsics.checkNotNullParameter(filterOptionsPreferenceFile, "filterOptionsPreferenceFile");
        return new FilterPreferenceFiles(key, selectedFiltersPreferenceFile, filterOptionsPreferenceFile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterPreferenceFiles)) {
            return false;
        }
        FilterPreferenceFiles filterPreferenceFiles = (FilterPreferenceFiles) other;
        return Intrinsics.areEqual(this.key, filterPreferenceFiles.key) && Intrinsics.areEqual(this.selectedFiltersPreferenceFile, filterPreferenceFiles.selectedFiltersPreferenceFile) && Intrinsics.areEqual(this.filterOptionsPreferenceFile, filterPreferenceFiles.filterOptionsPreferenceFile);
    }

    public final PreferenceFile getFilterOptionsPreferenceFile() {
        return this.filterOptionsPreferenceFile;
    }

    public final String getKey() {
        return this.key;
    }

    public final PreferenceFile getSelectedFiltersPreferenceFile() {
        return this.selectedFiltersPreferenceFile;
    }

    public int hashCode() {
        return this.filterOptionsPreferenceFile.hashCode() + ((this.selectedFiltersPreferenceFile.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "FilterPreferenceFiles(key=" + this.key + ", selectedFiltersPreferenceFile=" + this.selectedFiltersPreferenceFile + ", filterOptionsPreferenceFile=" + this.filterOptionsPreferenceFile + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
