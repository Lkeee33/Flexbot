package com.withpersona.sdk2.markwon.core;

import android.content.Context;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextPaint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.markwon.utils.Dip;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes19.dex */
public final class MarkwonTheme {
    protected static final int BLOCK_QUOTE_DEF_COLOR_ALPHA = 25;
    protected static final int CODE_DEF_BACKGROUND_COLOR_ALPHA = 25;
    protected static final float CODE_DEF_TEXT_SIZE_RATIO = 0.87f;
    protected static final int HEADING_DEF_BREAK_COLOR_ALPHA = 75;
    private static final float[] HEADING_SIZES = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};
    protected static final int THEMATIC_BREAK_DEF_ALPHA = 25;
    public final int blockMargin;
    public final int blockQuoteWidth;
    public final int bulletListItemStrokeWidth;
    public final int codeBlockMargin;
    public final int headingBreakHeight;
    public final boolean isLinkedUnderlined;
    public final int thematicBreakHeight;

    public static class Builder {
        public int blockMargin;
        public int blockQuoteWidth;
        public int bulletListItemStrokeWidth;
        public int codeBlockMargin;
        public boolean isLinkUnderlined = true;
        public int headingBreakHeight = -1;
        public int thematicBreakHeight = -1;
    }

    public MarkwonTheme(@NonNull Builder builder) {
        this.isLinkedUnderlined = builder.isLinkUnderlined;
        this.blockMargin = builder.blockMargin;
        this.blockQuoteWidth = builder.blockQuoteWidth;
        this.bulletListItemStrokeWidth = builder.bulletListItemStrokeWidth;
        this.codeBlockMargin = builder.codeBlockMargin;
        this.headingBreakHeight = builder.headingBreakHeight;
        this.thematicBreakHeight = builder.thematicBreakHeight;
    }

    @NonNull
    public static Builder builder(@NonNull MarkwonTheme markwonTheme) {
        Builder builder = new Builder();
        builder.isLinkUnderlined = true;
        builder.headingBreakHeight = -1;
        builder.thematicBreakHeight = -1;
        markwonTheme.getClass();
        builder.isLinkUnderlined = markwonTheme.isLinkedUnderlined;
        builder.blockMargin = markwonTheme.blockMargin;
        builder.blockQuoteWidth = markwonTheme.blockQuoteWidth;
        builder.bulletListItemStrokeWidth = markwonTheme.bulletListItemStrokeWidth;
        builder.codeBlockMargin = markwonTheme.codeBlockMargin;
        builder.headingBreakHeight = markwonTheme.headingBreakHeight;
        builder.thematicBreakHeight = markwonTheme.thematicBreakHeight;
        return builder;
    }

    @NonNull
    public static Builder builderWithDefaults(@NonNull Context context) {
        Dip dipCreate = Dip.create(context);
        Builder builder = new Builder();
        builder.codeBlockMargin = dipCreate.toPx(8);
        builder.blockMargin = dipCreate.toPx(24);
        builder.blockQuoteWidth = dipCreate.toPx(4);
        builder.bulletListItemStrokeWidth = dipCreate.toPx(1);
        builder.headingBreakHeight = dipCreate.toPx(1);
        builder.thematicBreakHeight = dipCreate.toPx(4);
        return builder;
    }

    @NonNull
    public static MarkwonTheme create(@NonNull Context context) {
        Builder builderBuilderWithDefaults = builderWithDefaults(context);
        builderBuilderWithDefaults.getClass();
        return new MarkwonTheme(builderBuilderWithDefaults);
    }

    @NonNull
    public static Builder emptyBuilder() {
        return new Builder();
    }

    public final void applyHeadingTextStyle(@NonNull TextPaint textPaint, @IntRange(from = 1, to = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) int i2) {
        textPaint.setFakeBoldText(true);
        float[] fArr = HEADING_SIZES;
        if (fArr == null || fArr.length < i2) {
            Locale locale = Locale.US;
            throw new IllegalStateException(ReactNativeHost$$ExternalSyntheticLambda0.m(i2, "Supplied heading level: ", " is invalid, where configured heading sizes are: `", Arrays.toString(fArr), "`"));
        }
        textPaint.setTextSize(textPaint.getTextSize() * fArr[i2 - 1]);
    }
}
