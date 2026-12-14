package com.amazon.rabbit.android.presentation.core;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.onroad.presentation.selectexceptionreason.ExceptionLaunchingScreen;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.alert.dialog.OptionsInfo;
import com.amazon.rabbit.android.presentation.reason.OperationAttribute;
import com.amazon.rabbit.android.shared.SDSIngressPoint;
import com.amazon.rabbit.android.shared.view.OptionStatus;
import com.amazon.rabbit.android.shared.view.Toolbar;
import com.amazon.rds.icon.RDSIcon;
import com.facebook.common.util.UriUtil;
import com.google.common.base.MoreObjects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelpOptions.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u0000 <2\u00020\u0001:\u0001<B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\u0010\u0010$\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 J&\u0010%\u001a\u00020\u001a2\u001e\u0010&\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000fJ\u0014\u0010'\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\"J\u0010\u0010*\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,J\u000e\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/J\u0012\u00100\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u00010)H&J\u001c\u00100\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u00010)2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\"J\u0006\u00106\u001a\u00020\u0018J\u0006\u00107\u001a\u00020\u0018J\u001e\u00108\u001a\u0004\u0018\u00010)2\b\u00109\u001a\u0004\u0018\u00010)2\b\b\u0001\u0010:\u001a\u00020;H\u0002R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00038\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u000b8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/amazon/rabbit/android/presentation/core/HelpOptions;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)V", "mActivity", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "mOptionsList", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/presentation/alert/dialog/OptionsInfo;", "Lkotlin/collections/ArrayList;", "mOptionHandler", "Lcom/amazon/rabbit/android/presentation/core/LegacyHelpOptionHandler;", "mOptions", "Ljava/lang/ref/WeakReference;", "Lcom/amazon/rabbit/android/presentation/core/OptionsDialog;", "mOptionHandlerFactory", "Lcom/amazon/rabbit/android/presentation/core/LegacyHelpOptionHandler$Factory;", "showHelpOptions", "", "hideHelpOptions", "", "setStopKeysAndSubstopKeys", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "setStopAndSubstops", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "setStop", "setOptionsList", "optionsList", "setTrIds", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "setOperationAttribute", "operationAttribute", "Lcom/amazon/rabbit/android/presentation/reason/OperationAttribute;", "setSdsIngressPoint", "sdsIngressPoint", "Lcom/amazon/rabbit/android/shared/SDSIngressPoint;", "onHelpOptionsMenuItemSelected", "tag", "exceptionLaunchingScreen", "Lcom/amazon/rabbit/android/onroad/presentation/selectexceptionreason/ExceptionLaunchingScreen;", "toToolbarHelpOptions", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "hasTextCustomerOption", "hasTextSWAShipperOption", "getOptionInfoString", "value", UriUtil.LOCAL_RESOURCE_SCHEME, "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class HelpOptions {
    protected FragmentActivity mActivity;
    protected FragmentManager mFragmentManager;
    protected LegacyHelpOptionHandler mOptionHandler;

    @Inject
    public LegacyHelpOptionHandler.Factory mOptionHandlerFactory;
    public WeakReference<OptionsDialog> mOptions;
    protected ArrayList<OptionsInfo> mOptionsList;
    public static final int $stable = 8;
    private static final String TAG = "HelpOptions";

    public HelpOptions(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.mActivity = fragment.getActivity();
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.mFragmentManager = childFragmentManager;
        this.mOptionsList = new ArrayList<>();
        DaggerAndroid.inject(this);
        LegacyHelpOptionHandler.Factory factory = this.mOptionHandlerFactory;
        Intrinsics.checkNotNull(factory);
        FragmentActivity fragmentActivity = this.mActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        this.mOptionHandler = factory.create(fragmentActivity, fragment, this.mFragmentManager);
    }

    public HelpOptions(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivity = activity;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.mFragmentManager = supportFragmentManager;
        this.mOptionsList = new ArrayList<>();
        DaggerAndroid.inject(this);
        LegacyHelpOptionHandler.Factory factory = this.mOptionHandlerFactory;
        Intrinsics.checkNotNull(factory);
        FragmentActivity fragmentActivity = this.mActivity;
        Intrinsics.checkNotNull(fragmentActivity);
        this.mOptionHandler = factory.create(fragmentActivity, null, this.mFragmentManager);
    }

    private final String getOptionInfoString(String value, @StringRes int res) {
        FragmentActivity fragmentActivity;
        if (value != null) {
            return value;
        }
        if (res == 0 || (fragmentActivity = this.mActivity) == null) {
            return null;
        }
        Intrinsics.checkNotNull(fragmentActivity);
        return fragmentActivity.getString(res);
    }

    public final boolean hasTextCustomerOption() {
        ArrayList<OptionsInfo> arrayList = this.mOptionsList;
        if (arrayList == null) {
            return false;
        }
        for (OptionsInfo optionsInfo : arrayList) {
            if (Intrinsics.areEqual("TextCustomer", optionsInfo != null ? optionsInfo.tag : null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasTextSWAShipperOption() {
        ArrayList<OptionsInfo> arrayList = this.mOptionsList;
        if (arrayList == null) {
            return false;
        }
        for (OptionsInfo optionsInfo : arrayList) {
            if (Intrinsics.areEqual("TextSWAShipper", optionsInfo != null ? optionsInfo.tag : null)) {
                return true;
            }
        }
        return false;
    }

    public void hideHelpOptions() {
        DialogFragment dialogFragment = (DialogFragment) this.mFragmentManager.findFragmentByTag(OptionsDialog.TAG);
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    public abstract void onHelpOptionsMenuItemSelected(String tag);

    public void onHelpOptionsMenuItemSelected(String tag, ExceptionLaunchingScreen exceptionLaunchingScreen) {
        throw new IllegalStateException("Missing HelpOptionMenu implementation");
    }

    public final void setOperationAttribute(OperationAttribute operationAttribute) {
        LegacyHelpOptionHandler legacyHelpOptionHandler = this.mOptionHandler;
        Intrinsics.checkNotNull(operationAttribute);
        legacyHelpOptionHandler.setOperationAttribute(operationAttribute);
    }

    public final void setOptionsList(ArrayList<OptionsInfo> optionsList) {
        String str = TAG;
        ArrayList arrayList = null;
        if (optionsList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(optionsList, 10));
            for (OptionsInfo optionsInfo : optionsList) {
                arrayList2.add(optionsInfo != null ? optionsInfo.tag : null);
            }
            arrayList = arrayList2;
        }
        RLog.i(str, "Setting help options: %s", arrayList);
        this.mOptionsList = optionsList;
        if (this.mActivity instanceof BaseActivityWithHelpOptions) {
            if (optionsList == null || optionsList.isEmpty()) {
                FragmentActivity fragmentActivity = this.mActivity;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.core.BaseActivityWithHelpOptions");
                ((BaseActivityWithHelpOptions) fragmentActivity).setIsCurrentOptionsListEmpty(true);
            } else {
                FragmentActivity fragmentActivity2 = this.mActivity;
                Intrinsics.checkNotNull(fragmentActivity2, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.core.BaseActivityWithHelpOptions");
                ((BaseActivityWithHelpOptions) fragmentActivity2).setIsCurrentOptionsListEmpty(false);
            }
        }
    }

    public final void setSdsIngressPoint(SDSIngressPoint sdsIngressPoint) {
        Intrinsics.checkNotNullParameter(sdsIngressPoint, "sdsIngressPoint");
        this.mOptionHandler.setSdsIngressPoint(sdsIngressPoint);
    }

    public final void setStop(Stop stop) {
        if (stop == null || stop.getSubstops().isEmpty()) {
            this.mOptionHandler.setPrimaryStop(stop);
        } else {
            setStopAndSubstops(stop, stop.getSubstops());
        }
    }

    public final void setStopAndSubstops(Stop stop, List<Substop> substops) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        this.mOptionHandler.setPrimaryStop(stop);
        LegacyHelpOptionHandler legacyHelpOptionHandler = this.mOptionHandler;
        Object objFirstNonNull = MoreObjects.firstNonNull(substops, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(objFirstNonNull, "firstNonNull(...)");
        legacyHelpOptionHandler.setSubstops((List) objFirstNonNull);
    }

    public final void setStopKeysAndSubstopKeys(StopKeysAndSubstopKeys stopKeysAndSubstopKeys) {
        this.mOptionHandler.setStopKeysAndSubstopKeys(stopKeysAndSubstopKeys);
    }

    public final void setTrIds(List<String> trIds) {
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        LegacyHelpOptionHandler legacyHelpOptionHandler = this.mOptionHandler;
        Object objFirstNonNull = MoreObjects.firstNonNull(trIds, CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(objFirstNonNull, "firstNonNull(...)");
        legacyHelpOptionHandler.setTrIds((List) objFirstNonNull);
    }

    public final boolean showHelpOptions() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity instanceof BaseActivity) {
            Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.core.BaseActivity");
            if (((BaseActivity) fragmentActivity).mActivityPaused) {
                return false;
            }
        }
        try {
            FragmentManager fragmentManager = this.mFragmentManager;
            String str = OptionsDialog.TAG;
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.mFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag).commit();
            }
            WeakReference<OptionsDialog> weakReference = new WeakReference<>(OptionsDialog.newInstance(this.mOptionsList));
            this.mOptions = weakReference;
            Intrinsics.checkNotNull(weakReference);
            OptionsDialog optionsDialog = weakReference.get();
            if (optionsDialog == null) {
                return true;
            }
            optionsDialog.show(this.mFragmentManager, str);
            return true;
        } catch (IllegalStateException e2) {
            RLog.e(TAG, e2.getMessage());
            return false;
        }
    }

    public final List<Toolbar.HelpOption> toToolbarHelpOptions() {
        if (this.mOptionsList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<OptionsInfo> arrayList2 = this.mOptionsList;
        if (arrayList2 != null) {
            for (OptionsInfo optionsInfo : arrayList2) {
                if (optionsInfo != null) {
                    String str = optionsInfo.tag;
                    String optionInfoString = getOptionInfoString(optionsInfo.title, optionsInfo.titleRef);
                    if (optionInfoString == null) {
                        optionInfoString = "";
                    }
                    String str2 = optionInfoString;
                    String optionInfoString2 = getOptionInfoString(optionsInfo.text, optionsInfo.textRef);
                    OptionStatus optionStatus = optionsInfo.status;
                    String str3 = optionsInfo.pendingText;
                    String str4 = optionsInfo.disabledText;
                    int i2 = optionsInfo.titleDrawableLeft;
                    RDSIcon rDSIcon = optionsInfo.icon;
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(optionStatus);
                    arrayList.add(new Toolbar.HelpOption(str, str2, optionInfoString2, optionStatus, str3, str4, Integer.valueOf(i2), rDSIcon));
                }
            }
        }
        return arrayList;
    }
}
