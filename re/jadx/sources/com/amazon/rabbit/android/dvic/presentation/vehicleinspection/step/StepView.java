package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.dvic.R;
import com.amazon.rabbit.android.dvic.business.FeatureGate;
import com.amazon.rabbit.android.dvic.business.ServerFeatureGate;
import com.amazon.rabbit.android.dvic.databinding.FragmentVehicleInspectionStepBinding;
import com.amazon.rabbit.android.dvic.models.VehicleSerticeTierVehicleTypeMapping;
import com.amazon.rabbit.android.dvic.models.VehicleType;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.models.Location;
import com.amazon.rabbit.android.dvic.util.ExtensionKt;
import com.amazon.rabbit.android.presentation.newsfeed.HomescreenActivity$$ExternalSyntheticLambda5;
import com.amazon.simplex.EventDispatcher;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepView.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001*B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%J\u0010\u0010&\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010'\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0002R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "featureGate", "Lcom/amazon/rabbit/android/dvic/business/FeatureGate;", "serverFeatureGate", "Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/dvic/business/FeatureGate;Lcom/amazon/rabbit/android/dvic/business/ServerFeatureGate;)V", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepEvent;", "getDispatcher$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitDriverToVehicle_Android_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "stepContract", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepContract;", "binding", "Lcom/amazon/rabbit/android/dvic/databinding/FragmentVehicleInspectionStepBinding;", "nextButton", "Lcom/amazon/meridian/button/MeridianButton;", "titleTextView", "Lcom/amazon/meridian/text/MeridianText;", "imageView", "Landroid/widget/ImageView;", "listView", "Landroid/widget/ListView;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "isAVIEnableAndScanPresent", "", "render", "", "viewState", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepViewState;", "render$RabbitDriverToVehicle_Android_release", "initView", "setImage", "currentLocation", "", "StepListAdapter", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StepView extends FrameLayout {
    public static final int $stable = 8;
    private final FragmentVehicleInspectionStepBinding binding;
    public EventDispatcher<? super StepEvent> dispatcher;
    private final ImageView imageView;
    private final boolean isAVIEnableAndScanPresent;
    private final ListView listView;
    private final MeridianButton nextButton;
    private final ConstraintLayout rootView;
    private StepContract stepContract;
    private final MeridianText titleTextView;

    /* JADX INFO: compiled from: StepView.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepView$StepListAdapter;", "Landroid/widget/ArrayAdapter;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/models/Location;", "locations", "", "locationIndex", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepView;Ljava/util/List;I)V", "getView", "Landroid/view/View;", ViewProps.POSITION, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", "", "ViewHolder", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class StepListAdapter extends ArrayAdapter<Location> {
        private final int locationIndex;
        private final List<Location> locations;
        final /* synthetic */ StepView this$0;

        /* JADX INFO: compiled from: StepView.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepView$StepListAdapter$ViewHolder;", "", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/step/StepView$StepListAdapter;)V", "sectionTitle", "Landroid/widget/TextView;", "getSectionTitle", "()Landroid/widget/TextView;", "setSectionTitle", "(Landroid/widget/TextView;)V", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder {
            public ProgressBar progressBar;
            public TextView sectionTitle;

            public ViewHolder() {
            }

            public final ProgressBar getProgressBar() {
                ProgressBar progressBar = this.progressBar;
                if (progressBar != null) {
                    return progressBar;
                }
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                return null;
            }

            public final TextView getSectionTitle() {
                TextView textView = this.sectionTitle;
                if (textView != null) {
                    return textView;
                }
                Intrinsics.throwUninitializedPropertyAccessException("sectionTitle");
                return null;
            }

            public final void setProgressBar(ProgressBar progressBar) {
                Intrinsics.checkNotNullParameter(progressBar, "<set-?>");
                this.progressBar = progressBar;
            }

            public final void setSectionTitle(TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "<set-?>");
                this.sectionTitle = textView;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StepListAdapter(StepView stepView, List<Location> locations, int i2) {
            super(stepView.getContext(), R.layout.row_vehicle_inspection_step, locations);
            Intrinsics.checkNotNullParameter(locations, "locations");
            this.this$0 = stepView;
            this.locations = locations;
            this.locationIndex = i2;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder viewHolder;
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_vehicle_inspection_step, parent, false);
                Intrinsics.checkNotNull(convertView);
                viewHolder = new ViewHolder();
                View viewFindViewById = convertView.findViewById(R.id.section_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                viewHolder.setSectionTitle((TextView) viewFindViewById);
                View viewFindViewById2 = convertView.findViewById(R.id.progress_bar);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                viewHolder.setProgressBar((ProgressBar) viewFindViewById2);
                convertView.setTag(viewHolder);
            } else {
                Object tag = convertView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step.StepView.StepListAdapter.ViewHolder");
                viewHolder = (ViewHolder) tag;
            }
            TextView sectionTitle = viewHolder.getSectionTitle();
            String lowerCase = this.locations.get(position).getLocationTitle().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sectionTitle.setText(ExtensionKt.capitalize(lowerCase));
            if (position == this.locationIndex) {
                viewHolder.getSectionTitle().setTypeface(null, 1);
            } else {
                viewHolder.getSectionTitle().setTypeface(null, 0);
            }
            if (position < this.locationIndex) {
                viewHolder.getProgressBar().setProgress(viewHolder.getProgressBar().getMax());
                return convertView;
            }
            viewHolder.getProgressBar().setProgress(0);
            return convertView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return false;
        }
    }

    /* JADX INFO: compiled from: StepView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VehicleType.values().length];
            try {
                iArr[VehicleType.STEP_VAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleType.BOX_TRUCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VehicleType.VAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VehicleType.THREE_WHEELER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VehicleType.TWO_WHEELER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VehicleType.E_BIKE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VehicleType.E_CARGO_BIKE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepView(Context context, FeatureGate featureGate, ServerFeatureGate serverFeatureGate) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureGate, "featureGate");
        Intrinsics.checkNotNullParameter(serverFeatureGate, "serverFeatureGate");
        FragmentVehicleInspectionStepBinding fragmentVehicleInspectionStepBindingInflate = FragmentVehicleInspectionStepBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fragmentVehicleInspectionStepBindingInflate, "inflate(...)");
        this.binding = fragmentVehicleInspectionStepBindingInflate;
        MeridianButton stepNextButton = fragmentVehicleInspectionStepBindingInflate.stepNextButton;
        Intrinsics.checkNotNullExpressionValue(stepNextButton, "stepNextButton");
        this.nextButton = stepNextButton;
        MeridianText stepTitle = fragmentVehicleInspectionStepBindingInflate.stepTitle;
        Intrinsics.checkNotNullExpressionValue(stepTitle, "stepTitle");
        this.titleTextView = stepTitle;
        ImageView stepImage = fragmentVehicleInspectionStepBindingInflate.stepImage;
        Intrinsics.checkNotNullExpressionValue(stepImage, "stepImage");
        this.imageView = stepImage;
        ListView stepListview = fragmentVehicleInspectionStepBindingInflate.stepListview;
        Intrinsics.checkNotNullExpressionValue(stepListview, "stepListview");
        this.listView = stepListview;
        ConstraintLayout stepRootView = fragmentVehicleInspectionStepBindingInflate.stepRootView;
        Intrinsics.checkNotNullExpressionValue(stepRootView, "stepRootView");
        this.rootView = stepRootView;
        this.isAVIEnableAndScanPresent = featureGate.getIsAviWebLabEnabledFirstVariation() && serverFeatureGate.isUsingPostTripAvi() && serverFeatureGate.isAviScanPresent();
        stepNextButton.setOnClickListener(new HomescreenActivity$$ExternalSyntheticLambda5(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(StepView stepView, View view) {
        stepView.nextButton.setEnabled(false);
        stepView.getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(StepEvent.Proceed.INSTANCE);
    }

    private final void initView(StepContract stepContract) {
        Location location = stepContract.getInspectionTemplate().locationsNotCheckedByAVI(this.isAVIEnableAndScanPresent).get(stepContract.getLocationIndex());
        setImage(stepContract, location.getLocationId());
        MeridianText meridianText = this.titleTextView;
        Context context = getContext();
        int i2 = R.string.vehicle_inspection_step_title;
        String locationTitle = location.getLocationTitle();
        Locale locale = Locale.ROOT;
        String upperCase = locationTitle.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        meridianText.setText(context.getString(i2, upperCase));
        MeridianButton meridianButton = this.nextButton;
        String string = getContext().getString(R.string.vehicle_inspection_step_next_button, location.getLocationTitle());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase2 = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        meridianButton.setText(upperCase2);
        this.nextButton.setEnabled(true);
        this.listView.setAdapter((ListAdapter) new StepListAdapter(this, stepContract.getInspectionTemplate().locationsNotCheckedByAVI(this.isAVIEnableAndScanPresent), stepContract.getLocationIndex()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean render$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x012c  */
    /* JADX WARN: Code duplicated, block: B:79:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:81:0x0135  */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void setImage(StepContract stepContract, String currentLocation) {
        int i2;
        VehicleType vehicleType = VehicleSerticeTierVehicleTypeMapping.INSTANCE.getVehicleType(stepContract.getVehicleData().getServiceTier());
        switch (currentLocation.hashCode()) {
            case -1575172699:
                if (currentLocation.equals("location_back_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_back_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_back_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_back_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_back_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_back_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_back_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_back_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case -1412888476:
                if (currentLocation.equals("location_right_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_passenger_side_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_passenger_side_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_passenger_side_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_passenger_side_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_passenger_side_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_passenger_side_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_passenger_side_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case -1168367995:
                if (currentLocation.equals("location_left_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_driver_side_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_driver_side_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_driver_side_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_driver_side_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_driver_side_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_driver_side_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_driver_side_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case -349279113:
                if (currentLocation.equals("location_front_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case -272901772:
                if (currentLocation.equals("location_in_cab")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_cab_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_cab_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_cab_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_cab_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_cab_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_on_board_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_on_board_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case 471723396:
                if (currentLocation.equals("location_driver_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_driver_side_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_driver_side_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_driver_side_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_driver_side_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_driver_side_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_driver_side_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_driver_side_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case 1600825808:
                if (currentLocation.equals("location_on_board")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_cab_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_cab_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_cab_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_cab_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_cab_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_on_board_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_on_board_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            case 1697439654:
                if (currentLocation.equals("location_passenger_side")) {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_passenger_side_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_passenger_side_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_passenger_side_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_passenger_side_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_passenger_side_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_passenger_side_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_passenger_side_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                        case 1:
                            i2 = R.drawable.ic_dvcr_front_stepvan;
                            break;
                        case 2:
                            i2 = R.drawable.ic_dvcr_front_boxtruck;
                            break;
                        case 3:
                            i2 = R.drawable.ic_dvcr_front_van;
                            break;
                        case 4:
                            i2 = R.drawable.ic_dvcr_front_three_wheeler;
                            break;
                        case 5:
                            i2 = R.drawable.ic_dvcr_front_two_wheeler;
                            break;
                        case 6:
                            i2 = R.drawable.ic_dvcr_front_ebike;
                            break;
                        case 7:
                            i2 = R.drawable.ic_dvcr_front_ecargobike;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
            default:
                switch (WhenMappings.$EnumSwitchMapping$0[vehicleType.ordinal()]) {
                    case 1:
                        i2 = R.drawable.ic_dvcr_front_stepvan;
                        break;
                    case 2:
                        i2 = R.drawable.ic_dvcr_front_boxtruck;
                        break;
                    case 3:
                        i2 = R.drawable.ic_dvcr_front_van;
                        break;
                    case 4:
                        i2 = R.drawable.ic_dvcr_front_three_wheeler;
                        break;
                    case 5:
                        i2 = R.drawable.ic_dvcr_front_two_wheeler;
                        break;
                    case 6:
                        i2 = R.drawable.ic_dvcr_front_ebike;
                        break;
                    case 7:
                        i2 = R.drawable.ic_dvcr_front_ecargobike;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                this.imageView.setImageDrawable(getContext().getDrawable(i2));
                return;
        }
    }

    public final EventDispatcher<StepEvent> getDispatcher$RabbitDriverToVehicle_Android_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void render$RabbitDriverToVehicle_Android_release(StepViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.rootView.setOnTouchListener(new StepView$$ExternalSyntheticLambda1());
        StepContract stepContract = null;
        if (viewState instanceof StepViewState.Setup) {
            StepContract stepContract2 = ((StepViewState.Setup) viewState).getStepContract();
            this.stepContract = stepContract2;
            if (stepContract2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepContract");
            } else {
                stepContract = stepContract2;
            }
            initView(stepContract);
            return;
        }
        if (viewState instanceof StepViewState.Reloading) {
            StepContract stepContract3 = ((StepViewState.Reloading) viewState).getStepContract();
            this.stepContract = stepContract3;
            if (stepContract3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepContract");
            } else {
                stepContract = stepContract3;
            }
            initView(stepContract);
            getDispatcher$RabbitDriverToVehicle_Android_release().dispatchEvent(StepEvent.ReloadForOffline.INSTANCE);
            return;
        }
        if (!(viewState instanceof StepViewState.ReloadWhenBack)) {
            throw new NoWhenBranchMatchedException();
        }
        StepContract stepContract4 = ((StepViewState.ReloadWhenBack) viewState).getStepContract();
        this.stepContract = stepContract4;
        if (stepContract4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepContract");
        } else {
            stepContract = stepContract4;
        }
        initView(stepContract);
        this.nextButton.setEnabled(true);
    }

    public final void setDispatcher$RabbitDriverToVehicle_Android_release(EventDispatcher<? super StepEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
