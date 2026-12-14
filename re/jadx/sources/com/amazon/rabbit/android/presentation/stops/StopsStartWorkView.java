package com.amazon.rabbit.android.presentation.stops;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import com.amazon.rabbit.databinding.StopsStartWorkViewBinding;

/* JADX INFO: loaded from: classes9.dex */
public class StopsStartWorkView extends FrameLayout implements View.OnClickListener {
    private static Callbacks sDummyCallbacks = new Callbacks() { // from class: com.amazon.rabbit.android.presentation.stops.StopsStartWorkView.1
        @Override // com.amazon.rabbit.android.presentation.stops.StopsStartWorkView.Callbacks
        public void onStartPickup() {
        }

        @Override // com.amazon.rabbit.android.presentation.stops.StopsStartWorkView.Callbacks
        public void onTransporterAvailabilityChanged(boolean z2) {
        }
    };
    protected Callbacks callbacks;
    View offDutyButton;
    View offDutyLayout;
    View onDutyButton;
    View onDutyLayout;
    View startPickupButton;
    protected boolean transporterOnDuty;

    public interface Callbacks {
        void onStartPickup();

        void onTransporterAvailabilityChanged(boolean z2);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.amazon.rabbit.android.presentation.stops.StopsStartWorkView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        };
        boolean status;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.status = parcel.readInt() > 0;
        }

        public /* synthetic */ SavedState(Parcel parcel, int i2) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.status ? 1 : 0);
        }
    }

    public StopsStartWorkView(Context context) {
        super(context);
        this.callbacks = sDummyCallbacks;
        this.transporterOnDuty = false;
        initView();
    }

    public StopsStartWorkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.callbacks = sDummyCallbacks;
        this.transporterOnDuty = false;
        initView();
    }

    public StopsStartWorkView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.callbacks = sDummyCallbacks;
        this.transporterOnDuty = false;
        initView();
    }

    private void initView() {
        StopsStartWorkViewBinding stopsStartWorkViewBindingInflate = StopsStartWorkViewBinding.inflate(LayoutInflater.from(getContext()), this);
        Button button = stopsStartWorkViewBindingInflate.transportRequestListOffDutyButton;
        this.offDutyButton = button;
        this.onDutyButton = stopsStartWorkViewBindingInflate.transportRequestListOnDutyButton;
        this.startPickupButton = stopsStartWorkViewBindingInflate.transportRequestListStartPickupButton;
        this.onDutyLayout = stopsStartWorkViewBindingInflate.transportRequestListCompletedOnDuty;
        this.offDutyLayout = button;
        button.setVisibility(8);
        this.onDutyLayout.setVisibility(8);
        this.onDutyButton.setOnClickListener(this);
        this.offDutyButton.setOnClickListener(this);
        this.startPickupButton.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null) {
            return;
        }
        if (view.equals(this.offDutyButton)) {
            this.callbacks.onTransporterAvailabilityChanged(false);
        } else if (view.equals(this.onDutyButton)) {
            this.callbacks.onTransporterAvailabilityChanged(true);
        } else if (view.equals(this.startPickupButton)) {
            this.callbacks.onStartPickup();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z2 = savedState.status;
        this.transporterOnDuty = z2;
        setTransporterAvailability(z2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.status = this.transporterOnDuty;
        return savedState;
    }

    public void setCallbacks(Callbacks callbacks) {
        this.callbacks = callbacks;
    }

    public void setTransporterAvailability(boolean z2) {
        this.transporterOnDuty = z2;
        if (z2) {
            this.offDutyLayout.setVisibility(8);
            this.onDutyLayout.setVisibility(0);
        } else {
            this.offDutyLayout.setVisibility(0);
            this.onDutyLayout.setVisibility(8);
        }
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 != 8) {
            setTransporterAvailability(this.transporterOnDuty);
        } else {
            this.offDutyLayout.setVisibility(i2);
            this.onDutyLayout.setVisibility(i2);
        }
    }
}
