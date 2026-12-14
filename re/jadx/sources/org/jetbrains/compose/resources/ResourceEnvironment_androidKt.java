package org.jetbrains.compose.resources;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceEnvironment.android.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ResourceEnvironment_androidKt {
    public static final ResourceEnvironment getSystemEnvironment() {
        Locale locale = Locale.getDefault();
        Configuration configuration = Resources.getSystem().getConfiguration();
        boolean z2 = (configuration.uiMode & 48) == 32;
        int i2 = configuration.densityDpi;
        String language = locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        LanguageQualifier languageQualifier = new LanguageQualifier(language);
        String country = locale.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        RegionQualifier regionQualifier = new RegionQualifier(country);
        ThemeQualifier.INSTANCE.getClass();
        ThemeQualifier themeQualifier = z2 ? ThemeQualifier.DARK : ThemeQualifier.LIGHT;
        DensityQualifier.INSTANCE.getClass();
        DensityQualifier densityQualifier = DensityQualifier.LDPI;
        if (i2 > densityQualifier.getDpi()) {
            densityQualifier = DensityQualifier.MDPI;
            if (i2 > densityQualifier.getDpi()) {
                densityQualifier = DensityQualifier.HDPI;
                if (i2 > densityQualifier.getDpi()) {
                    densityQualifier = DensityQualifier.XHDPI;
                    if (i2 > densityQualifier.getDpi()) {
                        densityQualifier = DensityQualifier.XXHDPI;
                        if (i2 > densityQualifier.getDpi()) {
                            densityQualifier = DensityQualifier.XXXHDPI;
                        }
                    }
                }
            }
        }
        return new ResourceEnvironment(languageQualifier, regionQualifier, themeQualifier, densityQualifier);
    }
}
