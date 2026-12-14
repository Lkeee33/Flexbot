package com.amazon.rabbit.android.presentation.widget;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.amazon.rabbit.android.itinerary.databinding.SearchBarBinding;

/* JADX INFO: loaded from: classes27.dex */
public class SearchBar extends LinearLayout {
    private View.OnFocusChangeListener mOnFocusChangeListener;
    private View.OnTouchListener mOnTouchListener;
    EditText mSearchBox;
    private TextWatcher mTextWatcher;

    public SearchBar(Context context) {
        super(context);
        initView();
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        setOrientation(0);
        this.mSearchBox = SearchBarBinding.inflate(LayoutInflater.from(getContext()), this, true).packageSelectionSearch;
    }

    public EditText getSearchBox() {
        return this.mSearchBox;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.mOnFocusChangeListener = onFocusChangeListener;
        this.mSearchBox.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mOnTouchListener = onTouchListener;
        this.mSearchBox.setOnTouchListener(onTouchListener);
    }

    public void setSearchTextChangedListner(TextWatcher textWatcher) {
        this.mSearchBox.removeTextChangedListener(this.mTextWatcher);
        this.mTextWatcher = textWatcher;
        this.mSearchBox.addTextChangedListener(textWatcher);
    }
}
