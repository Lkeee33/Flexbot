package com.amazon.rabbit.android.presentation.newsfeed.strategies;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

/* JADX INFO: compiled from: HomeScreenStrategy.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\f\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H&J\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0003H&J\u0010\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0003H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/newsfeed/strategies/HomeScreenStrategy;", "", "getHomeClassForTransporter", "Ljava/lang/Class;", "getIOHomeScreen", "Landroid/app/Activity;", "getHomeScreenClass", "getActivityIntentHomeScreen", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "availableNow", "", "getHomeScreenWithFinishedDeliveriesIntent", "activity", "deliveriesFinished", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HomeScreenStrategy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String FORCE_TOGGLE_ON = "FORCE_TOGGLE_ON";
    public static final String TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE = "TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE";
    public static final String TAKE_SELFIE_INSTRUCTION_ID = "TAKE_SELFIE_INSTRUCTION_ID";
    public static final String TAKE_SELFIE_NOW = "TAKE_SELFIE_NOW";

    /* JADX INFO: compiled from: HomeScreenStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/newsfeed/strategies/HomeScreenStrategy$Companion;", "", "<init>", "()V", "FORCE_TOGGLE_ON", "", "TAKE_SELFIE_NOW", "TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE", "TAKE_SELFIE_INSTRUCTION_ID", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String FORCE_TOGGLE_ON = "FORCE_TOGGLE_ON";
        public static final String TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE = "TAKE_LIVENESS_NOW_OR_FORCE_TOGGLE";
        public static final String TAKE_SELFIE_INSTRUCTION_ID = "TAKE_SELFIE_INSTRUCTION_ID";
        public static final String TAKE_SELFIE_NOW = "TAKE_SELFIE_NOW";

        private Companion() {
        }
    }

    Intent getActivityIntentHomeScreen(Context context, boolean availableNow);

    Class<?> getHomeClassForTransporter();

    Class<? extends Activity> getHomeScreenClass();

    Intent getHomeScreenWithFinishedDeliveriesIntent(Activity activity, boolean deliveriesFinished);

    Class<? extends Activity> getIOHomeScreen();
}
