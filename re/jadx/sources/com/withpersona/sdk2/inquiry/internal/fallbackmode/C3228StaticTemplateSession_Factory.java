package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.lifecycle.SavedStateHandle;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.StaticTemplateSession_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C3228StaticTemplateSession_Factory {
    private final Provider<SavedStateHandle> savedStateHandleProvider;

    private C3228StaticTemplateSession_Factory(Provider<SavedStateHandle> provider) {
        this.savedStateHandleProvider = provider;
    }

    public static C3228StaticTemplateSession_Factory create(Provider<SavedStateHandle> provider) {
        return new C3228StaticTemplateSession_Factory(provider);
    }

    public static StaticTemplateSession newInstance(List<? extends NextStep> list, String str, SavedStateHandle savedStateHandle) {
        return new StaticTemplateSession(list, str, savedStateHandle);
    }

    public StaticTemplateSession get(List<? extends NextStep> list, String str) {
        return newInstance(list, str, this.savedStateHandleProvider.get());
    }
}
