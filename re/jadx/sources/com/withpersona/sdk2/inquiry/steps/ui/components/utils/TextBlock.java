package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import android.text.Spanned;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: A11yUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface TextBlock {

    /* JADX INFO: compiled from: A11yUtils.kt */
    public static final class ListTextBlock implements TextBlock {
        public final List<TextBlock> textBlocks;

        /* JADX WARN: Multi-variable type inference failed */
        public ListTextBlock(List<? extends TextBlock> textBlocks) {
            Intrinsics.checkNotNullParameter(textBlocks, "textBlocks");
            this.textBlocks = textBlocks;
        }

        public static ListTextBlock copy$default(ListTextBlock listTextBlock, List textBlocks, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                textBlocks = listTextBlock.textBlocks;
            }
            listTextBlock.getClass();
            Intrinsics.checkNotNullParameter(textBlocks, "textBlocks");
            return new ListTextBlock(textBlocks);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ListTextBlock) && Intrinsics.areEqual(this.textBlocks, ((ListTextBlock) obj).textBlocks);
        }

        public final int hashCode() {
            return this.textBlocks.hashCode();
        }

        public final String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ListTextBlock(textBlocks=", CrashDetailKeys.CLOSED_PARENTHESIS, this.textBlocks);
        }
    }

    /* JADX INFO: compiled from: A11yUtils.kt */
    public static final class RegularTextBlock implements TextBlock {
        public final Spanned spanned;

        public RegularTextBlock(Spanned spanned) {
            Intrinsics.checkNotNullParameter(spanned, "spanned");
            this.spanned = spanned;
        }
    }
}
