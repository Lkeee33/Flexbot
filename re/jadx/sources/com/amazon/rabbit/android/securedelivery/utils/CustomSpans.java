package com.amazon.rabbit.android.securedelivery.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.returntostation.EndBlockReturnControllerImpl;
import com.amazon.rabbit.android.securedelivery.R;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.react.uimanager.ViewProps;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomSpans.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/CustomSpans;", "", "<init>", "()V", "ListItemSpan", "BulletSpan", "IndentSpan", "Companion", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomSpans {
    private static final String LATIN_SCRIPT = "Latn";

    /* JADX INFO: compiled from: CustomSpans.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016Jp\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/CustomSpans$BulletSpan;", "Landroid/text/style/LeadingMarginSpan;", "spanTypeface", "Landroid/graphics/Typeface;", "leadingMargin", "", "<init>", "(Landroid/graphics/Typeface;I)V", "getLeadingMargin", "first", "", "drawLeadingMargin", "", "c", "Landroid/graphics/Canvas;", ContextChain.TAG_PRODUCT, "Landroid/graphics/Paint;", "x", "dir", ViewProps.TOP, "baseline", ViewProps.BOTTOM, "text", "", "start", "end", "l", "Landroid/text/Layout;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BulletSpan implements LeadingMarginSpan {
        private final int leadingMargin;
        private final Typeface spanTypeface;

        public BulletSpan(Typeface spanTypeface, int i2) {
            Intrinsics.checkNotNullParameter(spanTypeface, "spanTypeface");
            this.spanTypeface = spanTypeface;
            this.leadingMargin = i2;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas c2, Paint p2, int x2, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout l2) {
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned == null || spanned.getSpanStart(this) != start || p2 == null) {
                return;
            }
            Paint.Style style = p2.getStyle();
            p2.setStyle(Paint.Style.FILL);
            p2.setTypeface(this.spanTypeface);
            if (c2 != null) {
                c2.drawText(EndBlockReturnControllerImpl.BULLET_GLYPH, x2 + dir + this.leadingMargin, baseline, p2);
            }
            p2.setStyle(style);
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean first) {
            return this.leadingMargin * 2;
        }
    }

    /* JADX INFO: compiled from: CustomSpans.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016Jp\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/CustomSpans$IndentSpan;", "Landroid/text/style/LeadingMarginSpan;", "leadingMargin", "", "<init>", "(I)V", "getLeadingMargin", "first", "", "drawLeadingMargin", "", "c", "Landroid/graphics/Canvas;", ContextChain.TAG_PRODUCT, "Landroid/graphics/Paint;", "x", "dir", ViewProps.TOP, "baseline", ViewProps.BOTTOM, "text", "", "start", "end", "l", "Landroid/text/Layout;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class IndentSpan implements LeadingMarginSpan {
        private final int leadingMargin;

        public IndentSpan(int i2) {
            this.leadingMargin = i2;
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas c2, Paint p2, int x2, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout l2) {
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean first) {
            return this.leadingMargin;
        }
    }

    /* JADX INFO: compiled from: CustomSpans.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0016Jp\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/utils/CustomSpans$ListItemSpan;", "Landroid/text/style/LeadingMarginSpan;", "context", "Landroid/content/Context;", "index", "", "spanTypeface", "Landroid/graphics/Typeface;", "leadingMargin", "hideOrderedListNumber", "", "<init>", "(Landroid/content/Context;ILandroid/graphics/Typeface;IZ)V", "orderedListSupported", "getLeadingMargin", "first", "drawLeadingMargin", "", "c", "Landroid/graphics/Canvas;", ContextChain.TAG_PRODUCT, "Landroid/graphics/Paint;", "x", "dir", ViewProps.TOP, "baseline", ViewProps.BOTTOM, "text", "", "start", "end", "l", "Landroid/text/Layout;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ListItemSpan implements LeadingMarginSpan {
        private final boolean hideOrderedListNumber;
        private final int index;
        private final int leadingMargin;
        private final boolean orderedListSupported;
        private final Typeface spanTypeface;

        public ListItemSpan(Context context, int i2, Typeface spanTypeface, int i3, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(spanTypeface, "spanTypeface");
            this.index = i2;
            this.spanTypeface = spanTypeface;
            this.leadingMargin = i3;
            this.hideOrderedListNumber = z2;
            this.orderedListSupported = Intrinsics.areEqual(context.getResources().getString(R.string.locale_script), CustomSpans.LATIN_SCRIPT);
        }

        public /* synthetic */ ListItemSpan(Context context, int i2, Typeface typeface, int i3, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, i2, typeface, i3, (i4 & 16) != 0 ? false : z2);
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas c2, Paint p2, int x2, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout l2) {
            String strM;
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned == null || spanned.getSpanStart(this) != start || p2 == null) {
                return;
            }
            Paint.Style style = p2.getStyle();
            p2.setStyle(Paint.Style.FILL);
            p2.setTypeface(this.spanTypeface);
            if (c2 != null) {
                if (this.hideOrderedListNumber) {
                    strM = "";
                } else {
                    strM = this.orderedListSupported ? JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(NumberFormat.getNumberInstance().format(Integer.valueOf(this.index)), InstructionFileId.DOT) : EndBlockReturnControllerImpl.BULLET_GLYPH;
                }
                c2.drawText(strM, x2 + dir, baseline, p2);
            }
            p2.setStyle(style);
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean first) {
            return this.leadingMargin;
        }
    }
}
