package com.amazon.rabbit.android.presentation.stopdetail.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.lasthundredyards.models.legacy.StopDetailType;
import com.amazon.rabbit.databinding.RequirementsDetailViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public class RequirementsDetailView extends LinearLayout {
    TextView mCollectCashTextView;
    TextView mOpenBoxDeliveryTextView;
    TextView mRecipientTextView;
    TextView mScanSpoo;
    TextView mSignatureTextView;
    private StopDetailType mStopDetailType;
    TextView mTitleTextView;
    TextView mVerifyAgeTextView;
    TextView mVerifyOtp;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.presentation.stopdetail.view.RequirementsDetailView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType;

        static {
            int[] iArr = new int[StopDetailType.values().length];
            $SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType = iArr;
            try {
                iArr[StopDetailType.DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType[StopDetailType.IN_HOME_DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType[StopDetailType.GARAGE_DELIVERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType[StopDetailType.LOCKER_DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public RequirementsDetailView(Context context) {
        super(context);
        inflateView();
    }

    public RequirementsDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflateView();
    }

    public RequirementsDetailView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        inflateView();
    }

    private void inflateView() {
        RequirementsDetailViewBinding requirementsDetailViewBindingInflate = RequirementsDetailViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        this.mTitleTextView = requirementsDetailViewBindingInflate.requirementsTitle;
        this.mRecipientTextView = requirementsDetailViewBindingInflate.recipientMustBePresent;
        this.mVerifyAgeTextView = requirementsDetailViewBindingInflate.verifyAge;
        this.mCollectCashTextView = requirementsDetailViewBindingInflate.collectCash;
        this.mSignatureTextView = requirementsDetailViewBindingInflate.getSignature;
        this.mVerifyOtp = requirementsDetailViewBindingInflate.verifyOtp;
        this.mScanSpoo = requirementsDetailViewBindingInflate.scanSpoo;
        this.mOpenBoxDeliveryTextView = requirementsDetailViewBindingInflate.openBoxDelivery;
    }

    private boolean isDelivery() {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$lasthundredyards$models$legacy$StopDetailType[this.mStopDetailType.ordinal()];
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
    }

    public boolean bind(@NonNull StopDetailType stopDetailType, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        int i2;
        this.mStopDetailType = stopDetailType;
        if (!isDelivery()) {
            return false;
        }
        if (z3) {
            this.mVerifyAgeTextView.setVisibility(0);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (z4) {
            this.mCollectCashTextView.setVisibility(0);
            i2++;
        }
        if (z5) {
            this.mSignatureTextView.setVisibility(0);
            i2++;
        }
        if (z6) {
            this.mVerifyOtp.setVisibility(0);
            i2++;
        }
        if (z7) {
            this.mScanSpoo.setVisibility(0);
            i2++;
        }
        if (z2) {
            this.mRecipientTextView.setVisibility(0);
            i2++;
        }
        if (z8) {
            this.mOpenBoxDeliveryTextView.setVisibility(0);
            i2++;
        }
        if (i2 < 1) {
            return false;
        }
        this.mTitleTextView.setText(getResources().getQuantityString(R.plurals.stop_detail_delivery_requirement, i2));
        return true;
    }
}
