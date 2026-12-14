package com.amazon.rabbit.flexOnboardingRabbitAndroid.deeplink;

import a.x$$ExternalSyntheticLambda31;
import android.content.Context;
import android.content.Intent;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: FlexOnboardingCallbackInputBuilder.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016J&\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/deeplink/FlexOnboardingCallbackInputBuilder;", "Lcom/amazon/rabbit/android/deeplink/input/ActivityInputBuilder;", "onboardingActivityClass", "", "cspAccountActivityClass", "instructionActivityClass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInput", "Landroid/content/Intent;", "params", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "context", "Landroid/content/Context;", "Companion", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlexOnboardingCallbackInputBuilder implements ActivityInputBuilder {
    public static final String CSP_ACCOUNT_ACTIVITY_KEY = "FlexOnboarding.cspAccountActivityClass";
    public static final String EXTRA_CALLBACK_PATH = "flex_onboarding_callback_path";
    public static final String INSTRUCTION_ACTIVITY_KEY = "FlexOnboarding.instructionActivityClass";
    private static final String NOTIFICATION_CALLBACK_SEGMENT = "singpass-notification-callback";
    public static final String ONBOARDING_ACTIVITY_KEY = "FlexOnboarding.onboardingActivityClass";
    private static final String ONBOARDING_CALLBACK_SEGMENT = "singpass-onboarding-callback";
    private final String cspAccountActivityClass;
    private final String instructionActivityClass;
    private final String onboardingActivityClass;

    @Inject
    public FlexOnboardingCallbackInputBuilder(@Named(ONBOARDING_ACTIVITY_KEY) String onboardingActivityClass, @Named(CSP_ACCOUNT_ACTIVITY_KEY) String cspAccountActivityClass, @Named(INSTRUCTION_ACTIVITY_KEY) String instructionActivityClass) {
        Intrinsics.checkNotNullParameter(onboardingActivityClass, "onboardingActivityClass");
        Intrinsics.checkNotNullParameter(cspAccountActivityClass, "cspAccountActivityClass");
        Intrinsics.checkNotNullParameter(instructionActivityClass, "instructionActivityClass");
        this.onboardingActivityClass = onboardingActivityClass;
        this.cspAccountActivityClass = cspAccountActivityClass;
        this.instructionActivityClass = instructionActivityClass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getInput$lambda$0(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Exif$$ExternalSyntheticOutline0.m(URLEncoder.encode((String) it.getKey(), "UTF-8"), "=", URLEncoder.encode((String) it.getValue(), "UTF-8"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ Intent getInput(Map<String, String> map) {
        return (Intent) super.getInput(map);
    }

    @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
    public /* bridge */ Intent getInput(Map<String, String> map, Context context) {
        return super.getInput(map, context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public Intent getInput(Map<String, String> params, String path) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        throw new UnsupportedOperationException("Use getInput with context parameter");
    }

    @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
    public Intent getInput(Map<String, String> params, String path, Context context) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(params.entrySet(), "&", null, null, 0, null, new x$$ExternalSyntheticLambda31(6), 30, null);
        String strM = strJoinToString$default.length() > 0 ? Exif$$ExternalSyntheticOutline0.m(path, ProfilerCategory.UNKNOWN, strJoinToString$default) : path;
        if (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) ONBOARDING_CALLBACK_SEGMENT, false, 2, (Object) null)) {
            str = this.onboardingActivityClass;
        } else {
            str = StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) NOTIFICATION_CALLBACK_SEGMENT, false, 2, (Object) null) ? this.instructionActivityClass : this.cspAccountActivityClass;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), str);
        intent.addFlags(603979776);
        intent.putExtra(EXTRA_CALLBACK_PATH, strM);
        return intent;
    }

    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ /* synthetic */ Intent getInput(Map map) {
        return getInput((Map<String, String>) map);
    }

    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ /* synthetic */ Intent getInput(Map map, String str) {
        return getInput((Map<String, String>) map, str);
    }
}
