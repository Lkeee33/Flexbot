package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.ptrs.model.TRInstruction;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.util.TRObjectStatusHelper;
import com.amazon.rabbit.databinding.SubstopAddressDetailsViewBinding;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectState;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class SubstopAddressDetailsView extends LinearLayout {
    TextView mAddressDetailAttemptedLabel;
    TextView mAddressDetailDeliveryType;
    TextView mAddressDetailNumberOfPackages;
    TextView mAddressSmall;
    TextView mCustomerName;
    ImageView mScanSubstop;
    private Substop mSubstop;

    @Inject
    TRObjectStatusHelper mTRObjectStatusHelper;
    private List<TransportRequest> mTransportRequests;

    public SubstopAddressDetailsView(Context context) {
        super(context);
        inflateView();
    }

    public SubstopAddressDetailsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public SubstopAddressDetailsView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        SubstopAddressDetailsViewBinding substopAddressDetailsViewBindingInflate = SubstopAddressDetailsViewBinding.inflate(LayoutInflater.from(getContext()), this);
        this.mScanSubstop = substopAddressDetailsViewBindingInflate.scanSubstop;
        this.mCustomerName = substopAddressDetailsViewBindingInflate.addressDetailCustomerName;
        this.mAddressSmall = substopAddressDetailsViewBindingInflate.addressDetailAddressSmall;
        this.mAddressDetailNumberOfPackages = substopAddressDetailsViewBindingInflate.addressDetailSubtitle1;
        this.mAddressDetailDeliveryType = substopAddressDetailsViewBindingInflate.addressDetailSubtitle2;
        this.mAddressDetailAttemptedLabel = substopAddressDetailsViewBindingInflate.addressDetailAttempted;
        DaggerAndroid.inject(this);
        initView();
    }

    private void initAddressFields(Address address) {
        this.mCustomerName.setText(address.getName());
        this.mAddressSmall.setText(address.toAddressLines()[0]);
    }

    private void initView() {
        this.mCustomerName.setVisibility(0);
        this.mAddressSmall.setVisibility(0);
        this.mAddressDetailNumberOfPackages.setVisibility(0);
        this.mAddressDetailDeliveryType.setVisibility(0);
        this.mScanSubstop.setVisibility(0);
        initViewData();
    }

    private void initViewData() {
        Substop substop = this.mSubstop;
        if (substop != null) {
            initAddressFields(substop.getLocation());
            this.mAddressDetailDeliveryType.setText(R.string.transport_request_detail_delivery_type);
            this.mAddressDetailDeliveryType.setVisibility(0);
            Iterator<TRInstruction> it = this.mSubstop.getTrInstructions().iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.mAddressDetailDeliveryType.setText(R.string.transport_request_detail_delivery_type_unattended);
                    break;
                }
                if (TRInstruction.REQUIRE_ATTENDANT.equals(it.next())) {
                    this.mAddressDetailDeliveryType.setText(R.string.transport_request_detail_delivery_type_attended);
                    break;
                }
            }
            Iterator<TransportRequest> it2 = this.mTransportRequests.iterator();
            boolean z2 = false;
            int i2 = 0;
            while (it2.hasNext()) {
                TransportObjectState transportObjectState = it2.next().getTransportObjectState();
                if (this.mTRObjectStatusHelper.isDeliverable(transportObjectState)) {
                    i2++;
                }
                if (transportObjectState == TransportObjectState.DELIVERY_ATTEMPTED) {
                    z2 = true;
                }
            }
            if (z2) {
                this.mAddressDetailAttemptedLabel.setVisibility(0);
            } else {
                this.mAddressDetailAttemptedLabel.setVisibility(8);
            }
            this.mAddressDetailNumberOfPackages.setVisibility(0);
            this.mAddressDetailNumberOfPackages.setText(Integer.toString(i2));
        }
    }

    public void setData(Substop substop, List<TransportRequest> list) {
        this.mSubstop = substop;
        this.mTransportRequests = list;
        initViewData();
    }

    public void setScanSubstopVisiblity(boolean z2) {
        if (z2) {
            this.mScanSubstop.setVisibility(0);
        } else {
            this.mScanSubstop.setVisibility(4);
        }
    }
}
