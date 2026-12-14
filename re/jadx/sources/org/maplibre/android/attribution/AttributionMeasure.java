package org.maplibre.android.attribution;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes21.dex */
public final class AttributionMeasure {
    public Bitmap logo;
    public Bitmap logoSmall;
    public float margin;
    public boolean shorterText;
    public Bitmap snapshot;
    public TextView textView;
    public TextView textViewShort;

    public static class Builder {
        public TextView textView;
        public TextView textViewShort;
    }

    public interface Command {
        @Nullable
        AttributionLayout execute(AttributionMeasure attributionMeasure);
    }

    public static class FullLogoLongTextCommand implements Command {
        private FullLogoLongTextCommand() {
        }

        public /* synthetic */ FullLogoLongTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            Bitmap bitmap = attributionMeasure.logo;
            float width = bitmap.getWidth();
            float f2 = attributionMeasure.margin;
            float f3 = (2.0f * f2) + width;
            TextView textView = attributionMeasure.textView;
            float measuredWidth = textView.getMeasuredWidth() + f2 + f3;
            Bitmap bitmap2 = attributionMeasure.snapshot;
            if (measuredWidth <= (bitmap2.getWidth() * 8) / 10) {
                return new AttributionLayout(bitmap, AttributionMeasure.calculateAnchor(bitmap2, textView, f2), false);
            }
            return null;
        }
    }

    public static class FullLogoShortTextCommand implements Command {
        private FullLogoShortTextCommand() {
        }

        public /* synthetic */ FullLogoShortTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            Bitmap bitmap = attributionMeasure.logo;
            float width = bitmap.getWidth();
            float f2 = attributionMeasure.margin;
            float f3 = (2.0f * f2) + width;
            TextView textView = attributionMeasure.textViewShort;
            float measuredWidth = textView.getMeasuredWidth() + f2 + f3;
            Bitmap bitmap2 = attributionMeasure.snapshot;
            if (measuredWidth <= bitmap2.getWidth()) {
                return new AttributionLayout(bitmap, AttributionMeasure.calculateAnchor(bitmap2, textView, f2), true);
            }
            return null;
        }
    }

    public static class LongTextCommand implements Command {
        private LongTextCommand() {
        }

        public /* synthetic */ LongTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            TextView textView = attributionMeasure.textView;
            float measuredWidth = textView.getMeasuredWidth();
            float f2 = attributionMeasure.margin;
            float f3 = measuredWidth + f2 + f2;
            Bitmap bitmap = attributionMeasure.snapshot;
            if (f3 <= (bitmap.getWidth() * 8) / 10) {
                return new AttributionLayout(null, AttributionMeasure.calculateAnchor(bitmap, textView, f2), false);
            }
            return null;
        }
    }

    public static class NoTextCommand implements Command {
        private NoTextCommand() {
        }

        public /* synthetic */ NoTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @NonNull
        public final AttributionLayout execute(AttributionMeasure attributionMeasure) {
            return new AttributionLayout(null, null, false);
        }
    }

    public static class ShortTextCommand implements Command {
        private ShortTextCommand() {
        }

        public /* synthetic */ ShortTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            TextView textView = attributionMeasure.textViewShort;
            float measuredWidth = textView.getMeasuredWidth();
            float f2 = attributionMeasure.margin;
            float f3 = measuredWidth + f2 + f2;
            Bitmap bitmap = attributionMeasure.snapshot;
            if (f3 <= bitmap.getWidth()) {
                return new AttributionLayout(null, AttributionMeasure.calculateAnchor(bitmap, textView, f2), true);
            }
            return null;
        }
    }

    public static class SmallLogoLongTextCommand implements Command {
        private SmallLogoLongTextCommand() {
        }

        public /* synthetic */ SmallLogoLongTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            Bitmap bitmap = attributionMeasure.logoSmall;
            float width = bitmap.getWidth();
            float f2 = attributionMeasure.margin;
            float f3 = (2.0f * f2) + width;
            TextView textView = attributionMeasure.textView;
            float measuredWidth = textView.getMeasuredWidth() + f2 + f3;
            Bitmap bitmap2 = attributionMeasure.snapshot;
            if (measuredWidth <= (bitmap2.getWidth() * 8) / 10) {
                return new AttributionLayout(bitmap, AttributionMeasure.calculateAnchor(bitmap2, textView, f2), false);
            }
            return null;
        }
    }

    public static class SmallLogoShortTextCommand implements Command {
        private SmallLogoShortTextCommand() {
        }

        public /* synthetic */ SmallLogoShortTextCommand(int i2) {
            this();
        }

        @Override // org.maplibre.android.attribution.AttributionMeasure.Command
        @Nullable
        public final AttributionLayout execute(@NonNull AttributionMeasure attributionMeasure) {
            float width = attributionMeasure.logo.getWidth();
            float f2 = attributionMeasure.margin;
            float f3 = (2.0f * f2) + width;
            TextView textView = attributionMeasure.textViewShort;
            float measuredWidth = textView.getMeasuredWidth() + f2 + f3;
            Bitmap bitmap = attributionMeasure.snapshot;
            if (measuredWidth > bitmap.getWidth()) {
                return null;
            }
            return new AttributionLayout(attributionMeasure.logoSmall, AttributionMeasure.calculateAnchor(bitmap, textView, f2), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PointF calculateAnchor(Bitmap bitmap, TextView textView, float f2) {
        return new PointF((bitmap.getWidth() - textView.getMeasuredWidth()) - f2, (bitmap.getHeight() - f2) - textView.getMeasuredHeight());
    }
}
