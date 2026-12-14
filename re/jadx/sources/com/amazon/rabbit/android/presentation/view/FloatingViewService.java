package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline1;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.SharedMetricKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rabbit.lapin.compose.meridian.MRadioButtonKt$$ExternalSyntheticLambda0;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.ArrayList;
import javax.inject.Inject;
import jp.co.recruit_lifestyle.android.floatingview.FloatingView;
import jp.co.recruit_lifestyle.android.floatingview.FloatingViewListener;
import jp.co.recruit_lifestyle.android.floatingview.FloatingViewManager;
import jp.co.recruit_lifestyle.android.floatingview.FullscreenObserverView;
import jp.co.recruit_lifestyle.android.floatingview.TrashView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatingViewService.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0003J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\"\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J \u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0016J\u0014\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/FloatingViewService;", "Landroid/app/Service;", "Ljp/co/recruit_lifestyle/android/floatingview/FloatingViewListener;", "<init>", "()V", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "getMobileAnalyticsHelper$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "setMobileAnalyticsHelper$RabbitAndroidCommon_release", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "successIntent", "Landroid/content/Intent;", "floatingViewManager", "Ljp/co/recruit_lifestyle/android/floatingview/FloatingViewManager;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onCreate", "", "handleStart", "onAppIconClick", "recordFloatingIconClickMetric", "recordFloatingIconShownMetric", "onStartCommand", "", "intent", "flags", "startId", "onFinishFloatingView", "onDestroy", "onTouchFinished", "isFinishing", "", "x", "y", "onBind", "Landroid/os/IBinder;", "Companion", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FloatingViewService extends Service implements FloatingViewListener {
    private static final String RETURN_TO_ACTIVITY_ON_SUCCESS = "com.amazon.rabbit.services.FloatingViewService.RETURN_TO_ACTIVITY_ON_SUCCESS";
    private Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
    private FloatingViewManager floatingViewManager;

    @Inject
    public MobileAnalyticsHelper mobileAnalyticsHelper;
    private Intent successIntent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: FloatingViewService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/FloatingViewService$Companion;", "", "<init>", "()V", "RETURN_TO_ACTIVITY_ON_SUCCESS", "", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "returnHomeIntent", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent newIntent(Context context, Intent returnHomeIntent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(returnHomeIntent, "returnHomeIntent");
            Intent intent = new Intent(context, (Class<?>) FloatingViewService.class);
            intent.putExtra(FloatingViewService.RETURN_TO_ACTIVITY_ON_SUCCESS, returnHomeIntent);
            return intent;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void handleStart() {
        FloatingViewManager floatingViewManager = null;
        RLog.i("FloatingViewService", "handleStart", (Throwable) null);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_floating_widget, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        relativeLayout.setOnClickListener(new MRadioButtonKt$$ExternalSyntheticLambda0(this, 4));
        FloatingViewManager floatingViewManager2 = new FloatingViewManager(this, this);
        this.floatingViewManager = floatingViewManager2;
        floatingViewManager2.mTrashView.mFixedTrashIconView.setImageResource(R.drawable.rabbit_icon_close);
        FloatingViewManager.Options options = new FloatingViewManager.Options();
        options.moveDirection = 5;
        FloatingViewManager floatingViewManager3 = this.floatingViewManager;
        if (floatingViewManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatingViewManager");
        } else {
            floatingViewManager = floatingViewManager3;
        }
        WindowManager windowManager = floatingViewManager.mWindowManager;
        TrashView trashView = floatingViewManager.mTrashView;
        ArrayList<FloatingView> arrayList = floatingViewManager.mFloatingViewList;
        boolean zIsEmpty = arrayList.isEmpty();
        FloatingView floatingView = new FloatingView(floatingViewManager.mContext);
        floatingView.mInitX = Integer.MIN_VALUE;
        floatingView.mInitY = Integer.MIN_VALUE;
        floatingView.mOnTouchListener = floatingViewManager;
        floatingView.mShape = 1.0f;
        floatingView.mMoveDirection = options.moveDirection;
        floatingView.mUsePhysics = true;
        floatingView.mAnimateInitialMove = true;
        floatingView.mSafeInsetRect.set(floatingViewManager.mSafeInsetRect);
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        floatingView.addView(relativeLayout);
        if (floatingViewManager.mDisplayMode == 2) {
            floatingView.setVisibility(8);
        }
        arrayList.add(floatingView);
        trashView.mTrashViewListener = floatingViewManager;
        windowManager.addView(floatingView, floatingView.mParams);
        if (zIsEmpty) {
            FullscreenObserverView fullscreenObserverView = floatingViewManager.mFullscreenObserverView;
            windowManager.addView(fullscreenObserverView, fullscreenObserverView.mParams);
            floatingViewManager.mTargetFloatingView = floatingView;
        } else {
            try {
                floatingViewManager.mWindowManager.removeViewImmediate(trashView);
            } catch (IllegalArgumentException unused) {
            }
        }
        windowManager.addView(trashView, trashView.mParams);
        recordFloatingIconShownMetric();
    }

    @JvmStatic
    public static final Intent newIntent(Context context, Intent intent) {
        return INSTANCE.newIntent(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAppIconClick() {
        FloatingViewManager floatingViewManager = null;
        RLog.i("FloatingViewService", "onAppIconClick", (Throwable) null);
        recordFloatingIconClickMetric();
        Intent intent = this.successIntent;
        if (intent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("successIntent");
            intent = null;
        }
        intent.addFlags(268435456);
        startActivity(intent);
        FloatingViewManager floatingViewManager2 = this.floatingViewManager;
        if (floatingViewManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floatingViewManager");
        } else {
            floatingViewManager = floatingViewManager2;
        }
        floatingViewManager.removeAllViewToWindow();
    }

    private final void recordFloatingIconClickMetric() {
        MobileAnalyticsHelper mobileAnalyticsHelper$RabbitAndroidCommon_release = getMobileAnalyticsHelper$RabbitAndroidCommon_release();
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_TAPPED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, SharedMetricKeys.FLOATING_BACK_TO_RABBIT_BUTTON);
        mobileAnalyticsHelper$RabbitAndroidCommon_release.record(rabbitMetric);
    }

    private final void recordFloatingIconShownMetric() {
        MobileAnalyticsHelper mobileAnalyticsHelper$RabbitAndroidCommon_release = getMobileAnalyticsHelper$RabbitAndroidCommon_release();
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.APP_RENDERED_UI_ELEMENT);
        rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, SharedMetricKeys.FLOATING_BACK_TO_RABBIT_BUTTON);
        mobileAnalyticsHelper$RabbitAndroidCommon_release.record(rabbitMetric);
    }

    public final MobileAnalyticsHelper getMobileAnalyticsHelper$RabbitAndroidCommon_release() {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        if (mobileAnalyticsHelper != null) {
            return mobileAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mobileAnalyticsHelper");
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DaggerAndroid.inject(this);
        this.activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.amazon.rabbit.android.presentation.view.FloatingViewService.onCreate.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                FloatingViewService.this.stopSelf();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
        getApplication().registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.activityLifecycleCallbacks;
        if (activityLifecycleCallbacks != null) {
            getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        super.onDestroy();
        FloatingViewManager floatingViewManager = this.floatingViewManager;
        if (floatingViewManager != null) {
            if (floatingViewManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatingViewManager");
                floatingViewManager = null;
            }
            floatingViewManager.removeAllViewToWindow();
        }
    }

    @Override // jp.co.recruit_lifestyle.android.floatingview.FloatingViewListener
    public void onFinishFloatingView() {
        stopSelf();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if ((intent != null ? (Intent) intent.getParcelableExtra(RETURN_TO_ACTIVITY_ON_SUCCESS) : null) != null) {
            Parcelable parcelableExtra = intent.getParcelableExtra(RETURN_TO_ACTIVITY_ON_SUCCESS);
            Intrinsics.checkNotNull(parcelableExtra);
            this.successIntent = (Intent) parcelableExtra;
        }
        F$$ExternalSyntheticOutline1.m(startId, "onStartCommand startId: ", "FloatingViewService", null);
        if (startId != 1) {
            return 2;
        }
        handleStart();
        return super.onStartCommand(intent, flags, startId);
    }

    @Override // jp.co.recruit_lifestyle.android.floatingview.FloatingViewListener
    public void onTouchFinished(boolean isFinishing, int x2, int y2) {
    }

    public final void setMobileAnalyticsHelper$RabbitAndroidCommon_release(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "<set-?>");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }
}
