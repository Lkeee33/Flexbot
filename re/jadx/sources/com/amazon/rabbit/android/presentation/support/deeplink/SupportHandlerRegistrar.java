package com.amazon.rabbit.android.presentation.support.deeplink;

import androidx.compose.runtime.internal.StabilityInferred;
import b.N$$ExternalSyntheticLambda5;
import com.amazon.rabbit.android.deeplink.handler.DeepLinkHandlerRegistry;
import com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SupportHandlerRegistrar.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/deeplink/SupportHandlerRegistrar;", "Lcom/amazon/rabbit/android/deeplink/handler/HandlerRegistrar;", "<init>", "()V", "record", "", "handlerRegistry", "Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SupportHandlerRegistrar implements HandlerRegistrar {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String INTENT_ID_KEY = "intent";
    public static final String SOURCE_EMAIL_AUTO_REPLY = "email_auto_reply";
    public static final String SOURCE_KEY = "source";
    public static final String SOURCE_STATION_QR_CODE = "station_qr_code";
    public static final String SOURCE_WEB_SUPPORT_PAGE = "web_support_page";
    public static final String SUPPORT_PATH = "/support";

    /* JADX INFO: compiled from: SupportHandlerRegistrar.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/support/deeplink/SupportHandlerRegistrar$Companion;", "", "<init>", "()V", "SUPPORT_PATH", "", "SOURCE_KEY", "INTENT_ID_KEY", "SOURCE_EMAIL_AUTO_REPLY", "SOURCE_STATION_QR_CODE", "SOURCE_WEB_SUPPORT_PAGE", "resolveIngressPoint", "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "source", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SDSIngressPoint resolveIngressPoint(String source) {
            if (source == null) {
                return null;
            }
            int iHashCode = source.hashCode();
            if (iHashCode == -338375670) {
                if (source.equals(SupportHandlerRegistrar.SOURCE_WEB_SUPPORT_PAGE)) {
                    return SDSIngressPoint.DEEPLINK_WEB_SUPPORT_PAGE;
                }
                return null;
            }
            if (iHashCode == -211601088) {
                if (source.equals(SupportHandlerRegistrar.SOURCE_STATION_QR_CODE)) {
                    return SDSIngressPoint.DEEPLINK_STATION_QR_CODE;
                }
                return null;
            }
            if (iHashCode == 655951069 && source.equals(SupportHandlerRegistrar.SOURCE_EMAIL_AUTO_REPLY)) {
                return SDSIngressPoint.DEEPLINK_EMAIL_AUTO_REPLY;
            }
            return null;
        }
    }

    @Inject
    public SupportHandlerRegistrar() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean record$lambda$0() {
        return true;
    }

    @Override // com.amazon.rabbit.android.deeplink.handler.HandlerRegistrar
    public void record(DeepLinkHandlerRegistry handlerRegistry) {
        Intrinsics.checkNotNullParameter(handlerRegistry, "handlerRegistry");
        handlerRegistry.register(new SupportInputBuilder(), SUPPORT_PATH, new N$$ExternalSyntheticLambda5(6));
    }
}
