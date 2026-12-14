package com.amazon.rabbit.android.presentation.account;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.newsfeed.strategies.HomeScreenStrategy;
import com.amazon.rabbit.android.presentation.newsfeed.strategies.TabbedHomeScreenStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterAccountHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007J\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0007J\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/account/TransporterAccountHelper;", "", "<init>", "()V", "homeScreenStrategy", "Lcom/amazon/rabbit/android/presentation/newsfeed/strategies/HomeScreenStrategy;", "getHomeClassForTransporter", "Ljava/lang/Class;", "getHomeScreenClass", "Landroid/app/Activity;", "getHomeScreenWithFinishedDeliveriesIntent", "Landroid/content/Intent;", "activity", "deliveriesFinished", "", "getIOHomeScreen", "getActivityIntentHomeScreen", "context", "Landroid/content/Context;", "availableNow", "getSelfieIntentHomeScreen", "instructionId", "", "getSelfieLivenessIntentHomeScreen", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TransporterAccountHelper {
    public static final int $stable = 8;
    private final HomeScreenStrategy homeScreenStrategy = TabbedHomeScreenStrategy.INSTANCE;

    @Inject
    public TransporterAccountHelper() {
    }

    public final Intent getActivityIntentHomeScreen(Context context, boolean availableNow) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.homeScreenStrategy.getActivityIntentHomeScreen(context, availableNow);
    }

    public final Class<?> getHomeClassForTransporter() {
        return this.homeScreenStrategy.getHomeClassForTransporter();
    }

    public final Class<? extends Activity> getHomeScreenClass() {
        return this.homeScreenStrategy.getHomeScreenClass();
    }

    public final Intent getHomeScreenWithFinishedDeliveriesIntent(Activity activity, boolean deliveriesFinished) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.homeScreenStrategy.getHomeScreenWithFinishedDeliveriesIntent(activity, deliveriesFinished);
    }

    public final Class<? extends Activity> getIOHomeScreen() {
        return this.homeScreenStrategy.getIOHomeScreen();
    }

    public final Intent getSelfieIntentHomeScreen(Context context, String instructionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instructionId, "instructionId");
        Intent intentPutExtra = getActivityIntentHomeScreen(context, false).putExtra("TAKE_SELFIE_NOW", true).putExtra("TAKE_SELFIE_INSTRUCTION_ID", instructionId);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public final Intent getSelfieLivenessIntentHomeScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentPutExtra = getActivityIntentHomeScreen(context, false).putExtra("TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE", true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }
}
