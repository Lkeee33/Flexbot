package com.amazon.rabbit.android.deeplink.handler;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.material3.internal.ChildSemanticsNode$$ExternalSyntheticLambda1;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.google.gson.JsonElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DeepLinkHandler.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u001a\b\u0002\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/handler/DeepLinkHandler;", "", "handle", "", "params", "", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "activity", "Landroidx/appcompat/app/AppCompatActivity;", "completion", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/google/gson/JsonElement;", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeepLinkHandler {

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void handle$default(DeepLinkHandler deepLinkHandler, Map map, String str, AppCompatActivity appCompatActivity, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handle");
        }
        if ((i2 & 8) != 0) {
            function1 = new ChildSemanticsNode$$ExternalSyntheticLambda1(1);
        }
        deepLinkHandler.handle(map, str, appCompatActivity, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Unit handle$lambda$0(Result result) {
        return Unit.INSTANCE;
    }

    void handle(Map<String, String> params, String path, AppCompatActivity activity, Function1<? super Result<? extends JsonElement>, Unit> completion);
}
