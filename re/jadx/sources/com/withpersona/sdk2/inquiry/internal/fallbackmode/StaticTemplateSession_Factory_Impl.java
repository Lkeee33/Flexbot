package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes19.dex */
@DaggerGenerated
public final class StaticTemplateSession_Factory_Impl implements StaticTemplateSession.Factory {
    public final C3228StaticTemplateSession_Factory delegateFactory;

    public StaticTemplateSession_Factory_Impl(C3228StaticTemplateSession_Factory c3228StaticTemplateSession_Factory) {
        this.delegateFactory = c3228StaticTemplateSession_Factory;
    }

    public static Provider<StaticTemplateSession.Factory> create(C3228StaticTemplateSession_Factory c3228StaticTemplateSession_Factory) {
        return InstanceFactory.create(new StaticTemplateSession_Factory_Impl(c3228StaticTemplateSession_Factory));
    }

    public static dagger.internal.Provider<StaticTemplateSession.Factory> createFactoryProvider(C3228StaticTemplateSession_Factory c3228StaticTemplateSession_Factory) {
        return InstanceFactory.create(new StaticTemplateSession_Factory_Impl(c3228StaticTemplateSession_Factory));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.fallbackmode.StaticTemplateSession.Factory
    public final StaticTemplateSession create(String str, List list) {
        return this.delegateFactory.get(list, str);
    }
}
