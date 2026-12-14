package com.withpersona.sdk2.inquiry.internal.integrity;

import dagger.Binds;
import dagger.Module;

/* JADX INFO: compiled from: PlayIntegrityModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public interface PlayIntegrityModule {
    @Binds
    StandardIntegrityManagerFactory standardIntegrityManagerFactory(RealStandardIntegrityManagerFactory realStandardIntegrityManagerFactory);
}
