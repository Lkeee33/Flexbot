package com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SingpassCallbackRoute.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/singpass/SingpassCallbackRoute;", "", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "", RabbitGeoStudioLaunchContext.PARAM_PATH, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getHost", "()Ljava/lang/String;", "getPath", "ONBOARDING", "POST_ONBOARDING", "NOTIFICATION", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SingpassCallbackRoute {
    ONBOARDING("internal.flex.amazon.com", "/flex-onboarding/singpass-onboarding-callback"),
    POST_ONBOARDING("internal.flex.amazon.com", "/flex-onboarding/singpass-postonboarding-callback"),
    NOTIFICATION("internal.flex.amazon.com", "/flex-onboarding/singpass-notification-callback");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String host;
    private final String path;

    SingpassCallbackRoute(String str, String str2) {
        this.host = str;
        this.path = str2;
    }

    public static EnumEntries<SingpassCallbackRoute> getEntries() {
        return $ENTRIES;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getPath() {
        return this.path;
    }
}
