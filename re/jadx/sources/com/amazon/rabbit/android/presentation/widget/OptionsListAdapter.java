package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.amazon.meridian.icon.MeridianIcon;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.alert.dialog.OptionsInfo;
import com.amazon.rabbit.android.shared.view.OptionStatus;
import com.amazon.rabbit.android.util.IconUtils;
import com.amazon.rds.icon.RDSIcon;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class OptionsListAdapter extends BaseAdapter {
    private Context mContext;
    private LayoutInflater mInflater;
    public List<OptionsInfo> mOptionsList;

    public OptionsListAdapter(Context context, List<OptionsInfo> list) {
        this.mOptionsList = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mContext = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mOptionsList.size();
    }

    @Override // android.widget.Adapter
    public OptionsInfo getItem(int i2) {
        return this.mOptionsList.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.mInflater.inflate(R.layout.options_dialog_row, viewGroup, false);
            view.setTag(Integer.valueOf(i2));
        }
        MeridianIcon meridianIcon = (MeridianIcon) view.findViewById(R.id.options_dialog_row_icon);
        TextView textView = (TextView) view.findViewById(R.id.options_dialog_row_title);
        TextView textView2 = (TextView) view.findViewById(R.id.options_dialog_row_text);
        View viewFindViewById = view.findViewById(R.id.options_dialog_row_title_and_text_container);
        TypedValue typedValue = new TypedValue();
        this.mContext.getTheme().resolveAttribute(R.attr.meridianThemeBackgroundPrimaryDefault, typedValue, true);
        viewFindViewById.setBackgroundColor(typedValue.data);
        OptionsInfo item = getItem(i2);
        RDSIcon rDSIcon = item.icon;
        if (rDSIcon != null) {
            IconUtils.INSTANCE.setRdsIconForMeridianIcon(meridianIcon, rDSIcon);
            meridianIcon.setVisibility(0);
        }
        int i3 = item.titleRef;
        if (i3 == 0) {
            textView.setText(item.title);
        } else {
            textView.setText(i3);
        }
        int i4 = item.titleDrawableLeft;
        if (i4 != 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
        }
        OptionStatus optionStatus = item.status;
        if (optionStatus == OptionStatus.ENABLED) {
            int i5 = item.textRef;
            if (i5 != 0) {
                textView2.setText(i5);
                return view;
            }
            if (TextUtils.isEmpty(item.text)) {
                textView2.setVisibility(8);
                return view;
            }
            textView2.setText(item.text);
            return view;
        }
        if (optionStatus == OptionStatus.PENDING) {
            if (TextUtils.isEmpty(item.pendingText)) {
                textView2.setVisibility(8);
                return view;
            }
            textView2.setText(item.pendingText);
            return view;
        }
        if (optionStatus == OptionStatus.DISABLED) {
            if (!TextUtils.isEmpty(item.disabledText)) {
                textView2.setText(item.disabledText);
                TypedValue typedValue2 = new TypedValue();
                this.mContext.getTheme().resolveAttribute(R.attr.meridianThemeForegroundPrimaryDisabled, typedValue2, true);
                textView.setTextColor(typedValue2.data);
                return view;
            }
            textView2.setVisibility(8);
        }
        return view;
    }
}
