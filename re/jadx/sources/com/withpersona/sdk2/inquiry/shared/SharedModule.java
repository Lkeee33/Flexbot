package com.withpersona.sdk2.inquiry.shared;

import com.withpersona.sdk2.inquiry.shared.coroutines.CoroutinesModule;
import com.withpersona.sdk2.inquiry.shared.image.ImageHelper;
import com.withpersona.sdk2.inquiry.shared.image.RealImageHelper;
import com.withpersona.sdk2.inquiry.shared.systemUiController.SystemUiController;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/SharedModule;", "", "Lcom/withpersona/sdk2/inquiry/shared/image/RealImageHelper;", "imageHelper", "Lcom/withpersona/sdk2/inquiry/shared/image/ImageHelper;", "(Lcom/withpersona/sdk2/inquiry/shared/image/RealImageHelper;)Lcom/withpersona/sdk2/inquiry/shared/image/ImageHelper;", "Lcom/withpersona/sdk2/inquiry/shared/RealFileHelper;", "fileHelper", "Lcom/withpersona/sdk2/inquiry/shared/FileHelper;", "(Lcom/withpersona/sdk2/inquiry/shared/RealFileHelper;)Lcom/withpersona/sdk2/inquiry/shared/FileHelper;", "Lcom/withpersona/sdk2/inquiry/shared/systemUiController/SystemUiController;", "systemUiController", "()Lcom/withpersona/sdk2/inquiry/shared/systemUiController/SystemUiController;", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module(includes = {CoroutinesModule.class})
public final class SharedModule {
    public final boolean controlNavigationBar;
    public final boolean controlStatusBar;

    public SharedModule() {
        this(true, true);
    }

    public SharedModule(boolean z2, boolean z3) {
        this.controlNavigationBar = z2;
        this.controlStatusBar = z3;
    }

    @Provides
    @Singleton
    public final FileHelper fileHelper(RealFileHelper fileHelper) {
        Intrinsics.checkNotNullParameter(fileHelper, "fileHelper");
        return fileHelper;
    }

    @Provides
    @Singleton
    public final ImageHelper imageHelper(RealImageHelper imageHelper) {
        Intrinsics.checkNotNullParameter(imageHelper, "imageHelper");
        return imageHelper;
    }

    @Provides
    @Singleton
    public final SystemUiController systemUiController() {
        return new SystemUiController(this.controlNavigationBar, this.controlStatusBar);
    }
}
