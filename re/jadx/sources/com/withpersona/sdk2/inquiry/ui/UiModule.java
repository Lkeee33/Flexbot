package com.withpersona.sdk2.inquiry.ui;

import com.squareup.workflow1.ui.ViewFactory;
import com.withpersona.sdk2.inquiry.launchers.CustomTabsLauncherModule;
import com.withpersona.sdk2.inquiry.launchers.PermissionsLauncherModule;
import com.withpersona.sdk2.inquiry.ui.network.JsonObjectAdapter;
import com.withpersona.sdk2.inquiry.ui.uiStep.UiStepFragmentModule;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: UiModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/UiModule;", "", "<init>", "()V", "Companion", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module(includes = {CustomTabsLauncherModule.class, PermissionsLauncherModule.class, UiStepFragmentModule.class})
public final class UiModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: UiModule.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/UiModule$Companion;", "", "<init>", "()V", "", "Lcom/squareup/workflow1/ui/ViewFactory;", "provideViewBindings", "()Ljava/util/Set;", "provideMoshiJsonAdapter", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Module
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<Object> provideMoshiJsonAdapter() {
            return SetsKt__SetsJVMKt.setOf(JsonObjectAdapter.INSTANCE);
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<ViewFactory<?>> provideViewBindings() {
            return SetsKt__SetsJVMKt.setOf(UiScreenRunner.Companion);
        }
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    public static final Set<Object> provideMoshiJsonAdapter() {
        return INSTANCE.provideMoshiJsonAdapter();
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    public static final Set<ViewFactory<?>> provideViewBindings() {
        return INSTANCE.provideViewBindings();
    }
}
