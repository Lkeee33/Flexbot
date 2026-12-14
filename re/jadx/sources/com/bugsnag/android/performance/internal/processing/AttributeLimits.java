package com.bugsnag.android.performance.internal.processing;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: AttributeLimits.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface AttributeLimits {
    int getAttributeArrayLengthLimit();

    int getAttributeCountLimit();

    int getAttributeStringValueLimit();
}
