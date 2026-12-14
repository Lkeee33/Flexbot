package com.amplifyframework.predictions.operation;

import androidx.annotation.Nullable;
import com.amplifyframework.core.async.AmplifyOperation;
import com.amplifyframework.core.category.CategoryType;

/* JADX INFO: loaded from: classes18.dex */
public abstract class TranslateTextOperation<R> extends AmplifyOperation<R> {
    public TranslateTextOperation(@Nullable R r2) {
        super(CategoryType.PREDICTIONS, r2);
    }
}
