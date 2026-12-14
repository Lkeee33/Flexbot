package com.amazon.rabbit.android.presentation.scan.packagelist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amazon.rabbit.R;
import com.amazon.rabbit.databinding.StagingLocationBasedHeaderViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public class LocationInfoRow extends HeaderRow {
    String mLoctionName;

    public static class LayoutHolder {
        TextView locationText;
        TextView scannedCountText;

        public LayoutHolder(View view) {
            StagingLocationBasedHeaderViewBinding stagingLocationBasedHeaderViewBindingBind = StagingLocationBasedHeaderViewBinding.bind(view);
            this.scannedCountText = stagingLocationBasedHeaderViewBindingBind.stagingHeaderNumberText;
            this.locationText = stagingLocationBasedHeaderViewBindingBind.stagingHeaderTitleText;
        }
    }

    public LocationInfoRow(Context context, String str, int i2) {
        super(context, i2);
        this.mLoctionName = str;
    }

    @Override // com.amazon.rabbit.android.presentation.scan.packagelist.HeaderRow
    public View getView(LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        LayoutHolder layoutHolder;
        if (view == null) {
            view = layoutInflater.inflate(R.layout.staging_location_based_header_view, viewGroup, false);
            layoutHolder = new LayoutHolder(view);
            view.setTag(layoutHolder);
        } else {
            layoutHolder = (LayoutHolder) view.getTag();
        }
        layoutHolder.locationText.setText(this.mLoctionName);
        layoutHolder.scannedCountText.setText(String.format(this.mContext.getString(R.string.scan_row_number), Integer.valueOf(this.mScannedPackages), Integer.valueOf(this.mTotalPackages)));
        return view;
    }
}
