package com.amazon.rabbit.validator;

import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes17.dex */
@Module(complete = false, library = true)
public class ScannableIdValidatorWrapperModule {
    @Provides
    @Singleton
    public PackageScannableIdFormatValidator providesPackageScannableIdFormatValidator(SreconRegexPackageScannableIdFormatValidator sreconRegexPackageScannableIdFormatValidator) {
        return sreconRegexPackageScannableIdFormatValidator;
    }
}
