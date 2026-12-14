package com.amazon.rabbit.activityhub.standingsV3.details;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.utils.AndroidUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingDetailsViewV3.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R&\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/details/YDBIssueCenterLauncher;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "entryPoint", "", "launchIssueCenter", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/Function2;", "issueCenterLauncher", "Lkotlin/jvm/functions/Function2;", "getIssueCenterLauncher", "()Lkotlin/jvm/functions/Function2;", "setIssueCenterLauncher", "(Lkotlin/jvm/functions/Function2;)V", "deeplinkIssueCenterLauncher", "ISSUE_CENTER_URL", "Ljava/lang/String;", "ENTRY_POINT", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class YDBIssueCenterLauncher {
    private static final String ENTRY_POINT = "entryPoint";
    private static final String ISSUE_CENTER_URL = "https://internal.flex.amazon.com/issue_center";
    private static Function2<? super Context, ? super String, Unit> issueCenterLauncher;
    public static final YDBIssueCenterLauncher INSTANCE = new YDBIssueCenterLauncher();
    private static final Function2<Context, String, Unit> deeplinkIssueCenterLauncher = new YDBIssueCenterLauncher$$ExternalSyntheticLambda0();
    public static final int $stable = 8;

    private YDBIssueCenterLauncher() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deeplinkIssueCenterLauncher$lambda$0(Context context, String entryPoint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        String string = Uri.parse(ISSUE_CENTER_URL).buildUpon().appendQueryParameter("entryPoint", entryPoint).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AndroidUtils.INSTANCE.startWebIntent(string, context);
        return Unit.INSTANCE;
    }

    public final Function2<Context, String, Unit> getIssueCenterLauncher() {
        return issueCenterLauncher;
    }

    public final void launchIssueCenter(Context context, String entryPoint) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Function2 function2 = issueCenterLauncher;
        if (function2 == null) {
            function2 = deeplinkIssueCenterLauncher;
        }
        function2.invoke(context, entryPoint);
    }

    public final void setIssueCenterLauncher(Function2<? super Context, ? super String, Unit> function2) {
        issueCenterLauncher = function2;
    }
}
