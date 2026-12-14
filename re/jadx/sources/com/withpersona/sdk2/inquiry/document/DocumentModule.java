package com.withpersona.sdk2.inquiry.document;

import com.squareup.workflow1.ui.ViewFactory;
import com.withpersona.sdk2.inquiry.launchers.DocumentLaunchersModule;
import com.withpersona.sdk2.inquiry.launchers.PermissionsLauncherModule;
import com.withpersona.sdk2.inquiry.shared.files.FilesModule;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ElementsIntoSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: DocumentModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module(includes = {DocumentLaunchersModule.class, PermissionsLauncherModule.class, FilesModule.class})
public interface DocumentModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: DocumentModule.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u0007¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/document/DocumentModule$Companion;", "", "<init>", "()V", "provideViewBindings", "", "Lcom/squareup/workflow1/ui/ViewFactory;", "document_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Module
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ElementsIntoSet
        public final Set<ViewFactory<?>> provideViewBindings() {
            return SetsKt__SetsKt.setOf((Object[]) new ViewFactory[]{DocumentPendingRunner.Companion, DocumentReviewRunner.Companion});
        }
    }

    @Provides
    @JvmStatic
    @ElementsIntoSet
    static Set<ViewFactory<?>> provideViewBindings() {
        return Companion.provideViewBindings();
    }
}
