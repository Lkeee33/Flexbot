package com.amazon.rabbit.android.presentation.surveys;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.data.surveys.model.FreeFormSurveyItem;

/* JADX INFO: loaded from: classes9.dex */
public class FreeFormSurveyItemViewHolder extends BaseSurveyItemViewHolder<FreeFormSurveyItem, Callbacks> {
    TextView mCharactersRemainingTextView;
    EditText mResponseEditText;

    public interface Callbacks {
        void onResponseTextChanged(int i2, String str);
    }

    public FreeFormSurveyItemViewHolder(View view) {
        super(view);
        this.mResponseEditText = (EditText) view.findViewById(R.id.survey_item_free_form_edit_text);
        this.mCharactersRemainingTextView = (TextView) view.findViewById(R.id.survey_item_free_form_characters_remaining);
        this.mResponseEditText.addTextChangedListener(new TextWatcher() { // from class: com.amazon.rabbit.android.presentation.surveys.FreeFormSurveyItemViewHolder.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                FreeFormSurveyItemViewHolder.this.updateCharacterCounter();
                FreeFormSurveyItemViewHolder freeFormSurveyItemViewHolder = FreeFormSurveyItemViewHolder.this;
                C c2 = freeFormSurveyItemViewHolder.mCallbacks;
                if (c2 != 0) {
                    ((Callbacks) c2).onResponseTextChanged(((BaseSurveyItemViewHolder) freeFormSurveyItemViewHolder).mPosition, editable.toString());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCharacterCounter() {
        int characterLimit = ((FreeFormSurveyItem) this.mSurveyItem).getCharacterLimit() - this.mResponseEditText.getText().length();
        this.mCharactersRemainingTextView.setText(this.mCharactersRemainingTextView.getResources().getQuantityString(R.plurals.characters_remaining_count, characterLimit, Integer.valueOf(characterLimit)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amazon.rabbit.android.presentation.surveys.BaseSurveyItemViewHolder
    public void setSurveyItem(int i2, FreeFormSurveyItem freeFormSurveyItem, Callbacks callbacks) {
        ((BaseSurveyItemViewHolder) this).mPosition = i2;
        this.mSurveyItem = freeFormSurveyItem;
        this.mCallbacks = null;
        this.mPromptTextView.setText(freeFormSurveyItem.getPrompt());
        this.mResponseEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(((FreeFormSurveyItem) this.mSurveyItem).getCharacterLimit())});
        this.mResponseEditText.setText(((FreeFormSurveyItem) this.mSurveyItem).getResponse());
        updateCharacterCounter();
        this.mCallbacks = callbacks;
    }
}
