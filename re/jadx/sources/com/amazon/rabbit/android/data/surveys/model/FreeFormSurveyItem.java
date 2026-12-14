package com.amazon.rabbit.android.data.surveys.model;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public class FreeFormSurveyItem extends SurveyItem<String> {

    @VisibleForTesting
    public static final int DEFAULT_CHARACTER_LIMIT = 4000;
    private final int characterLimit;

    public FreeFormSurveyItem(String str, String str2, boolean z2, int i2) {
        super(str, str2, null, z2);
        this.characterLimit = i2;
    }

    public int getCharacterLimit() {
        int i2 = this.characterLimit;
        if (i2 != 0) {
            return i2;
        }
        return 4000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setResponse(String str) {
        int characterLimit = getCharacterLimit();
        int length = str.length();
        T tSubstring = str;
        if (length > characterLimit) {
            tSubstring = str.substring(0, characterLimit);
        }
        this.response = tSubstring;
    }
}
