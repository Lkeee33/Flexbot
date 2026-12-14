package com.amazon.rabbit.android.presentation.surveys;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.surveys.model.SurveyItem;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseSurveyItemViewHolder<T extends SurveyItem<?>, C> extends RecyclerView.ViewHolder {
    protected C mCallbacks;
    protected int mPosition;
    protected MeridianText mPromptTextView;
    protected T mSurveyItem;

    public BaseSurveyItemViewHolder(View view) {
        super(view);
        this.mPromptTextView = (MeridianText) view.findViewById(R.id.survey_item_prompt);
    }

    public abstract void setSurveyItem(int i2, T t2, C c2);
}
