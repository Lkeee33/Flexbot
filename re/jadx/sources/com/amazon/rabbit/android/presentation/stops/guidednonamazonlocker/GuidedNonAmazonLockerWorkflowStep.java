package com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.stops.model.StopType;
import com.amazon.rabbit.android.presentation.alert.dialog.OptionsInfo;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import com.amazon.rabbit.android.presentation.widget.OptionsListBuilder;
import com.amazon.rabbit.android.shared.view.Toolbar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuidedNonAmazonLockerWorkflowStep.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/guidednonamazonlocker/GuidedNonAmazonLockerWorkflowStep;", "", "<init>", "(Ljava/lang/String;I)V", "OVERVIEW", "SCAN", "CONFIRMATION", "SUMMARY", "createFragment", "Landroidx/fragment/app/Fragment;", "getTitleResId", "", DeliveryActivity.STOP_TYPE, "Lcom/amazon/rabbit/android/data/stops/model/StopType;", "getHelpOptions", "", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "resources", "Landroid/content/res/Resources;", "", "optionsBuilder", "Lcom/amazon/rabbit/android/presentation/widget/OptionsListBuilder;", "navigateToStep", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "containerId", "getTitleKey", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum GuidedNonAmazonLockerWorkflowStep {
    OVERVIEW { // from class: com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep.OVERVIEW

        /* JADX INFO: compiled from: GuidedNonAmazonLockerWorkflowStep.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StopType.values().length];
                try {
                    iArr[StopType.DELIVERY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StopType.PICKUP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public Fragment createFragment() {
            return PresentOverviewFragment.INSTANCE.newInstance();
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public List<Toolbar.HelpOption> getHelpOptions(Resources resources, String stopType, OptionsListBuilder optionsBuilder) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
            optionsBuilder.addCallDispatcher();
            if (Intrinsics.areEqual(stopType, "DELIVERY")) {
                optionsBuilder.addOption(new OptionsInfo("problem_with_package", resources.getString(R.string.helpMenuProblemWithPackageTitle)));
                optionsBuilder.addUndeliverableForLocker();
            } else if (Intrinsics.areEqual(stopType, "PICKUP")) {
                optionsBuilder.addUnpickupableForLocker();
            } else {
                Preference$$ExternalSyntheticOutline0.m("Invalid stop type: ", stopType, OVERVIEW.class.getSimpleName(), null);
                Unit unit = Unit.INSTANCE;
            }
            List<Toolbar.HelpOption> listBuildToolbarHelpOptions = optionsBuilder.buildToolbarHelpOptions();
            Intrinsics.checkNotNullExpressionValue(listBuildToolbarHelpOptions, "buildToolbarHelpOptions(...)");
            return listBuildToolbarHelpOptions;
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public int getTitleResId(StopType stopType) {
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            int i2 = WhenMappings.$EnumSwitchMapping$0[stopType.ordinal()];
            if (i2 != 1 && i2 == 2) {
                return R.string.pickupTitle;
            }
            return R.string.deliveryTitle;
        }
    },
    SCAN { // from class: com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep.SCAN
        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public Fragment createFragment() {
            return PackageScanFragment.INSTANCE.newInstance();
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public List<Toolbar.HelpOption> getHelpOptions(Resources resources, String stopType, OptionsListBuilder optionsBuilder) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
            optionsBuilder.addCallDispatcher();
            optionsBuilder.addOption(new OptionsInfo("MANUAL_BARCODE_ENTRY", resources.getString(R.string.options_enter_package_id_header)));
            optionsBuilder.addOption(new OptionsInfo("problem_with_package", resources.getString(R.string.helpMenuProblemWithPackageTitle)));
            List<Toolbar.HelpOption> listBuildToolbarHelpOptions = optionsBuilder.buildToolbarHelpOptions();
            Intrinsics.checkNotNullExpressionValue(listBuildToolbarHelpOptions, "buildToolbarHelpOptions(...)");
            return listBuildToolbarHelpOptions;
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public int getTitleResId(StopType stopType) {
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            return com.amazon.rabbit.android.accesspoints.R.string.scan_all_packages;
        }
    },
    CONFIRMATION { // from class: com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep.CONFIRMATION

        /* JADX INFO: compiled from: GuidedNonAmazonLockerWorkflowStep.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StopType.values().length];
                try {
                    iArr[StopType.DELIVERY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StopType.PICKUP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public Fragment createFragment() {
            return PackageConfirmationFragment.INSTANCE.newInstance();
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public List<Toolbar.HelpOption> getHelpOptions(Resources resources, String stopType, OptionsListBuilder optionsBuilder) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
            optionsBuilder.addCallDispatcher();
            if (Intrinsics.areEqual(stopType, "DELIVERY")) {
                optionsBuilder.addOption(new OptionsInfo("locker_issue", resources.getString(R.string.reason_locker_issue)));
            } else if (Intrinsics.areEqual(stopType, "PICKUP")) {
                optionsBuilder.addOption(new OptionsInfo("locker_issue", resources.getString(R.string.reason_locker_issue)));
                optionsBuilder.addOption(new OptionsInfo(GuidedNonAmazonLockerWorkflowStep.HELP_OPTION_IMPROPERLY_PACKAGED, resources.getString(R.string.reason_improperly_packaged)));
                optionsBuilder.addOption(new OptionsInfo("missing_package", resources.getString(R.string.reason_missing)));
                optionsBuilder.addOption(new OptionsInfo("garbage_in_locker", resources.getString(R.string.helpMenuGarbageInLockerTitle)));
            } else {
                Preference$$ExternalSyntheticOutline0.m("Invalid stop type: ", stopType, CONFIRMATION.class.getSimpleName(), null);
                Unit unit = Unit.INSTANCE;
            }
            List<Toolbar.HelpOption> listBuildToolbarHelpOptions = optionsBuilder.buildToolbarHelpOptions();
            Intrinsics.checkNotNullExpressionValue(listBuildToolbarHelpOptions, "buildToolbarHelpOptions(...)");
            return listBuildToolbarHelpOptions;
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public int getTitleResId(StopType stopType) {
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            int i2 = WhenMappings.$EnumSwitchMapping$0[stopType.ordinal()];
            if (i2 != 1 && i2 == 2) {
                return R.string.pickupTitle;
            }
            return R.string.deliveryTitle;
        }
    },
    SUMMARY { // from class: com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep.SUMMARY
        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public Fragment createFragment() {
            return ReviewSummaryFragment.INSTANCE.newInstance();
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public List<Toolbar.HelpOption> getHelpOptions(Resources resources, String stopType, OptionsListBuilder optionsBuilder) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            Intrinsics.checkNotNullParameter(optionsBuilder, "optionsBuilder");
            optionsBuilder.addCallDispatcher();
            List<Toolbar.HelpOption> listBuildToolbarHelpOptions = optionsBuilder.buildToolbarHelpOptions();
            Intrinsics.checkNotNullExpressionValue(listBuildToolbarHelpOptions, "buildToolbarHelpOptions(...)");
            return listBuildToolbarHelpOptions;
        }

        @Override // com.amazon.rabbit.android.presentation.stops.guidednonamazonlocker.GuidedNonAmazonLockerWorkflowStep
        public int getTitleResId(StopType stopType) {
            Intrinsics.checkNotNullParameter(stopType, "stopType");
            return com.amazon.rabbit.android.accesspoints.R.string.summaryTitle;
        }
    };

    public static final String HELP_OPTION_GARBAGE_IN_LOCKER = "garbage_in_locker";
    public static final String HELP_OPTION_IMPROPERLY_PACKAGED = "improperly_packaged";
    public static final String HELP_OPTION_LOCKER_ISSUE = "locker_issue";
    public static final String HELP_OPTION_MISSING_PACKAGE = "missing_package";
    public static final String HELP_OPTION_PROBLEM_WITH_PACKAGE = "problem_with_package";
    public static final String TITLE_KEY_DELIVERY = "deliveryTitle";
    public static final String TITLE_KEY_DELIVERY_CONFIRMATION = "deliveryConfirmationTitle";
    public static final String TITLE_KEY_DELIVERY_SUMMARY = "deliverySummaryTitle";
    public static final String TITLE_KEY_PICKUP = "pickupTitle";
    public static final String TITLE_KEY_PICKUP_CONFIRMATION = "pickupConfirmationTitle";
    public static final String TITLE_KEY_PICKUP_SUMMARY = "pickupSummaryTitle";
    public static final String TITLE_KEY_SCAN = "scanTitle";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: GuidedNonAmazonLockerWorkflowStep.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GuidedNonAmazonLockerWorkflowStep.values().length];
            try {
                iArr[GuidedNonAmazonLockerWorkflowStep.OVERVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GuidedNonAmazonLockerWorkflowStep.SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GuidedNonAmazonLockerWorkflowStep.CONFIRMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GuidedNonAmazonLockerWorkflowStep.SUMMARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* synthetic */ GuidedNonAmazonLockerWorkflowStep(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<GuidedNonAmazonLockerWorkflowStep> getEntries() {
        return $ENTRIES;
    }

    public static /* synthetic */ void navigateToStep$default(GuidedNonAmazonLockerWorkflowStep guidedNonAmazonLockerWorkflowStep, FragmentManager fragmentManager, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToStep");
        }
        if ((i3 & 2) != 0) {
            i2 = R.id.fragment_container;
        }
        guidedNonAmazonLockerWorkflowStep.navigateToStep(fragmentManager, i2);
    }

    public abstract Fragment createFragment();

    public abstract List<Toolbar.HelpOption> getHelpOptions(Resources resources, String stopType, OptionsListBuilder optionsBuilder);

    public final String getTitleKey(String stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return Intrinsics.areEqual(stopType, "PICKUP") ? TITLE_KEY_PICKUP : TITLE_KEY_DELIVERY;
        }
        if (i2 == 2) {
            return TITLE_KEY_SCAN;
        }
        if (i2 == 3) {
            return Intrinsics.areEqual(stopType, "PICKUP") ? TITLE_KEY_PICKUP_CONFIRMATION : TITLE_KEY_DELIVERY_CONFIRMATION;
        }
        if (i2 == 4) {
            return Intrinsics.areEqual(stopType, "PICKUP") ? TITLE_KEY_PICKUP_SUMMARY : TITLE_KEY_DELIVERY_SUMMARY;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract int getTitleResId(StopType stopType);

    public final void navigateToStep(FragmentManager fragmentManager, int containerId) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        FragmentTransaction fragmentTransactionReplace = fragmentManager.beginTransaction().replace(containerId, createFragment());
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionReplace, "replace(...)");
        fragmentTransactionReplace.commit();
    }
}
