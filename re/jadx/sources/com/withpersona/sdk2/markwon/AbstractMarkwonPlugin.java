package com.withpersona.sdk2.markwon;

import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractMarkwonPlugin implements MarkwonPlugin {
    @Override // com.withpersona.sdk2.markwon.MarkwonPlugin
    public void afterSetText(@NonNull TextView textView) {
    }

    @Override // com.withpersona.sdk2.markwon.MarkwonPlugin
    public void beforeSetText(@NonNull TextView textView, @NonNull Spanned spanned) {
    }

    @Override // com.withpersona.sdk2.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactoryImpl.BuilderImpl builderImpl) {
    }

    @Override // com.withpersona.sdk2.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitorImpl.BuilderImpl builderImpl) {
    }

    @Override // com.withpersona.sdk2.markwon.MarkwonPlugin
    @NonNull
    public final String processMarkdown(@NonNull String str) {
        return str;
    }
}
