package com.amazon.rabbit.android.deeplink.input;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityInputBuilder.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J.\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/input/ActivityInputBuilder;", "Lcom/amazon/rabbit/android/deeplink/input/DeepLinkInputBuilder;", "Landroid/content/Intent;", "getInput", "params", "", "", "context", "Landroid/content/Context;", RabbitGeoStudioLaunchContext.PARAM_PATH, "RabbitDeepLinking-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ActivityInputBuilder extends DeepLinkInputBuilder<Intent> {

    /* JADX INFO: compiled from: ActivityInputBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Intent getInput(ActivityInputBuilder activityInputBuilder, Map<String, String> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return ActivityInputBuilder.access$getInput$jd(activityInputBuilder, (Map) params);
        }

        @Deprecated
        public static Intent getInput(ActivityInputBuilder activityInputBuilder, Map<String, String> params, Context context) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            return ActivityInputBuilder.super.getInput(params, context);
        }

        @Deprecated
        public static Intent getInput(ActivityInputBuilder activityInputBuilder, Map<String, String> params, String path) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            return ActivityInputBuilder.access$getInput$jd(activityInputBuilder, (Map) params, path);
        }

        @Deprecated
        public static Intent getInput(ActivityInputBuilder activityInputBuilder, Map<String, String> params, String path, Context context) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(context, "context");
            return ActivityInputBuilder.super.getInput(params, path, context);
        }
    }

    static /* synthetic */ Intent access$getInput$jd(ActivityInputBuilder activityInputBuilder, Map map) {
        return (Intent) super.getInput(map);
    }

    static /* synthetic */ Intent access$getInput$jd(ActivityInputBuilder activityInputBuilder, Map map, String str) {
        return (Intent) super.getInput((Map<String, String>) map, str);
    }

    default Intent getInput(Map<String, String> params, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        throw new UnsupportedOperationException();
    }

    default Intent getInput(Map<String, String> params, String path, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        return getInput(params, context);
    }
}
