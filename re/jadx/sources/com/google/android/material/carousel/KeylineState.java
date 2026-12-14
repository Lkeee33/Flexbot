package com.google.android.material.carousel;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class KeylineState {
    public final int carouselSize;
    public final int firstFocalKeylineIndex;
    public final float itemSize;
    public final List<Keyline> keylines;
    public final int lastFocalKeylineIndex;
    public final int totalVisibleFocalItems;

    public static final class Builder {
        private static final int NO_INDEX = -1;
        private static final float UNKNOWN_LOC = Float.MIN_VALUE;
        public final int carouselSize;
        public final float itemSize;
        public Keyline tmpFirstFocalKeyline;
        public Keyline tmpLastFocalKeyline;
        public final ArrayList tmpKeylines = new ArrayList();
        public int firstFocalKeylineIndex = -1;
        public int lastFocalKeylineIndex = -1;
        public float lastKeylineMaskedSize = 0.0f;
        public int latestAnchorKeylineIndex = -1;

        public Builder(float f2, int i2) {
            this.itemSize = f2;
            this.carouselSize = i2;
        }

        private static float calculateKeylineLocationForItemPosition(float f2, float f3, int i2, int i3) {
            return (i3 * f3) + (f2 - (i2 * f3));
        }

        @NonNull
        public final void addKeyline(float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, float f4, boolean z2, boolean z3) {
            float fAbs;
            float f5 = f4 / 2.0f;
            float f6 = f2 - f5;
            float f7 = f5 + f2;
            float f8 = this.carouselSize;
            if (f7 > f8) {
                fAbs = Math.abs(f7 - Math.max(f7 - f4, f8));
            } else {
                fAbs = 0.0f;
                if (f6 < 0.0f) {
                    fAbs = Math.abs(f6 - Math.min(f6 + f4, 0.0f));
                }
            }
            addKeyline(f2, f3, f4, z2, z3, fAbs, 0.0f, 0.0f);
        }

        @NonNull
        public final void addKeyline(float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, float f4, boolean z2, boolean z3, float f5, float f6, float f7) {
            if (f4 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.tmpKeylines;
            if (z3) {
                if (z2) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i2 = this.latestAnchorKeylineIndex;
                if (i2 != -1 && i2 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.latestAnchorKeylineIndex = arrayList.size();
            }
            Keyline keyline = new Keyline(Float.MIN_VALUE, f2, f3, f4, f5, f6, z3, f7);
            if (z2) {
                if (this.tmpFirstFocalKeyline == null) {
                    this.tmpFirstFocalKeyline = keyline;
                    this.firstFocalKeylineIndex = arrayList.size();
                }
                if (this.lastFocalKeylineIndex != -1 && arrayList.size() - this.lastFocalKeylineIndex > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f4 != this.tmpFirstFocalKeyline.maskedItemSize) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.tmpLastFocalKeyline = keyline;
                this.lastFocalKeylineIndex = arrayList.size();
            } else {
                if (this.tmpFirstFocalKeyline == null && f4 < this.lastKeylineMaskedSize) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.tmpLastFocalKeyline != null && f4 > this.lastKeylineMaskedSize) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.lastKeylineMaskedSize = f4;
            arrayList.add(keyline);
        }

        @NonNull
        public final void addKeylineRange(float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, float f4, int i2, boolean z2) {
            if (i2 <= 0 || f4 <= 0.0f) {
                return;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                addKeyline((i3 * f4) + f2, f3, f4, z2, false);
            }
        }

        @NonNull
        public final KeylineState build() {
            if (this.tmpFirstFocalKeyline == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.tmpKeylines;
                if (i2 >= arrayList2.size()) {
                    return new KeylineState(this.itemSize, arrayList, this.firstFocalKeylineIndex, this.lastFocalKeylineIndex, this.carouselSize);
                }
                Keyline keyline = (Keyline) arrayList2.get(i2);
                arrayList.add(new Keyline(calculateKeylineLocationForItemPosition(this.tmpFirstFocalKeyline.locOffset, this.itemSize, this.firstFocalKeylineIndex, i2), keyline.locOffset, keyline.mask, keyline.maskedItemSize, keyline.cutoff, keyline.leftOrTopPaddingShift, keyline.isAnchor, keyline.rightOrBottomPaddingShift));
                i2++;
            }
        }
    }

    public static final class Keyline {
        public final float cutoff;
        public final boolean isAnchor;
        public final float leftOrTopPaddingShift;
        public final float loc;
        public final float locOffset;
        public final float mask;
        public final float maskedItemSize;
        public final float rightOrBottomPaddingShift;

        public Keyline(float f2, float f3, float f4, float f5, float f6, float f7, boolean z2, float f8) {
            this.loc = f2;
            this.locOffset = f3;
            this.mask = f4;
            this.maskedItemSize = f5;
            this.isAnchor = z2;
            this.cutoff = f6;
            this.leftOrTopPaddingShift = f7;
            this.rightOrBottomPaddingShift = f8;
        }

        public static Keyline lerp(Keyline keyline, Keyline keyline2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
            return new Keyline(AnimationUtils.lerp(keyline.loc, keyline2.loc, f2), AnimationUtils.lerp(keyline.locOffset, keyline2.locOffset, f2), AnimationUtils.lerp(keyline.mask, keyline2.mask, f2), AnimationUtils.lerp(keyline.maskedItemSize, keyline2.maskedItemSize, f2), 0.0f, 0.0f, false, 0.0f);
        }
    }

    public KeylineState(float f2, ArrayList arrayList, int i2, int i3, int i4) {
        this.itemSize = f2;
        this.keylines = Collections.unmodifiableList(arrayList);
        this.firstFocalKeylineIndex = i2;
        this.lastFocalKeylineIndex = i3;
        while (i2 <= i3) {
            if (((Keyline) arrayList.get(i2)).cutoff == 0.0f) {
                this.totalVisibleFocalItems++;
            }
            i2++;
        }
        this.carouselSize = i4;
    }

    public static KeylineState lerp(KeylineState keylineState, KeylineState keylineState2, float f2) {
        float f3 = keylineState.itemSize;
        List<Keyline> list = keylineState.keylines;
        if (f3 != keylineState2.itemSize) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<Keyline> list2 = keylineState2.keylines;
        if (list.size() != list2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(Keyline.lerp(list.get(i2), list2.get(i2), f2));
        }
        return new KeylineState(keylineState.itemSize, arrayList, AnimationUtils.lerp(keylineState.firstFocalKeylineIndex, keylineState2.firstFocalKeylineIndex, f2), AnimationUtils.lerp(keylineState.lastFocalKeylineIndex, keylineState2.lastFocalKeylineIndex, f2), keylineState.carouselSize);
    }

    public static KeylineState reverse(KeylineState keylineState, int i2) {
        Builder builder = new Builder(keylineState.itemSize, i2);
        float f2 = (i2 - keylineState.getLastKeyline().locOffset) - (keylineState.getLastKeyline().maskedItemSize / 2.0f);
        List<Keyline> list = keylineState.keylines;
        int size = list.size() - 1;
        while (size >= 0) {
            Keyline keyline = list.get(size);
            float f3 = keyline.maskedItemSize;
            builder.addKeyline((f3 / 2.0f) + f2, keyline.mask, f3, size >= keylineState.firstFocalKeylineIndex && size <= keylineState.lastFocalKeylineIndex, keyline.isAnchor);
            f2 += keyline.maskedItemSize;
            size--;
        }
        return builder.build();
    }

    public final Keyline getFirstFocalKeyline() {
        return this.keylines.get(this.firstFocalKeylineIndex);
    }

    public final Keyline getFirstKeyline() {
        return this.keylines.get(0);
    }

    public final Keyline getLastFocalKeyline() {
        return this.keylines.get(this.lastFocalKeylineIndex);
    }

    public final Keyline getLastKeyline() {
        return (Keyline) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, this.keylines);
    }
}
