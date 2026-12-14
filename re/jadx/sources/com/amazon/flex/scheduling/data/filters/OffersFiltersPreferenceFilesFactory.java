package com.amazon.flex.scheduling.data.filters;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersFiltersPreferenceFilesFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/filters/OffersFiltersPreferenceFilesFactory;", "Lcom/amazon/flex/scheduling/data/filters/FiltersPreferenceFilesFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "selectedFiltersName", "", "filterOptionsName", "buildPreferences", "Lcom/amazon/flex/scheduling/data/filters/FilterPreferenceFiles;", "key", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OffersFiltersPreferenceFilesFactory implements FiltersPreferenceFilesFactory {
    public static final int $stable = 8;
    private final Context context;
    private final String filterOptionsName;
    private final String selectedFiltersName;

    public OffersFiltersPreferenceFilesFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.selectedFiltersName = "Offers";
        this.filterOptionsName = "OfferFilters";
    }

    @Override // com.amazon.flex.scheduling.data.filters.FiltersPreferenceFilesFactory
    public FilterPreferenceFiles buildPreferences(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.selectedFiltersName;
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(str, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        PreferenceFile preferenceFile = new PreferenceFile(str, sharedPreferences);
        String str2 = this.filterOptionsName;
        SharedPreferences sharedPreferences2 = this.context.getSharedPreferences(str2, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        return new FilterPreferenceFiles(key, preferenceFile, new PreferenceFile(str2, sharedPreferences2));
    }
}
