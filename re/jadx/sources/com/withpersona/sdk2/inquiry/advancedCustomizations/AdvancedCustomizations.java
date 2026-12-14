package com.withpersona.sdk2.inquiry.advancedCustomizations;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdvancedCustomizations.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/advancedCustomizations/AdvancedCustomizations;", "", "<init>", "()V", "Lcom/withpersona/sdk2/inquiry/advancedCustomizations/AdvancedCustomizationsManager;", "advancedCustomizationsManager", "Lcom/withpersona/sdk2/inquiry/advancedCustomizations/AdvancedCustomizationsManager;", "ViewControllerFactoryLookup", "inquiry-advanced-customizations_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdvancedCustomizations {
    public static final AdvancedCustomizations INSTANCE = new AdvancedCustomizations();
    private static final AdvancedCustomizationsManager advancedCustomizationsManager = null;

    /* JADX INFO: compiled from: AdvancedCustomizations.kt */
    public static final class ViewControllerFactoryLookup<T extends ViewControllerFactory> {
        public final Class<T> clazz;

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final T f156default;

        public ViewControllerFactoryLookup(Class<T> clazz, T t2) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(t2, "default");
            this.clazz = clazz;
            this.f156default = t2;
        }

        public final T getViewController(ViewControllerVersion viewControllerVersion) {
            Intrinsics.checkNotNullParameter(viewControllerVersion, "viewControllerVersion");
            AdvancedCustomizationsManager advancedCustomizationsManager = AdvancedCustomizations.advancedCustomizationsManager;
            T t2 = advancedCustomizationsManager != null ? (T) advancedCustomizationsManager.getViewControllerFactory() : null;
            return (t2 == null || !this.clazz.isAssignableFrom(t2.getClass())) ? this.f156default : t2;
        }
    }

    static {
        try {
            Class.forName("com.withpersona.sdk2.inquiry.advancedCustomizations.impl.RealCustomizationsManager").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
    }

    private AdvancedCustomizations() {
    }

    public static ViewControllerFactoryLookup viewControllerFactoryQuery(Class clazz, ViewControllerFactory defaultFactory) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(defaultFactory, "defaultFactory");
        return new ViewControllerFactoryLookup(clazz, defaultFactory);
    }
}
