package com.amazon.rabbit.android.deeplink.input;

import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineInputBuilder.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/input/StateMachineInputBuilder;", "Lcom/amazon/rabbit/android/deeplink/input/DeepLinkInputBuilder;", "Lcom/google/gson/JsonObject;", "getStateMachineName", "", "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineInputBuilder extends DeepLinkInputBuilder<JsonObject> {

    /* JADX INFO: compiled from: StateMachineInputBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static JsonObject getInput(StateMachineInputBuilder stateMachineInputBuilder, Map<String, String> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return StateMachineInputBuilder.access$getInput$jd(stateMachineInputBuilder, (Map) params);
        }

        @Deprecated
        public static JsonObject getInput(StateMachineInputBuilder stateMachineInputBuilder, Map<String, String> params, String path) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            return StateMachineInputBuilder.access$getInput$jd(stateMachineInputBuilder, (Map) params, path);
        }
    }

    static /* synthetic */ JsonObject access$getInput$jd(StateMachineInputBuilder stateMachineInputBuilder, Map map) {
        return (JsonObject) super.getInput(map);
    }

    static /* synthetic */ JsonObject access$getInput$jd(StateMachineInputBuilder stateMachineInputBuilder, Map map, String str) {
        return (JsonObject) super.getInput(map, str);
    }

    String getStateMachineName();
}
