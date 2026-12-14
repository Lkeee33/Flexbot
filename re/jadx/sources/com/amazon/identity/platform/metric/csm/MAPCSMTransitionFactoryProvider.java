package com.amazon.identity.platform.metric.csm;

import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class MAPCSMTransitionFactoryProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MAPCSMTransitionFactory f3100a;

    /* JADX INFO: compiled from: DCP */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final MAPCSMTransitionFactoryProvider f3101a = new MAPCSMTransitionFactoryProvider();
    }

    private MAPCSMTransitionFactoryProvider() {
        getMAPCSMTransitionFactoryImpl();
    }

    public static MAPCSMTransitionFactoryProvider getInstance() {
        return b.f3101a;
    }

    private void getMAPCSMTransitionFactoryImpl() {
        try {
            Class<?> cls = Class.forName("com.amazon.csm.map.MAPCSMTransitionFactoryImpl", false, MAPCSMTransitionFactoryProvider.class.getClassLoader());
            if (cls != null) {
                this.f3100a = (MAPCSMTransitionFactory) cls.newInstance();
                o7.b("MAPCSMTransitionFactoryProvider");
            }
        } catch (ClassNotFoundException unused) {
            o7.b("MAPCSMTransitionFactoryProvider");
        } catch (IllegalAccessException unused2) {
            o7.c("MAPCSMTransitionFactoryProvider");
        } catch (InstantiationException unused3) {
            o7.c("MAPCSMTransitionFactoryProvider");
        }
    }

    public MAPCSMTransitionFactory getMAPCSMTransitionFactory() {
        return this.f3100a;
    }
}
