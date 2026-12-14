package com.withpersona.sdk2.markwon.core.spans;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.markwon.LinkResolver;
import com.withpersona.sdk2.markwon.LinkResolverDef;
import com.withpersona.sdk2.markwon.core.MarkwonTheme;

/* JADX INFO: loaded from: classes19.dex */
public class LinkSpan extends URLSpan {
    public final String link;
    public final LinkResolver resolver;
    public final MarkwonTheme theme;

    public LinkSpan(@NonNull MarkwonTheme markwonTheme, @NonNull String str, @NonNull LinkResolverDef linkResolverDef) {
        super(str);
        this.theme = markwonTheme;
        this.link = str;
        this.resolver = linkResolverDef;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        ((LinkResolverDef) this.resolver).resolve(view, this.link);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(this.theme.isLinkedUnderlined);
        textPaint.setColor(textPaint.linkColor);
    }
}
