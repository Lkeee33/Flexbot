package com.amazon.rabbit.android.app.platform;

import com.amazon.rabbit.android.data.manager.ReactiveSessionRepository;
import com.amazon.rabbit.tsms.Session;
import com.amazon.safeguard.enforcement.config.TransporterSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterSessionComponent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/TransporterSessionComponent;", "", "provideTransporterSession", "Lcom/amazon/safeguard/enforcement/config/TransporterSession;", "sessionRepository", "Lcom/amazon/rabbit/android/data/manager/ReactiveSessionRepository;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransporterSessionComponent {

    /* JADX INFO: compiled from: TransporterSessionComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static TransporterSession provideTransporterSession(TransporterSessionComponent transporterSessionComponent, ReactiveSessionRepository sessionRepository) {
            Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
            return TransporterSessionComponent.super.provideTransporterSession(sessionRepository);
        }
    }

    default TransporterSession provideTransporterSession(ReactiveSessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Session value = sessionRepository.getSession().getValue();
        String str = value != null ? value.sessionId : null;
        if (str == null) {
            str = "";
        }
        return new TransporterSession(str);
    }
}
