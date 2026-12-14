package androidx.compose.ui.text.input;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\tJ\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\rH\u0080\u0002¢\u0006\u0002\b(J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\b/J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\bH\u0000¢\u0006\u0002\b/J\u001d\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0000¢\u0006\u0002\b1J\u001d\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0000¢\u0006\u0002\b3J\u001d\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\rH\u0000¢\u0006\u0002\b5J\r\u00106\u001a\u00020,H\u0000¢\u0006\u0002\b7J\r\u00108\u001a\u00020,H\u0000¢\u0006\u0002\b9J\b\u0010:\u001a\u00020\bH\u0016J\r\u0010;\u001a\u00020\u0003H\u0000¢\u0006\u0002\b<R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001e\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001e\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R$\u0010\"\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u0014\u0010)\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0010¨\u0006>"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer;", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "selection", "Landroidx/compose/ui/text/TextRange;", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "gapBuffer", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "value", "", "selectionStart", "getSelectionStart$ui_text", "()I", "setSelectionStart", "(I)V", "selectionEnd", "getSelectionEnd$ui_text", "setSelectionEnd", "compositionStart", "getCompositionStart$ui_text", "compositionEnd", "getCompositionEnd$ui_text", "hasComposition", "", "hasComposition$ui_text", "composition", "getComposition-MzsxiRA$ui_text", "()Landroidx/compose/ui/text/TextRange;", "getSelection-d9O1mEE$ui_text", "()J", "cursor", "getCursor$ui_text", "setCursor$ui_text", "get", "", "index", "get$ui_text", Length.TOKEN_NAME, "getLength$ui_text", "replace", "", "start", "end", "replace$ui_text", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "delete$ui_text", "setSelection", "setSelection$ui_text", "setComposition", "setComposition$ui_text", "cancelComposition", "cancelComposition$ui_text", "commitComposition", "commitComposition$ui_text", "toString", "toAnnotatedString", "toAnnotatedString$ui_text", "Companion", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditingBuffer {
    public static final int NOWHERE = -1;
    private int compositionEnd;
    private int compositionStart;
    private final PartialGapBuffer gapBuffer;
    private int selectionEnd;
    private int selectionStart;
    public static final int $stable = 8;

    private EditingBuffer(AnnotatedString annotatedString, long j2) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.selectionStart = TextRange.m8907getMinimpl(j2);
        this.selectionEnd = TextRange.m8906getMaximpl(j2);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        int iM8907getMinimpl = TextRange.m8907getMinimpl(j2);
        int iM8906getMaximpl = TextRange.m8906getMaximpl(j2);
        if (iM8907getMinimpl < 0 || iM8907getMinimpl > annotatedString.length()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(iM8907getMinimpl, "start (", ") offset is outside of text region ");
            sbM.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (iM8906getMaximpl < 0 || iM8906getMaximpl > annotatedString.length()) {
            StringBuilder sbM2 = Recorder$$ExternalSyntheticLambda17.m(iM8906getMaximpl, "end (", ") offset is outside of text region ");
            sbM2.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (iM8907getMinimpl > iM8906getMaximpl) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(iM8907getMinimpl, iM8906getMaximpl, "Do not set reversed range: ", " > "));
        }
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EditingBuffer(String str, long j2) {
        this(new AnnotatedString(str, null, 2, 0 == true ? 1 : 0), j2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public /* synthetic */ EditingBuffer(String str, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j2);
    }

    private final void setSelectionEnd(int i2) {
        if (!(i2 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionEnd to a negative value: " + i2);
        }
        this.selectionEnd = i2;
    }

    private final void setSelectionStart(int i2) {
        if (!(i2 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionStart to a negative value: " + i2);
        }
        this.selectionStart = i2;
    }

    public final void cancelComposition$ui_text() {
        replace$ui_text(this.compositionStart, this.compositionEnd, "");
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void commitComposition$ui_text() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void delete$ui_text(int start, int end) {
        long jTextRange = TextRangeKt.TextRange(start, end);
        this.gapBuffer.replace(start, end, "");
        long jM9077updateRangeAfterDeletepWDy79M = EditingBufferKt.m9077updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m8907getMinimpl(jM9077updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m8906getMaximpl(jM9077updateRangeAfterDeletepWDy79M));
        if (hasComposition$ui_text()) {
            long jM9077updateRangeAfterDeletepWDy79M2 = EditingBufferKt.m9077updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd), jTextRange);
            if (TextRange.m8903getCollapsedimpl(jM9077updateRangeAfterDeletepWDy79M2)) {
                commitComposition$ui_text();
            } else {
                this.compositionStart = TextRange.m8907getMinimpl(jM9077updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m8906getMaximpl(jM9077updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text(int index) {
        return this.gapBuffer.get(index);
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text, reason: not valid java name */
    public final TextRange m9075getCompositionMzsxiRA$ui_text() {
        if (hasComposition$ui_text()) {
            return TextRange.m8897boximpl(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    /* JADX INFO: renamed from: getCompositionEnd$ui_text, reason: from getter */
    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    /* JADX INFO: renamed from: getCompositionStart$ui_text, reason: from getter */
    public final int getCompositionStart() {
        return this.compositionStart;
    }

    public final int getCursor$ui_text() {
        int i2 = this.selectionStart;
        int i3 = this.selectionEnd;
        if (i2 == i3) {
            return i3;
        }
        return -1;
    }

    public final int getLength$ui_text() {
        return this.gapBuffer.getLength();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE$ui_text, reason: not valid java name */
    public final long m9076getSelectiond9O1mEE$ui_text() {
        return TextRangeKt.TextRange(this.selectionStart, this.selectionEnd);
    }

    /* JADX INFO: renamed from: getSelectionEnd$ui_text, reason: from getter */
    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    /* JADX INFO: renamed from: getSelectionStart$ui_text, reason: from getter */
    public final int getSelectionStart() {
        return this.selectionStart;
    }

    public final boolean hasComposition$ui_text() {
        return this.compositionStart != -1;
    }

    public final void replace$ui_text(int start, int end, AnnotatedString text) {
        replace$ui_text(start, end, text.getText());
    }

    public final void replace$ui_text(int start, int end, String text) {
        if (start < 0 || start > this.gapBuffer.getLength()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(start, "start (", ") offset is outside of text region ");
            sbM.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (end < 0 || end > this.gapBuffer.getLength()) {
            StringBuilder sbM2 = Recorder$$ExternalSyntheticLambda17.m(end, "end (", ") offset is outside of text region ");
            sbM2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (start > end) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(start, end, "Do not set reversed range: ", " > "));
        }
        this.gapBuffer.replace(start, end, text);
        setSelectionStart(text.length() + start);
        setSelectionEnd(text.length() + start);
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void setComposition$ui_text(int start, int end) {
        if (start < 0 || start > this.gapBuffer.getLength()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(start, "start (", ") offset is outside of text region ");
            sbM.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (end < 0 || end > this.gapBuffer.getLength()) {
            StringBuilder sbM2 = Recorder$$ExternalSyntheticLambda17.m(end, "end (", ") offset is outside of text region ");
            sbM2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (start >= end) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(start, end, "Do not set reversed or empty range: ", " > "));
        }
        this.compositionStart = start;
        this.compositionEnd = end;
    }

    public final void setCursor$ui_text(int i2) {
        setSelection$ui_text(i2, i2);
    }

    public final void setSelection$ui_text(int start, int end) {
        if (start < 0 || start > this.gapBuffer.getLength()) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(start, "start (", ") offset is outside of text region ");
            sbM.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        if (end < 0 || end > this.gapBuffer.getLength()) {
            StringBuilder sbM2 = Recorder$$ExternalSyntheticLambda17.m(end, "end (", ") offset is outside of text region ");
            sbM2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM2.toString());
        }
        if (start > end) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(start, end, "Do not set reversed range: ", " > "));
        }
        setSelectionStart(start);
        setSelectionEnd(end);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnnotatedString toAnnotatedString$ui_text() {
        return new AnnotatedString(toString(), null, 2, 0 == true ? 1 : 0);
    }

    public String toString() {
        return this.gapBuffer.toString();
    }
}
