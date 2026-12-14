package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.R;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes27.dex */
public class RabbitRadioList extends LinearLayout {
    public static final OnRadioListItemSelectedListener DUMMY_ITEM_SELECTED_LISTENER = new OnRadioListItemSelectedListener() { // from class: com.amazon.rabbit.android.presentation.widget.RabbitRadioList.1
        @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioList.OnRadioListItemSelectedListener
        public void onItemSelected(RabbitRadioList rabbitRadioList, View view, int i2) {
        }

        @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioList.OnRadioListItemSelectedListener
        public void onNothingSelected(RabbitRadioList rabbitRadioList) {
        }
    };
    private static final int NOTHING_SELECTED_POSITION = -1;
    private static final String TAG = "com.amazon.rabbit.android.presentation.widget.RabbitRadioList";
    private RabbitRadioListAdapter mAdapter;
    private DataSetObserver mDataSetObserver;
    private CompoundButton.OnCheckedChangeListener mOnCheckedChangeListener;
    private OnRadioListItemSelectedListener mOnRadioListSelectedListener;
    private int mSelectedPosition;

    public class OnRadioListCheckedListener implements CompoundButton.OnCheckedChangeListener {
        private OnRadioListCheckedListener() {
        }

        public /* synthetic */ OnRadioListCheckedListener(RabbitRadioList rabbitRadioList, int i2) {
            this();
        }

        private ViewGroup findParentViewById(View view, int i2) {
            ViewGroup viewGroup;
            ViewParent parent = view.getParent();
            while (true) {
                viewGroup = (ViewGroup) parent;
                if (viewGroup == null || viewGroup.getId() == i2) {
                    break;
                }
                if (viewGroup.getId() == 16908290) {
                    throw new NoSuchElementException("Could not find R.layout.rabbit_radio_button as a parent of the given view.");
                }
                parent = viewGroup.getParent();
            }
            if (viewGroup != null) {
                return viewGroup;
            }
            throw new NoSuchElementException("Could not find R.layout.rabbit_radio_button as a parent of the given view.");
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
            RabbitRadioList rabbitRadioList = RabbitRadioList.this;
            ViewGroup viewGroupFindParentViewById = findParentViewById(compoundButton, R.id.rabbit_radio_button_layout);
            int iIndexOfChild = rabbitRadioList.indexOfChild(viewGroupFindParentViewById);
            if (RabbitRadioList.this.mSelectedPosition == -1) {
                RabbitRadioList.this.mSelectedPosition = iIndexOfChild;
                RabbitRadioList.this.mOnRadioListSelectedListener.onItemSelected(rabbitRadioList, viewGroupFindParentViewById, iIndexOfChild);
            }
            View childAt = rabbitRadioList.getChildAt(RabbitRadioList.this.mSelectedPosition);
            if (childAt == null || !(childAt instanceof RabbitRadioListItemView)) {
                return;
            }
            if (RabbitRadioList.this.mSelectedPosition == iIndexOfChild && z2) {
                ((RabbitRadioListItemView) childAt).onItemSelected();
            } else if (z2) {
                RabbitRadioList.this.mSelectedPosition = iIndexOfChild;
                RabbitRadioList.this.mOnRadioListSelectedListener.onItemSelected(rabbitRadioList, viewGroupFindParentViewById, iIndexOfChild);
                ((RabbitRadioListItemView) viewGroupFindParentViewById).onItemSelected();
                ((RabbitRadioListItemView) childAt).onItemUnselected();
            }
        }
    }

    public interface OnRadioListItemSelectedListener {
        void onItemSelected(RabbitRadioList rabbitRadioList, View view, int i2);

        void onNothingSelected(RabbitRadioList rabbitRadioList);
    }

    public class RadioListDataSetObserver extends DataSetObserver {
        private RadioListDataSetObserver() {
        }

        public /* synthetic */ RadioListDataSetObserver(RabbitRadioList rabbitRadioList, int i2) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            RabbitRadioList.this.refreshView();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public RabbitRadioList(@NonNull Context context) {
        this(context, null);
    }

