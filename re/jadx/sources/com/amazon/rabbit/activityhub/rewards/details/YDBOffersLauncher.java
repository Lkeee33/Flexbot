package com.amazon.rabbit.activityhub.rewards.details;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YDBOffersLauncher.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0006R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/details/YDBOffersLauncher;", "", "<init>", "()V", "offersLauncher", "Lkotlin/Function1;", "Landroid/content/Context;", "", "getOffersLauncher", "()Lkotlin/jvm/functions/Function1;", "setOffersLauncher", "(Lkotlin/jvm/functions/Function1;)V", "launchOffers", "context", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class YDBOffersLauncher {
    private static Function1<? super Context, Unit> offersLauncher;
    public static final YDBOffersLauncher INSTANCE = new YDBOffersLauncher();
    public static final int $stable = 8;

    private YDBOffersLauncher() {
    }

    public final Function1<Context, Unit> getOffersLauncher() {
        return offersLauncher;
    }

    public final void launchOffers(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Function1<? super Context, Unit> function1 = offersLauncher;
        if (function1 != null) {
            function1.invoke(context);
        } else {
            RLog.i("YDBOffersLauncher", "No offers launcher installed; ignoring offers navigation", (Throwable) null);
        }
    }

    public final void setOffersLauncher(Function1<? super Context, Unit> function1) {
        offersLauncher = function1;
    }
}
