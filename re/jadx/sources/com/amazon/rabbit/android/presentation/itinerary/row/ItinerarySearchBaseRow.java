package com.amazon.rabbit.android.presentation.itinerary.row;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.itinerary.R;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ItinerarySearchBaseRow implements ItineraryRow {
    private Context mContext;
    private String mFilter;
    private int mGreyDashedLineVisibility;
    private int mMatchingPosition;
    private String mSearchedText;

    public enum DisplayType {
        SHOW_ALL,
        SHOW_MATCH_ONLY
    }

    public static class ViewHolder {
        View dashLine;
        ImageView icon;
        MeridianText searchDetailsText;
        MeridianText searchDetailsTitle;

        public ViewHolder(View view) {
            this.icon = (ImageView) view.findViewById(R.id.search_result_row_icon);
            this.searchDetailsTitle = (MeridianText) view.findViewById(R.id.row_search_result_details_title);
            this.searchDetailsText = (MeridianText) view.findViewById(R.id.row_search_result_details_text);
            this.dashLine = view.findViewById(R.id.itinerary_continue_dashline_image);
        }
    }

    public ItinerarySearchBaseRow(Context context, String str, String str2, int i2) {
        this.mContext = context;
        this.mSearchedText = str;
        this.mFilter = str2;
        this.mMatchingPosition = i2;
    }

    public abstract DisplayType getDisplayType();

    public int getGreyDashedLineVisibility() {
        return this.mGreyDashedLineVisibility;
    }

    public abstract int getIconResourceId();

    public SpannableString getSpannableText() {
        if (getDisplayType() != DisplayType.SHOW_ALL) {
            if (TextUtils.isEmpty(this.mFilter)) {
                return new SpannableString("");
            }
            SpannableString spannableString = new SpannableString(this.mFilter.toUpperCase());
            spannableString.setSpan(new TextAppearanceSpan(this.mContext, R.style.MeridianBodyText), 0, this.mFilter.length(), 17);
            return spannableString;
        }
        SpannableString spannableString2 = new SpannableString(this.mSearchedText.toUpperCase());
        if (TextUtils.isEmpty(this.mFilter)) {
            spannableString2.setSpan(new TextAppearanceSpan(this.mContext, R.style.MeridianBodyText), 0, this.mSearchedText.length(), 17);
            return spannableString2;
        }
        spannableString2.setSpan(new TextAppearanceSpan(this.mContext, R.attr.meridianThemeForegroundSecondaryDefault), 0, this.mMatchingPosition, 17);
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(this.mContext, R.attr.meridianThemeForegroundSecondaryDefault);
        int i2 = this.mMatchingPosition;
        spannableString2.setSpan(textAppearanceSpan, i2, this.mFilter.length() + i2, 17);
        UnderlineSpan underlineSpan = new UnderlineSpan();
        int i3 = this.mMatchingPosition;
        spannableString2.setSpan(underlineSpan, i3, this.mFilter.length() + i3, 17);
        spannableString2.setSpan(new TextAppearanceSpan(this.mContext, R.attr.meridianThemeForegroundSecondaryDefault), this.mFilter.length() + this.mMatchingPosition, this.mSearchedText.length(), 17);
        return spannableString2;
    }

    public abstract int getTitleResourceId();

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = layoutInflater.inflate(R.layout.row_itinerary_search_result, viewGroup, false);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.searchDetailsText.setText(getSpannableText(), TextView.BufferType.SPANNABLE);
        viewHolder.icon.setImageResource(getIconResourceId());
        viewHolder.searchDetailsTitle.setText(getTitleResourceId());
        viewHolder.dashLine.setVisibility(getGreyDashedLineVisibility());
        return view;
    }

    @Override // com.amazon.rabbit.android.presentation.itinerary.row.ItineraryRow
    public abstract int getViewType();

    public void setGreyDashedLineVisibility(int i2) {
        this.mGreyDashedLineVisibility = i2;
    }
}
