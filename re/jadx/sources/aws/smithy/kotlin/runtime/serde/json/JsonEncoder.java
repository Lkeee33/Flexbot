package aws.smithy.kotlin.runtime.serde.json;

import aws.smithy.kotlin.runtime.collections.StackKt;
import com.amplifyframework.core.model.ModelIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: JsonEncoder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Laws/smithy/kotlin/runtime/serde/json/JsonEncoder;", "Laws/smithy/kotlin/runtime/serde/json/JsonStreamWriter;", "serde-json"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JsonEncoder implements JsonStreamWriter {
    public final StringBuilder buffer;
    public int depth;
    public final boolean pretty;
    public final List<LexerState> state;

    /* JADX INFO: compiled from: JsonEncoder.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LexerState.values().length];
            try {
                iArr[LexerState.ArrayFirstValueOrEnd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LexerState.ArrayNextValueOrEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LexerState.ObjectFieldValue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JsonEncoder() {
        this(false);
    }

    public JsonEncoder(boolean z2) {
        this.pretty = z2;
        this.buffer = new StringBuilder();
        this.state = CollectionsKt__CollectionsKt.mutableListOf(LexerState.Initial);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void beginArray() {
        LexerState lexerState = LexerState.ArrayFirstValueOrEnd;
        encodeValue("[");
        if (this.pretty) {
            this.buffer.append('\n');
        }
        this.depth++;
        StackKt.push(this.state, lexerState);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void beginObject() {
        LexerState lexerState = LexerState.ObjectFirstKeyOrEnd;
        encodeValue(VectorFormat.DEFAULT_PREFIX);
        if (this.pretty) {
            this.buffer.append('\n');
        }
        this.depth++;
        StackKt.push(this.state, lexerState);
    }

    public final void closeStructure(String str, LexerState... lexerStateArr) {
        boolean z2 = this.pretty;
        StringBuilder sb = this.buffer;
        if (z2) {
            sb.append('\n');
        }
        this.depth--;
        writeIndent();
        sb.append(str);
        LexerState lexerState = (LexerState) StackKt.pop(this.state);
        if (ArraysKt___ArraysKt.contains(lexerStateArr, lexerState)) {
            return;
        }
        throw new IllegalStateException(("Invalid JSON encoder state " + lexerState + "; expected one of " + ArraysKt___ArraysKt.joinToString$default(lexerStateArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
    }

    public final void encodeValue(String str) {
        List<LexerState> list = this.state;
        int i2 = WhenMappings.$EnumSwitchMapping$0[((LexerState) StackKt.top(list)).ordinal()];
        StringBuilder sb = this.buffer;
        if (i2 != 1) {
            boolean z2 = this.pretty;
            if (i2 == 2) {
                sb.append(",");
                if (z2) {
                    sb.append('\n');
                }
                writeIndent();
            } else if (i2 == 3) {
                sb.append(":");
                if (z2) {
                    sb.append(" ");
                }
                StackKt.replaceTop(list, LexerState.ObjectNextKeyOrEnd);
            }
        } else {
            StackKt.replaceTop(list, LexerState.ArrayNextValueOrEnd);
            writeIndent();
        }
        sb.append(str);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void endArray() {
        closeStructure("]", LexerState.ArrayFirstValueOrEnd, LexerState.ArrayNextValueOrEnd);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void endObject() {
        closeStructure(VectorFormat.DEFAULT_SUFFIX, LexerState.ObjectFirstKeyOrEnd, LexerState.ObjectNextKeyOrEnd);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final byte[] getBytes() {
        String string = this.buffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsJVMKt.encodeToByteArray(string);
    }

    public final void writeIndent() {
        int i2;
        if (!this.pretty || (i2 = this.depth) <= 0) {
            return;
        }
        this.buffer.append(StringsKt__StringsJVMKt.repeat(" ", i2 * 4));
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<LexerState> list = this.state;
        Object pVar = StackKt.top(list);
        LexerState lexerState = LexerState.ObjectNextKeyOrEnd;
        StringBuilder sb = this.buffer;
        if (pVar == lexerState) {
            sb.append(",");
            if (this.pretty) {
                sb.append('\n');
            }
        }
        writeIndent();
        String strEscape = JsonEncoderKt.escape(name);
        sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
        sb.append(strEscape);
        sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
        StackKt.replaceTop(list, LexerState.ObjectFieldValue);
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeNull() {
        encodeValue("null");
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(double d2) {
        encodeValue(Double.valueOf(d2).toString());
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(float f2) {
        encodeValue(Float.valueOf(f2).toString());
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(int i2) {
        encodeValue(Integer.valueOf(i2).toString());
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(long j2) {
        encodeValue(Long.valueOf(j2).toString());
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        encodeValue(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + JsonEncoderKt.escape(value) + '\"');
    }

    @Override // aws.smithy.kotlin.runtime.serde.json.JsonStreamWriter
    public final void writeValue(boolean z2) {
        encodeValue(String.valueOf(z2));
    }
}
