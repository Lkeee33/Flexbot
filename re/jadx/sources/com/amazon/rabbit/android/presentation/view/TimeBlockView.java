package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.flex.scheduling.offers.remoteconfig.FskFeatureToggle;
import com.amazon.flex.scheduling.offers.remoteconfig.FskRemoteConfig;
import com.amazon.flex.scheduling.utils.FSKDateTimeProvider;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.shared.util.Formats;
import com.amazon.rabbit.databinding.TimeBlockViewBinding;
import java.util.Date;
import javax.inject.Inject;
import org.joda.time.DateTime;
import org.joda.time.LocalTime;

/* JADX INFO: loaded from: classes27.dex */
public class TimeBlockView extends RelativeLayout {

    @Inject
    protected FSKDateTimeProvider fskDateTimeProvider;

    @Inject
    protected FskRemoteConfig fskRemoteConfig;
    private TimeBlockViewBinding viewBinding;

    public TimeBlockView(Context context) {
        super(context);
        initialize();
    }

    public TimeBlockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize();
        setAttrs(context, attributeSet, 0);
    }

    public TimeBlockView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initialize();
        setAttrs(context, attributeSet, i2);
    }

    private void initialize() {
        DaggerAndroid.inject(this);
        this.viewBinding = TimeBlockViewBinding.inflate(LayoutInflater.from(getContext()), this);
    }

    private void setAttrs(Context context, AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TimeBlockView, i2, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.TimeBlockView_timeHeaderLabel);
        typedArrayObtainStyledAttributes.recycle();
        this.viewBinding.timeHeaderLabel.setText(string);
    }

    public void setData(Date date, Date date2) {
        String str = DateFormat.getTimeFormat(getContext()).format(date);
        String str2 = DateFormat.getTimeFormat(getContext()).format(date2);
        this.viewBinding.timeBlockStart.setText(str);
        this.viewBinding.timeBlockEnd.setText(str2);
    }

    public void setData(DateTime dateTime, DateTime dateTime2) {
        setData(dateTime.toLocalTime(), dateTime2.toLocalTime());
    }

    public void setData(LocalTime localTime, LocalTime localTime2) {
        String timeFormat = Formats.getTimeFormat(getContext());
        this.viewBinding.timeBlockStart.setText(localTime.toString(timeFormat));
        this.viewBinding.timeBlockEnd.setText(localTime2.toString(timeFormat));
    }

    public void setSingleTimeData(String str) {
        this.viewBinding.timeBlockStart.setText(str);
        this.viewBinding.timeBlockEnd.setVisibility(4);
        this.viewBinding.timeBlockTimeRangeSeparator.setVisibility(4);
    }

    public void setSingleTimeData(Date date) {
        setSingleTimeData(DateFormat.getTimeFormat(getContext()).format(date));
    }

    public void setSingleTimeData(DateTime dateTime) {
        setSingleTimeData(this.fskRemoteConfig.isFeatureEnabled(FskFeatureToggle.USE_LOCAL_DATE_TIME) ? this.fskDateTimeProvider.getFormattedDate(dateTime, FSKDateTimeProvider.FSKTimeFormat.FULL_TIME) : dateTime.toLocalTime().toString(Formats.getTimeFormat(getContext())));
    }

    public void setTimeHeaderLabelText(String str) {
        this.viewBinding.timeHeaderLabel.setText(str);
    }
}
