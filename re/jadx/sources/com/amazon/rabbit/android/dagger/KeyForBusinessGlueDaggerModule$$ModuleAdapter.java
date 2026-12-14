package com.amazon.rabbit.android.dagger;

import com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationIntentProvider;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator;
import com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator;
import com.amazon.rabbit.android.presentation.keyforbusiness.SecureAccessGuidanceNavigatorImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivityNavigatorImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationIntentProviderImpl;
import com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage.AmzlProgramCheckerImpl;
import com.amazon.rabbit.android.presentation.smartpackage.SmartPackageIntentWrapperImpl;
import com.amazon.rabbit.smartpackage.api.AmzlProgramChecker;
import com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper;
import dagger.internal.Binding;
import dagger.internal.BindingsGroup;
import dagger.internal.Linker;
import dagger.internal.ModuleAdapter;
import dagger.internal.ProvidesBinding;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class KeyForBusinessGlueDaggerModule$$ModuleAdapter extends ModuleAdapter<KeyForBusinessGlueDaggerModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivity"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public KeyForBusinessGlueDaggerModule$$ModuleAdapter() {
        super(KeyForBusinessGlueDaggerModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    @Override // dagger.internal.ModuleAdapter
    public void getBindings(BindingsGroup bindingsGroup, final KeyForBusinessGlueDaggerModule keyForBusinessGlueDaggerModule) {
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator", new ProvidesBinding<SecureAccessGuidanceNavigator>(keyForBusinessGlueDaggerModule) { // from class: com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<SecureAccessGuidanceNavigatorImpl> impl;
            private final KeyForBusinessGlueDaggerModule module;

            {
                super("com.amazon.rabbit.android.accessinformation.api.navigation.SecureAccessGuidanceNavigator", false, "com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule", "provideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdRelease");
                this.module = keyForBusinessGlueDaggerModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.presentation.keyforbusiness.SecureAccessGuidanceNavigatorImpl", KeyForBusinessGlueDaggerModule.class, KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public SecureAccessGuidanceNavigator get() {
                return this.module.provideSecureAccessGuidanceNavigator$app_StandaloneDefaultPermProdRelease(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator", new ProvidesBinding<AccessInformationNavigator>(keyForBusinessGlueDaggerModule) { // from class: com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<AccessInformationActivityNavigatorImpl> impl;
            private final KeyForBusinessGlueDaggerModule module;

            {
                super("com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator", false, "com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule", "provideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdRelease");
                this.module = keyForBusinessGlueDaggerModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationActivityNavigatorImpl", KeyForBusinessGlueDaggerModule.class, KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public AccessInformationNavigator get() {
                return this.module.provideAccessDialogActivityNavigator$app_StandaloneDefaultPermProdRelease(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationIntentProvider", new ProvidesBinding<AccessInformationIntentProvider>(keyForBusinessGlueDaggerModule) { // from class: com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAccessInformationIntentProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<AccessInformationIntentProviderImpl> impl;
            private final KeyForBusinessGlueDaggerModule module;

            {
                super("com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationIntentProvider", false, "com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule", "provideAccessInformationIntentProvider$app_StandaloneDefaultPermProdRelease");
                this.module = keyForBusinessGlueDaggerModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation.AccessInformationIntentProviderImpl", KeyForBusinessGlueDaggerModule.class, KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAccessInformationIntentProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public AccessInformationIntentProvider get() {
                return this.module.provideAccessInformationIntentProvider$app_StandaloneDefaultPermProdRelease(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.smartpackage.api.AmzlProgramChecker", new ProvidesBinding<AmzlProgramChecker>(keyForBusinessGlueDaggerModule) { // from class: com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAmzlProgramChecker$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<AmzlProgramCheckerImpl> impl;
            private final KeyForBusinessGlueDaggerModule module;

            {
                super("com.amazon.rabbit.smartpackage.api.AmzlProgramChecker", false, "com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule", "provideAmzlProgramChecker$app_StandaloneDefaultPermProdRelease");
                this.module = keyForBusinessGlueDaggerModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.presentation.keyforbusiness.smartpackage.AmzlProgramCheckerImpl", KeyForBusinessGlueDaggerModule.class, KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideAmzlProgramChecker$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public AmzlProgramChecker get() {
                return this.module.provideAmzlProgramChecker$app_StandaloneDefaultPermProdRelease(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
        bindingsGroup.contributeProvidesBinding("com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper", new ProvidesBinding<SmartPackageIntentWrapper>(keyForBusinessGlueDaggerModule) { // from class: com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideSmartPackageIntentProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter
            private Binding<SmartPackageIntentWrapperImpl> impl;
            private final KeyForBusinessGlueDaggerModule module;

            {
                super("com.amazon.rabbit.smartpackage.api.SmartPackageIntentWrapper", false, "com.amazon.rabbit.android.dagger.KeyForBusinessGlueDaggerModule", "provideSmartPackageIntentProvider$app_StandaloneDefaultPermProdRelease");
                this.module = keyForBusinessGlueDaggerModule;
                setLibrary(true);
            }

            @Override // dagger.internal.Binding
            public void attach(Linker linker) {
                this.impl = linker.requestBinding("com.amazon.rabbit.android.presentation.smartpackage.SmartPackageIntentWrapperImpl", KeyForBusinessGlueDaggerModule.class, KeyForBusinessGlueDaggerModule$$ModuleAdapter$ProvideSmartPackageIntentProvider$app_StandaloneDefaultPermProdReleaseProvidesAdapter.class.getClassLoader());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // dagger.internal.ProvidesBinding, dagger.internal.Binding, javax.inject.Provider
            public SmartPackageIntentWrapper get() {
                return this.module.provideSmartPackageIntentProvider$app_StandaloneDefaultPermProdRelease(this.impl.get());
            }

            @Override // dagger.internal.Binding
            public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
                set.add(this.impl);
            }
        });
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public KeyForBusinessGlueDaggerModule newModule() {
        return new KeyForBusinessGlueDaggerModule();
    }
}
