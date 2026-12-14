package com.withpersona.sdk2.markwon;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes19.dex */
public interface MarkwonPlugin {
    void afterSetText(@NonNull TextView textView);

    void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned);

    void configureSpansFactory(@NonNull MarkwonSpansFactoryImpl.BuilderImpl builderImpl);

    void configureVisitor(@NonNull MarkwonVisitorImpl.BuilderImpl builderImpl);

    @NonNull
    String processMarkdown(@NonNull String str);
}
