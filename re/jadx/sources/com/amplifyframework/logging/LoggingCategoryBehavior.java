package com.amplifyframework.logging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amplifyframework.core.category.CategoryType;

/* JADX INFO: loaded from: classes18.dex */
public interface LoggingCategoryBehavior {
    void disable();

    void enable();

    @NonNull
    @Deprecated
    Logger forNamespace(@Nullable String str);

    @NonNull
    Logger logger(@NonNull CategoryType categoryType, @NonNull String str);

    @NonNull
    Logger logger(@NonNull String str);
}
