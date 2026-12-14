package com.amazon.rabbit.androidPokedexLibrary.statemachine.preparedeeplink;

import com.amazon.rabbit.android.startup.base.StartupStateMachineLaunchActivity;
import com.amazon.rabbit.androidPokedexLibrary.deeplink.LearningPortalDeepLinkPaths;
import com.google.gson.JsonElement;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeepLinkRequestHelper.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/preparedeeplink/DeepLinkRequestHelper;", "", "<init>", "()V", "getReceivedDeepLinkType", "", StartupStateMachineLaunchActivity.DEEP_LINK, "Lcom/google/gson/JsonElement;", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeepLinkRequestHelper {
    public static final DeepLinkRequestHelper INSTANCE = new DeepLinkRequestHelper();

    private DeepLinkRequestHelper() {
    }

    public final String getReceivedDeepLinkType(JsonElement deepLink) {
        if (deepLink != null && deepLink.isJsonObject()) {
            JsonElement jsonElement = deepLink.getAsJsonObject().get(LearningPortalDeepLinkPaths.ARTICLE);
            if (jsonElement != null && jsonElement.getAsJsonObject() != null) {
                return LearningPortalDeepLinkPaths.ARTICLE;
            }
            JsonElement jsonElement2 = deepLink.getAsJsonObject().get("category");
            if (jsonElement2 != null && jsonElement2.getAsJsonObject() != null) {
                return "category";
            }
            JsonElement jsonElement3 = deepLink.getAsJsonObject().get(LearningPortalDeepLinkPaths.LEARNING_OBJECT);
            if (jsonElement3 != null && jsonElement3.getAsJsonObject() != null) {
                return LearningPortalDeepLinkPaths.LEARNING_OBJECT;
            }
            JsonElement jsonElement4 = deepLink.getAsJsonObject().get(LearningPortalDeepLinkPaths.HOME);
            if (jsonElement4 != null && jsonElement4.getAsJsonObject() != null) {
                return LearningPortalDeepLinkPaths.HOME;
            }
        }
        return null;
    }
}
