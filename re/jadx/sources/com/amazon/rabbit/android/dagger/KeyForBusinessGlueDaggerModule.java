package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationIntentProvider;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator;
import com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator;
import com.amazon.rabbit.android.presentation.keyforbusiness.SecureAccessGuidanceNavigatorImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivity;
import com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivityNavigatorImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationIntentProviderImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage.AmzlProgramCheckerImpl;
import com.amazon.rabbit.android.presentation.smartpackage.SmartPackageIntentWrapperImpl;
import com.amazon.rabbit.smartpackage.api.AmzlProgramChecker;
import com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyForBusinessGlueDaggerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/dagger/KeyForBusinessGlueDaggerModule;", "", "<init>", "()V", "provideSecureAccessGuidanceNavigator", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceNavigator;", "impl", "Lcom/amazon/rabbit/android/presentation/keyforbusiness/SecureAccessGuidanceNavigatorImpl;", "provideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdRelease", "provideAccessDialogActivityNavigator", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/shim/AccessInformationNavigator;", "Lcom/amazon/rabbit/android/presentation/keyforbusiness/accessinformation/AccessInformationActivityNavigatorImpl;", "provideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdRelease", "provideAccessInformationIntentProvider", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AccessInformationIntentProvider;", "Lcom/amazon/rabbit/android/presentation/keyforbusiness/accessinformation/AccessInformationIntentProviderImpl;", "provideAccessInformationIntentProvider$app_StandaloneDefaultPermProdRelease", "provideAmzlProgramChecker", "Lcom/amazon/rabbit/smartpackage/api/AmzlProgramChecker;", "Lcom/amazon/rabbit/android/presentation/keyforbusiness/smartpackage/AmzlProgramCheckerImpl;", "provideAmzlProgramChecker$app_StandaloneDefaultPermProdRelease", "provideSmartPackageIntentProvider", "Lcom/amazon/rabbit/smartpackage/api/SmartPackageIntentWrapper;", "Lcom/amazon/rabbit/android/presentation/smartpackage/SmartPackageIntentWrapperImpl;", "provideSmartPackageIntentProvider$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {AccessInformationActivity.class}, library = true)
public final class KeyForBusinessGlueDaggerModule {
    public static final int $stable = 0;

    @Provides
    public final AccessInformationNavigator provideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdRelease(AccessInformationActivityNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final AccessInformationIntentProvider provideAccessInformationIntentProvider$app_StandaloneDefaultPermProdRelease(AccessInformationIntentProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final AmzlProgramChecker provideAmzlProgramChecker$app_StandaloneDefaultPermProdRelease(AmzlProgramCheckerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final SecureAccessGuidanceNavigator provideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdRelease(SecureAccessGuidanceNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    public final SmartPackageIntentWrapper provideSmartPackageIntentProvider$app_StandaloneDefaultPermProdRelease(SmartPackageIntentWrapperImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
