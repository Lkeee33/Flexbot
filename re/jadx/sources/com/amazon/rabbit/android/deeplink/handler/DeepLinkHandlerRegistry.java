package com.amazon.rabbit.android.deeplink.handler;

import androidx.compose.foundation.IndicationKt$$ExternalSyntheticLambda0;
import com.amazon.maps.visualnav.poi.PoiManagerImpl$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DeepLinkHandlerRegistry.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandlerRegistry;", "", "register", "", "inputBuilder", "Lcom/amazon/rabbit/android/deeplink/input/DeepLinkInputBuilder;", "identifier", "", "condition", "Lkotlin/Function0;", "", "handler", "Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandler;", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeepLinkHandlerRegistry {

    /* JADX INFO: compiled from: DeepLinkHandlerRegistry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void register$default(DeepLinkHandlerRegistry deepLinkHandlerRegistry, DeepLinkHandler deepLinkHandler, String str, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i2 & 4) != 0) {
            function0 = new IndicationKt$$ExternalSyntheticLambda0(5);
        }
        deepLinkHandlerRegistry.register(deepLinkHandler, str, (Function0<Boolean>) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void register$default(DeepLinkHandlerRegistry deepLinkHandlerRegistry, DeepLinkInputBuilder deepLinkInputBuilder, String str, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i2 & 4) != 0) {
            function0 = new PoiManagerImpl$$ExternalSyntheticLambda0(6);
        }
        deepLinkHandlerRegistry.register((DeepLinkInputBuilder<? extends Object>) deepLinkInputBuilder, str, (Function0<Boolean>) function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean register$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean register$lambda$1() {
        return true;
    }

    DeepLinkHandler handler(String identifier);

    void register(DeepLinkHandler handler, String identifier, Function0<Boolean> condition);

    void register(DeepLinkInputBuilder<? extends Object> inputBuilder, String identifier, Function0<Boolean> condition);
}
