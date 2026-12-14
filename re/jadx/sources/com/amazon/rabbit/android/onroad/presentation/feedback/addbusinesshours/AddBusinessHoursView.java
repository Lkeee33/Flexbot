package com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours;

import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import com.amazon.lastmile.itinerary.models.BusinessHours;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.onroad.data.businesshours.BusinessHoursDayOfWeek;
import com.amazon.rabbit.android.onroad.databinding.ViewAddBusinessHoursBinding;
import com.amazon.rabbit.android.onroad.presentation.businesshours.BusinessHoursRowView;
import com.amazon.rabbit.android.poi.PoiHelper$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager$$ExternalSyntheticLambda36;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity$$ExternalSyntheticLambda6;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity$$ExternalSyntheticLambda8;
import com.amazon.rabbit.android.presentation.utils.TimeUnitConversionUtils;
import com.amazon.rabbit.android.shared.util.Formats;
import com.amazon.rabbit.chat.talktosupport.sds.SDSWebView$$ExternalSyntheticLambda0;
import com.amazon.rabbit.incidentreport.presentation.RemovePhotoDialogKt$$ExternalSyntheticLambda0;
import com.amazon.rabbit.incidentreport.presentation.TakingPhotoRenderer$$ExternalSyntheticLambda0;
import com.amazon.simplex.EventDispatcher;
import com.facebook.common.util.UriUtil;
import com.facebook.react.uimanager.ViewProps;
import com.withpersona.sdk2.inquiry.ui.UiScreenRunner$$ExternalSyntheticLambda24;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: AddBusinessHoursView.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0000¢\u0006\u0002\b4J\u0010\u00105\u001a\u0002012\u0006\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u000201H\u0002J \u00109\u001a\u0002012\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020<\u0012\b\u0012\u00060=j\u0002`>0;H\u0002J \u0010?\u001a\u0002012\u0006\u0010@\u001a\u00020\u00142\u000e\u0010A\u001a\n\u0018\u00010=j\u0004\u0018\u0001`>H\u0002J\u0010\u0010B\u001a\u0002012\u0006\u0010C\u001a\u00020DH\u0002J\u0018\u0010E\u001a\u0002012\u0006\u0010F\u001a\u00020D2\u0006\u0010G\u001a\u00020DH\u0002J\u0010\u0010H\u001a\u0002012\u0006\u0010I\u001a\u00020DH\u0002J,\u0010J\u001a\u0002012\u0006\u0010@\u001a\u00020<2\n\u0010K\u001a\u00060=j\u0002`>2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020MH\u0002J\u0010\u0010O\u001a\u0002012\u0006\u0010P\u001a\u00020DH\u0002J\b\u0010Q\u001a\u000201H\u0002J\u0018\u0010R\u001a\u0002012\u0006\u0010S\u001a\u00020.2\u0006\u0010T\u001a\u00020UH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/amazon/rabbit/android/onroad/databinding/ViewAddBusinessHoursBinding;", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursEvent;", "getDispatcher$RabbitAndroidOnRoad_release", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher$RabbitAndroidOnRoad_release", "(Lcom/amazon/simplex/EventDispatcher;)V", "overviewLayout", "Landroid/view/View;", "subheader", "Landroid/widget/TextView;", "weekdaysRow", "Lcom/amazon/rabbit/android/onroad/presentation/businesshours/BusinessHoursRowView;", "mondayRow", "tuesdayRow", "wednesdayRow", "thursdayRow", "fridayRow", "weekdaysCheckbox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "saturdayRow", "sundayRow", "saveButton", "Lcom/amazon/meridian/button/MeridianButton;", "editHoursLayout", "editHoursCheckBox", "editHoursTextView", "Lcom/amazon/meridian/text/MeridianText;", "openTimeRowDivider", "Lcom/amazon/meridian/divider/MeridianDivider;", "openTimeRow", "openTimeTextView", "closeTimeRowDivider", "closeTimeRow", "closeTimeTextView", "saveEditButton", "businessHoursOptOutButton", "editCloseHours", "Lorg/joda/time/LocalTime;", "editOpenHours", "render", "", "viewState", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursViewState;", "render$RabbitAndroidOnRoad_release", "setText", UriUtil.LOCAL_RESOURCE_SCHEME, "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/BusinessHoursText;", "setOverviewRows", "setOverviewHours", "hoursMap", "", "Lcom/amazon/rabbit/android/onroad/data/businesshours/BusinessHoursDayOfWeek;", "Lcom/amazon/lastmile/itinerary/models/BusinessHours;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/BusinessHours;", "setDayOverviewRows", FeedbackDaoConstants.COL_OPERATING_HOURS_DAY, "hours", "setGroupedWeekdays", "isChecked", "", "setOverviewRowsVisibility", "weekdaysRowVisible", "individualWeekdaysVisible", "updateView", "showHrsOverview", "setEditHours", "businessHours", "defaultOpenHours", "", "defaultCloseHours", "setEditHoursRowVisibility", ViewProps.VISIBLE, "setTimePicker", "showTimePicker", "localTime", "listener", "Landroid/app/TimePickerDialog$OnTimeSetListener;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AddBusinessHoursView extends FrameLayout {
    private final ViewAddBusinessHoursBinding binding;
    private final MeridianButton businessHoursOptOutButton;
    private final View closeTimeRow;
    private final MeridianDivider closeTimeRowDivider;
    private final MeridianText closeTimeTextView;
    public EventDispatcher<? super AddBusinessHoursEvent> dispatcher;
    private LocalTime editCloseHours;
    private final MeridianCheckbox editHoursCheckBox;
    private final View editHoursLayout;
    private final MeridianText editHoursTextView;
    private LocalTime editOpenHours;
    private final BusinessHoursRowView fridayRow;
    private final BusinessHoursRowView mondayRow;
    private final View openTimeRow;
    private final MeridianDivider openTimeRowDivider;
    private final MeridianText openTimeTextView;
    private final View overviewLayout;
    private final BusinessHoursRowView saturdayRow;
    private final MeridianButton saveButton;
    private final MeridianButton saveEditButton;
    private final TextView subheader;
    private final BusinessHoursRowView sundayRow;
    private final BusinessHoursRowView thursdayRow;
    private final BusinessHoursRowView tuesdayRow;
    private final BusinessHoursRowView wednesdayRow;
    private final MeridianCheckbox weekdaysCheckbox;
    private final BusinessHoursRowView weekdaysRow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddBusinessHoursView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewAddBusinessHoursBinding viewAddBusinessHoursBindingInflate = ViewAddBusinessHoursBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewAddBusinessHoursBindingInflate, "inflate(...)");
        this.binding = viewAddBusinessHoursBindingInflate;
        LinearLayout root = viewAddBusinessHoursBindingInflate.businessHoursOverview.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.overviewLayout = root;
        TextView subheaderText = viewAddBusinessHoursBindingInflate.businessHoursOverview.subheaderText;
        Intrinsics.checkNotNullExpressionValue(subheaderText, "subheaderText");
        this.subheader = subheaderText;
        BusinessHoursRowView businessHoursWeekdays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursWeekdays;
        Intrinsics.checkNotNullExpressionValue(businessHoursWeekdays, "businessHoursWeekdays");
        this.weekdaysRow = businessHoursWeekdays;
        BusinessHoursRowView businessHoursMondays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursMondays;
        Intrinsics.checkNotNullExpressionValue(businessHoursMondays, "businessHoursMondays");
        this.mondayRow = businessHoursMondays;
        BusinessHoursRowView businessHoursTuesdays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursTuesdays;
        Intrinsics.checkNotNullExpressionValue(businessHoursTuesdays, "businessHoursTuesdays");
        this.tuesdayRow = businessHoursTuesdays;
        BusinessHoursRowView businessHoursWednesdays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursWednesdays;
        Intrinsics.checkNotNullExpressionValue(businessHoursWednesdays, "businessHoursWednesdays");
        this.wednesdayRow = businessHoursWednesdays;
        BusinessHoursRowView businessHoursThursdays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursThursdays;
        Intrinsics.checkNotNullExpressionValue(businessHoursThursdays, "businessHoursThursdays");
        this.thursdayRow = businessHoursThursdays;
        BusinessHoursRowView businessHoursFridays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursFridays;
        Intrinsics.checkNotNullExpressionValue(businessHoursFridays, "businessHoursFridays");
        this.fridayRow = businessHoursFridays;
        MeridianCheckbox businessHoursWeekdaysCheckbox = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursWeekdaysCheckbox;
        Intrinsics.checkNotNullExpressionValue(businessHoursWeekdaysCheckbox, "businessHoursWeekdaysCheckbox");
        this.weekdaysCheckbox = businessHoursWeekdaysCheckbox;
        BusinessHoursRowView businessHoursSaturdays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursSaturdays;
        Intrinsics.checkNotNullExpressionValue(businessHoursSaturdays, "businessHoursSaturdays");
        this.saturdayRow = businessHoursSaturdays;
        BusinessHoursRowView businessHoursSundays = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursSundays;
        Intrinsics.checkNotNullExpressionValue(businessHoursSundays, "businessHoursSundays");
        this.sundayRow = businessHoursSundays;
        MeridianButton businessHoursSaveButton = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursSaveButton;
        Intrinsics.checkNotNullExpressionValue(businessHoursSaveButton, "businessHoursSaveButton");
        this.saveButton = businessHoursSaveButton;
        MeridianButton businessHoursOptOutButton = viewAddBusinessHoursBindingInflate.businessHoursOverview.businessHoursOptOutButton;
        Intrinsics.checkNotNullExpressionValue(businessHoursOptOutButton, "businessHoursOptOutButton");
        this.businessHoursOptOutButton = businessHoursOptOutButton;
        LinearLayout root2 = viewAddBusinessHoursBindingInflate.businessHoursEdit.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        this.editHoursLayout = root2;
        MeridianCheckbox businessHoursEditAddressOpenCheckbox = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditAddressOpenCheckbox;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditAddressOpenCheckbox, "businessHoursEditAddressOpenCheckbox");
        this.editHoursCheckBox = businessHoursEditAddressOpenCheckbox;
        MeridianText businessHoursEditAddressOpenText = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditAddressOpenText;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditAddressOpenText, "businessHoursEditAddressOpenText");
        this.editHoursTextView = businessHoursEditAddressOpenText;
        MeridianDivider businessHoursOpenTimeDivider = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursOpenTimeDivider;
        Intrinsics.checkNotNullExpressionValue(businessHoursOpenTimeDivider, "businessHoursOpenTimeDivider");
        this.openTimeRowDivider = businessHoursOpenTimeDivider;
        LinearLayout businessHoursEditOpenTimeRow = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditOpenTimeRow;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditOpenTimeRow, "businessHoursEditOpenTimeRow");
        this.openTimeRow = businessHoursEditOpenTimeRow;
        MeridianText businessHoursEditOpenTime = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditOpenTime;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditOpenTime, "businessHoursEditOpenTime");
        this.openTimeTextView = businessHoursEditOpenTime;
        MeridianDivider businessHoursCloseTimeDivider = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursCloseTimeDivider;
        Intrinsics.checkNotNullExpressionValue(businessHoursCloseTimeDivider, "businessHoursCloseTimeDivider");
        this.closeTimeRowDivider = businessHoursCloseTimeDivider;
        LinearLayout businessHoursEditCloseTimeRow = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditCloseTimeRow;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditCloseTimeRow, "businessHoursEditCloseTimeRow");
        this.closeTimeRow = businessHoursEditCloseTimeRow;
        MeridianText businessHoursEditCloseTime = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditCloseTime;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditCloseTime, "businessHoursEditCloseTime");
        this.closeTimeTextView = businessHoursEditCloseTime;
        MeridianButton businessHoursEditSaveButton = viewAddBusinessHoursBindingInflate.businessHoursEdit.businessHoursEditSaveButton;
        Intrinsics.checkNotNullExpressionValue(businessHoursEditSaveButton, "businessHoursEditSaveButton");
        this.saveEditButton = businessHoursEditSaveButton;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setOverviewRows();
        businessHoursWeekdaysCheckbox.setOnClickListener(new SDSWebView$$ExternalSyntheticLambda0(this, 2));
        businessHoursSaveButton.setOnClickListener(new DeliveryActivity$$ExternalSyntheticLambda8(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(AddBusinessHoursView addBusinessHoursView, View view) {
        addBusinessHoursView.getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(new AddBusinessHoursEvent.ToggledCheckbox(addBusinessHoursView.weekdaysCheckbox.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(AddBusinessHoursView addBusinessHoursView, View view) {
        addBusinessHoursView.getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(AddBusinessHoursEvent.Save.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void render$lambda$0(AddBusinessHoursView addBusinessHoursView, View view) {
        addBusinessHoursView.getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(AddBusinessHoursEvent.Save.INSTANCE);
    }

    private final void setDayOverviewRows(BusinessHoursRowView day, BusinessHours hours) {
        if (hours != null) {
            Short openHours = hours.getOpenHours();
            Short closeHours = hours.getCloseHours();
            if (!hours.getOpen() || openHours == null || closeHours == null) {
                day.setClose();
            } else {
                day.setTime(new Pair<>(TimeUnitConversionUtils.minutesToLocalTime(openHours.shortValue()), TimeUnitConversionUtils.minutesToLocalTime(closeHours.shortValue())));
            }
            day.setOnClickListener(new RabbitDrawerManager$$ExternalSyntheticLambda36(2, this, day));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDayOverviewRows$lambda$0$0(AddBusinessHoursView addBusinessHoursView, BusinessHoursRowView businessHoursRowView, View view) {
        EventDispatcher<AddBusinessHoursEvent> dispatcher$RabbitAndroidOnRoad_release = addBusinessHoursView.getDispatcher$RabbitAndroidOnRoad_release();
        BusinessHoursDayOfWeek dayOfWeek = businessHoursRowView.getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
        dispatcher$RabbitAndroidOnRoad_release.dispatchEvent(new AddBusinessHoursEvent.EditBusinessHours(dayOfWeek));
    }

    private final void setEditHours(BusinessHoursDayOfWeek day, BusinessHours businessHours, String defaultOpenHours, String defaultCloseHours) {
        EventDispatcher<AddBusinessHoursEvent> dispatcher$RabbitAndroidOnRoad_release = getDispatcher$RabbitAndroidOnRoad_release();
        String pluralString = day.getPluralString(getContext());
        Intrinsics.checkNotNullExpressionValue(pluralString, "getPluralString(...)");
        dispatcher$RabbitAndroidOnRoad_release.dispatchEvent(new AddBusinessHoursEvent.TitleUpdateRequested(pluralString));
        Short openHours = businessHours.getOpenHours();
        Short closeHours = businessHours.getCloseHours();
        if (!businessHours.getOpen() || openHours == null || closeHours == null) {
            this.editOpenHours = new LocalTime(defaultOpenHours);
            this.editCloseHours = new LocalTime(defaultCloseHours);
        } else {
            LocalTime localTimeMinutesToLocalTime = TimeUnitConversionUtils.minutesToLocalTime(openHours.shortValue());
            Intrinsics.checkNotNullExpressionValue(localTimeMinutesToLocalTime, "minutesToLocalTime(...)");
            this.editOpenHours = localTimeMinutesToLocalTime;
            LocalTime localTimeMinutesToLocalTime2 = TimeUnitConversionUtils.minutesToLocalTime(closeHours.shortValue());
            Intrinsics.checkNotNullExpressionValue(localTimeMinutesToLocalTime2, "minutesToLocalTime(...)");
            this.editCloseHours = localTimeMinutesToLocalTime2;
        }
        this.editHoursCheckBox.setChecked(businessHours.getOpen());
        this.editHoursTextView.setText(getContext().getText(day.getDayString()));
        setEditHoursRowVisibility(businessHours.getOpen());
        this.editHoursCheckBox.setOnClickListener(new PoiHelper$$ExternalSyntheticLambda1(this, 2));
        MeridianText meridianText = this.openTimeTextView;
        LocalTime localTime = this.editOpenHours;
        LocalTime localTime2 = null;
        if (localTime == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editOpenHours");
            localTime = null;
        }
        meridianText.setText(localTime.toString(Formats.getTimeFormat(getContext())));
        MeridianText meridianText2 = this.closeTimeTextView;
        LocalTime localTime3 = this.editCloseHours;
        if (localTime3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editCloseHours");
        } else {
            localTime2 = localTime3;
        }
        meridianText2.setText(localTime2.toString(Formats.getTimeFormat(getContext())));
        setTimePicker();
        this.saveEditButton.setOnClickListener(new RemovePhotoDialogKt$$ExternalSyntheticLambda0(2, this, day));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEditHours$lambda$0(AddBusinessHoursView addBusinessHoursView, View view) {
        addBusinessHoursView.setEditHoursRowVisibility(addBusinessHoursView.editHoursCheckBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setEditHours$lambda$1(AddBusinessHoursView addBusinessHoursView, BusinessHoursDayOfWeek businessHoursDayOfWeek, View view) {
        BusinessHours businessHours;
        if (addBusinessHoursView.editHoursCheckBox.isChecked()) {
            LocalTime localTime = addBusinessHoursView.editOpenHours;
            LocalTime localTime2 = null;
            if (localTime == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editOpenHours");
                localTime = null;
            }
            Short shValueOf = Short.valueOf(TimeUnitConversionUtils.localTimeToMinutes(localTime));
            LocalTime localTime3 = addBusinessHoursView.editCloseHours;
            if (localTime3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editCloseHours");
            } else {
                localTime2 = localTime3;
            }
            businessHours = new BusinessHours(true, shValueOf, Short.valueOf(TimeUnitConversionUtils.localTimeToMinutes(localTime2)));
        } else {
            businessHours = new BusinessHours(false, (Short) null, (Short) null, 6, (DefaultConstructorMarker) null);
        }
        addBusinessHoursView.getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(new AddBusinessHoursEvent.UpdatedHours(businessHoursDayOfWeek, businessHours));
    }

    private final void setEditHoursRowVisibility(boolean visible) {
        this.openTimeRowDivider.setVisibility(visible ? 0 : 8);
        this.openTimeRow.setVisibility(visible ? 0 : 8);
        this.closeTimeRowDivider.setVisibility(visible ? 0 : 8);
        this.closeTimeRow.setVisibility(visible ? 0 : 8);
    }

    private final void setGroupedWeekdays(boolean isChecked) {
        this.weekdaysCheckbox.setChecked(isChecked);
        if (isChecked) {
            setOverviewRowsVisibility(true, false);
        } else {
            setOverviewRowsVisibility(false, true);
        }
    }

    private final void setOverviewHours(Map<BusinessHoursDayOfWeek, BusinessHours> hoursMap) {
        setDayOverviewRows(this.weekdaysRow, hoursMap.get(BusinessHoursDayOfWeek.WEEKDAYS));
        setDayOverviewRows(this.mondayRow, hoursMap.get(BusinessHoursDayOfWeek.MONDAY));
        setDayOverviewRows(this.tuesdayRow, hoursMap.get(BusinessHoursDayOfWeek.TUESDAY));
        setDayOverviewRows(this.wednesdayRow, hoursMap.get(BusinessHoursDayOfWeek.WEDNESDAY));
        setDayOverviewRows(this.thursdayRow, hoursMap.get(BusinessHoursDayOfWeek.THURSDAY));
        setDayOverviewRows(this.fridayRow, hoursMap.get(BusinessHoursDayOfWeek.FRIDAY));
        setDayOverviewRows(this.saturdayRow, hoursMap.get(BusinessHoursDayOfWeek.SATURDAY));
        setDayOverviewRows(this.sundayRow, hoursMap.get(BusinessHoursDayOfWeek.SUNDAY));
    }

    private final void setOverviewRows() {
        this.weekdaysRow.setWeekday(BusinessHoursDayOfWeek.WEEKDAYS);
        this.mondayRow.setWeekday(BusinessHoursDayOfWeek.MONDAY);
        this.tuesdayRow.setWeekday(BusinessHoursDayOfWeek.TUESDAY);
        this.wednesdayRow.setWeekday(BusinessHoursDayOfWeek.WEDNESDAY);
        this.thursdayRow.setWeekday(BusinessHoursDayOfWeek.THURSDAY);
        this.fridayRow.setWeekday(BusinessHoursDayOfWeek.FRIDAY);
        this.saturdayRow.setWeekday(BusinessHoursDayOfWeek.SATURDAY);
        this.sundayRow.setWeekday(BusinessHoursDayOfWeek.SUNDAY);
    }

    private final void setOverviewRowsVisibility(boolean weekdaysRowVisible, boolean individualWeekdaysVisible) {
        this.weekdaysRow.setVisibility(weekdaysRowVisible ? 0 : 8);
        this.mondayRow.setVisibility(individualWeekdaysVisible ? 0 : 8);
        this.tuesdayRow.setVisibility(individualWeekdaysVisible ? 0 : 8);
        this.wednesdayRow.setVisibility(individualWeekdaysVisible ? 0 : 8);
        this.thursdayRow.setVisibility(individualWeekdaysVisible ? 0 : 8);
        this.fridayRow.setVisibility(individualWeekdaysVisible ? 0 : 8);
    }

    private final void setText(BusinessHoursText res) {
        getDispatcher$RabbitAndroidOnRoad_release().dispatchEvent(new AddBusinessHoursEvent.TitleUpdateRequested(res.getTitle()));
        this.subheader.setText(res.getSubheader());
        this.saveButton.setText(res.getSaveButton());
        this.saveEditButton.setText(res.getSaveEditButton());
    }

    private final void setTimePicker() {
        this.openTimeRow.setOnClickListener(new UiScreenRunner$$ExternalSyntheticLambda24(2, this, new TimePickerDialog.OnTimeSetListener() { // from class: com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView$$ExternalSyntheticLambda6
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i2, int i3) {
                AddBusinessHoursView.setTimePicker$lambda$0(this.f$0, timePicker, i2, i3);
            }
        }));
        this.closeTimeRow.setOnClickListener(new TakingPhotoRenderer$$ExternalSyntheticLambda0(1, this, new TimePickerDialog.OnTimeSetListener() { // from class: com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours.AddBusinessHoursView$$ExternalSyntheticLambda8
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i2, int i3) {
                AddBusinessHoursView.setTimePicker$lambda$2(this.f$0, timePicker, i2, i3);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTimePicker$lambda$0(AddBusinessHoursView addBusinessHoursView, TimePicker timePicker, int i2, int i3) {
        LocalTime localTime = new LocalTime(i2, i3);
        addBusinessHoursView.editOpenHours = localTime;
        addBusinessHoursView.openTimeTextView.setText(localTime.toString(Formats.getTimeFormat(addBusinessHoursView.getContext())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTimePicker$lambda$1(AddBusinessHoursView addBusinessHoursView, TimePickerDialog.OnTimeSetListener onTimeSetListener, View view) {
        LocalTime localTime = addBusinessHoursView.editOpenHours;
        if (localTime == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editOpenHours");
            localTime = null;
        }
        addBusinessHoursView.showTimePicker(localTime, onTimeSetListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTimePicker$lambda$2(AddBusinessHoursView addBusinessHoursView, TimePicker timePicker, int i2, int i3) {
        LocalTime localTime = new LocalTime(i2, i3);
        addBusinessHoursView.editCloseHours = localTime;
        addBusinessHoursView.closeTimeTextView.setText(localTime.toString(Formats.getTimeFormat(addBusinessHoursView.getContext())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTimePicker$lambda$3(AddBusinessHoursView addBusinessHoursView, TimePickerDialog.OnTimeSetListener onTimeSetListener, View view) {
        LocalTime localTime = addBusinessHoursView.editCloseHours;
        if (localTime == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editCloseHours");
            localTime = null;
        }
        addBusinessHoursView.showTimePicker(localTime, onTimeSetListener);
    }

    private final void showTimePicker(LocalTime localTime, TimePickerDialog.OnTimeSetListener listener) {
        new TimePickerDialog(getContext(), listener, localTime.getHourOfDay(), localTime.getMinuteOfHour(), DateFormat.is24HourFormat(getContext())).show();
    }

    private final void updateView(boolean showHrsOverview) {
        if (showHrsOverview) {
            this.overviewLayout.setVisibility(0);
            this.editHoursLayout.setVisibility(8);
        } else {
            this.overviewLayout.setVisibility(8);
            this.editHoursLayout.setVisibility(0);
        }
    }

    public final EventDispatcher<AddBusinessHoursEvent> getDispatcher$RabbitAndroidOnRoad_release() {
        EventDispatcher eventDispatcher = this.dispatcher;
        if (eventDispatcher != null) {
            return eventDispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void render$RabbitAndroidOnRoad_release(AddBusinessHoursViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        setText(viewState.getBusinessHoursText());
        if (viewState instanceof AddBusinessHoursViewState.Setup) {
            if (((AddBusinessHoursViewState.Setup) viewState).getCanSkipBusinessHours()) {
                this.businessHoursOptOutButton.setOnClickListener(new DeliveryActivity$$ExternalSyntheticLambda6(this, 2));
                return;
            } else {
                this.businessHoursOptOutButton.setVisibility(8);
                return;
            }
        }
        if (viewState instanceof AddBusinessHoursViewState.RenderEditDayRow) {
            updateView(false);
            AddBusinessHoursViewState.RenderEditDayRow renderEditDayRow = (AddBusinessHoursViewState.RenderEditDayRow) viewState;
            setEditHours(renderEditDayRow.getDay(), renderEditDayRow.getBusinessHours(), renderEditDayRow.getDefaultOpenHours(), renderEditDayRow.getDefaultCloseHours());
        } else if (!(viewState instanceof AddBusinessHoursViewState.RenderHoursOverview)) {
            if (viewState instanceof AddBusinessHoursViewState.UpdateGroupedWeekdays) {
                setGroupedWeekdays(((AddBusinessHoursViewState.UpdateGroupedWeekdays) viewState).getSameWeekdayHrs());
            }
        } else {
            updateView(true);
            AddBusinessHoursViewState.RenderHoursOverview renderHoursOverview = (AddBusinessHoursViewState.RenderHoursOverview) viewState;
            setOverviewHours(renderHoursOverview.getHoursMap());
            setGroupedWeekdays(renderHoursOverview.getSameWeekdayHrs());
        }
    }

    public final void setDispatcher$RabbitAndroidOnRoad_release(EventDispatcher<? super AddBusinessHoursEvent> eventDispatcher) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "<set-?>");
        this.dispatcher = eventDispatcher;
    }
}
