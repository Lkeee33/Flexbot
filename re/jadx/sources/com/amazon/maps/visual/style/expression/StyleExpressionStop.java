package com.amazon.maps.visual.style.expression;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleExpression.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u000b\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\rJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u000bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/maps/visual/style/expression/StyleExpressionStop;", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "output", "<init>", "(Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;)V", "", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/amazon/maps/visual/style/expression/StyleExpression;", "(Ljava/lang/Number;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "", "(Ljava/lang/Number;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/amazon/maps/visual/style/expression/StyleExpression;)V", "getInput", "()Lcom/amazon/maps/visual/style/expression/StyleExpressionParameter;", "getOutput", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StyleExpressionStop {
    private final StyleExpressionParameter<Object> input;
    private final StyleExpressionParameter<Object> output;

    private StyleExpressionStop(StyleExpressionParameter<Object> styleExpressionParameter, StyleExpressionParameter<Object> styleExpressionParameter2) {
        this.input = styleExpressionParameter;
        this.output = styleExpressionParameter2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleExpressionStop(Number input, StyleExpression output) {
        this(new StyleExpressionParameter.Value(input), new StyleExpressionParameter.Expression(output));
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleExpressionStop(Number input, Number output) {
        this(new StyleExpressionParameter.Value(input), new StyleExpressionParameter.Value(output));
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleExpressionStop(Number input, String output) {
        this(new StyleExpressionParameter.Value(input), new StyleExpressionParameter.Value(output));
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleExpressionStop(String input, StyleExpression output) {
        this(new StyleExpressionParameter.Value(input), new StyleExpressionParameter.Expression(output));
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StyleExpressionStop copy$default(StyleExpressionStop styleExpressionStop, StyleExpressionParameter styleExpressionParameter, StyleExpressionParameter styleExpressionParameter2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            styleExpressionParameter = styleExpressionStop.input;
        }
        if ((i2 & 2) != 0) {
            styleExpressionParameter2 = styleExpressionStop.output;
        }
        return styleExpressionStop.copy(styleExpressionParameter, styleExpressionParameter2);
    }

    public final StyleExpressionParameter<Object> component1() {
        return this.input;
    }

    public final StyleExpressionParameter<Object> component2() {
        return this.output;
    }

    public final StyleExpressionStop copy(StyleExpressionParameter<Object> input, StyleExpressionParameter<Object> output) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        return new StyleExpressionStop(input, output);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleExpressionStop)) {
            return false;
        }
        StyleExpressionStop styleExpressionStop = (StyleExpressionStop) other;
        return Intrinsics.areEqual(this.input, styleExpressionStop.input) && Intrinsics.areEqual(this.output, styleExpressionStop.output);
    }

    public final StyleExpressionParameter<Object> getInput() {
        return this.input;
    }

    public final StyleExpressionParameter<Object> getOutput() {
        return this.output;
    }

    public int hashCode() {
        return this.output.hashCode() + (this.input.hashCode() * 31);
    }

    public String toString() {
        return "StyleExpressionStop(input=" + this.input + ", output=" + this.output + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
