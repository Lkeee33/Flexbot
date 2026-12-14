package com.amazon.rabbit.android.keyforbusiness.common.ui;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndentedSpannedStringBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0014\u0010\u0002\u001a\u00020\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep;", "", "stringRes", "", "getStringRes", "()I", "TextStep", "FormattedStep", "Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep$FormattedStep;", "Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep$TextStep;", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GuidanceStep {

    /* JADX INFO: compiled from: IndentedSpannedStringBuilder.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep$FormattedStep;", "Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep;", "stringRes", "", "args", "", "", "<init>", "(ILjava/util/List;)V", "getStringRes", "()I", "getArgs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FormattedStep implements GuidanceStep {
        public static final int $stable = 8;
        private final List<Object> args;
        private final int stringRes;

        public FormattedStep(@StringRes int i2, List<? extends Object> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.stringRes = i2;
            this.args = args;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FormattedStep copy$default(FormattedStep formattedStep, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = formattedStep.stringRes;
            }
            if ((i3 & 2) != 0) {
                list = formattedStep.args;
            }
            return formattedStep.copy(i2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStringRes() {
            return this.stringRes;
        }

        public final List<Object> component2() {
            return this.args;
        }

        public final FormattedStep copy(@StringRes int stringRes, List<? extends Object> args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new FormattedStep(stringRes, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FormattedStep)) {
                return false;
            }
            FormattedStep formattedStep = (FormattedStep) other;
            return this.stringRes == formattedStep.stringRes && Intrinsics.areEqual(this.args, formattedStep.args);
        }

        public final List<Object> getArgs() {
            return this.args;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.common.ui.GuidanceStep
        public int getStringRes() {
            return this.stringRes;
        }

        public int hashCode() {
            return this.args.hashCode() + (Integer.hashCode(this.stringRes) * 31);
        }

        public String toString() {
            return "FormattedStep(stringRes=" + this.stringRes + ", args=" + this.args + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IndentedSpannedStringBuilder.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep$TextStep;", "Lcom/amazon/rabbit/android/keyforbusiness/common/ui/GuidanceStep;", "stringRes", "", "<init>", "(I)V", "getStringRes", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitKeyForBusinessCommon-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TextStep implements GuidanceStep {
        public static final int $stable = 0;
        private final int stringRes;

        public TextStep(@StringRes int i2) {
            this.stringRes = i2;
        }

        public static /* synthetic */ TextStep copy$default(TextStep textStep, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = textStep.stringRes;
            }
            return textStep.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStringRes() {
            return this.stringRes;
        }

        public final TextStep copy(@StringRes int stringRes) {
            return new TextStep(stringRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextStep) && this.stringRes == ((TextStep) other).stringRes;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.common.ui.GuidanceStep
        public int getStringRes() {
            return this.stringRes;
        }

        public int hashCode() {
            return Integer.hashCode(this.stringRes);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.stringRes, "TextStep(stringRes=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    @StringRes
    int getStringRes();
}