    public RabbitRadioList(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSelectedPosition = -1;
        this.mAdapter = null;
        this.mDataSetObserver = null;
        this.mOnRadioListSelectedListener = DUMMY_ITEM_SELECTED_LISTENER;
        this.mOnCheckedChangeListener = new OnRadioListCheckedListener(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.orientation, android.R.attr.splitMotionEvents});
        setOrientation(typedArrayObtainStyledAttributes.getInt(0, 1));
        setMotionEventSplittingEnabled(typedArrayObtainStyledAttributes.getBoolean(1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setCheckedAtPosition(int i2, boolean z2) {
        if (getChildCount() == 0 || i2 < 0 || i2 >= getChildCount()) {
            return;
        }
        View childAt = getChildAt(i2);
        if (childAt instanceof RabbitRadioListItemView) {
            if (z2) {
                ((RabbitRadioListItemView) childAt).onItemSelected();
                return;
            } else {
                ((RabbitRadioListItemView) childAt).onItemUnselected();
                return;
            }
        }
        RLog.wtf(TAG, "View in RabbitRadioList not an instance of RabbitRadioListItemView: " + childAt.toString());
    }

    public void clearAdapter() {
        RabbitRadioListAdapter rabbitRadioListAdapter = this.mAdapter;
        if (rabbitRadioListAdapter != null) {
            DataSetObserver dataSetObserver = this.mDataSetObserver;
            if (dataSetObserver != null) {
                rabbitRadioListAdapter.unregisterDataSetObserver(dataSetObserver);
                this.mDataSetObserver = null;
            }
            this.mAdapter = null;
        }
    }

    public void clearSelection() {
        setCheckedAtPosition(this.mSelectedPosition, false);
        this.mSelectedPosition = -1;
        this.mOnRadioListSelectedListener.onNothingSelected(this);
    }

    public int getNothingSelectedPosition() {
        return -1;
    }

    public Class getSelectedItemType() {
        RabbitRadioListAdapter rabbitRadioListAdapter = this.mAdapter;
        if (rabbitRadioListAdapter == null) {
            return null;
        }
        return rabbitRadioListAdapter.getItem(this.mSelectedPosition).getClass();
    }

    public int getSelectedPosition() {
        if (this.mAdapter == null) {
            return -1;
        }
        return this.mSelectedPosition;
    }

    public String getSelectedText() {
        View childAt = getChildAt(this.mSelectedPosition);
        return childAt instanceof RabbitRadioListItemView ? ((RabbitRadioListItemView) childAt).getSelectedText() : "";
    }

    public void refreshView() {
        if (this.mAdapter == null) {
            return;
        }
        removeAllViews();
        for (int i2 = 0; i2 < this.mAdapter.getCount(); i2++) {
            View view = this.mAdapter.getView(i2, null, this);
            if (view instanceof RabbitRadioListItemView) {
                ((RabbitRadioListItemView) view).setCheckChangedListener(this.mOnCheckedChangeListener);
            }
            addView(view);
        }
        setCheckedAtPosition(this.mSelectedPosition, true);
    }

    public void setAdapter(RabbitRadioListAdapter rabbitRadioListAdapter) {
        clearAdapter();
        if (rabbitRadioListAdapter != null) {
            this.mAdapter = rabbitRadioListAdapter;
            RadioListDataSetObserver radioListDataSetObserver = new RadioListDataSetObserver(this, 0);
            this.mDataSetObserver = radioListDataSetObserver;
            this.mAdapter.registerDataSetObserver(radioListDataSetObserver);
            refreshView();
            clearSelection();
        }
    }

    public void setOnItemSelectedListener(OnRadioListItemSelectedListener onRadioListItemSelectedListener) {
        this.mOnRadioListSelectedListener = onRadioListItemSelectedListener;
    }

    public void setSelected(int i2) {
        setCheckedAtPosition(i2, true);
    }
}
