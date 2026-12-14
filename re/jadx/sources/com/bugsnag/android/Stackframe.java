package com.bugsnag.android;

import androidx.annotation.RestrictTo;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.bugsnag.android.internal.JsonHelper;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: Stackframe.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class Stackframe implements JsonStream.Streamable {
    public Map<String, String> code;
    public String codeIdentifier;
    public Number columnNumber;
    public String file;
    public Long frameAddress;
    public Boolean inProject;
    public Boolean isPC;
    public Number lineNumber;
    public Long loadAddress;
    public String method;
    public Long symbolAddress;
    public ErrorType type;

    public Stackframe() {
        throw null;
    }

    public Stackframe(NativeStackframe nativeStackframe) {
        this(nativeStackframe.getMethod(), nativeStackframe.getFile(), nativeStackframe.getLineNumber(), null, 32);
        this.frameAddress = nativeStackframe.getFrameAddress();
        this.symbolAddress = nativeStackframe.getSymbolAddress();
        this.loadAddress = nativeStackframe.getLoadAddress();
        this.codeIdentifier = nativeStackframe.getCodeIdentifier();
        this.isPC = nativeStackframe.getIsPC();
        this.type = nativeStackframe.getType();
    }

    public /* synthetic */ Stackframe(String str, String str2, Number number, Boolean bool, int i2) {
        this(str, str2, number, bool, null, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Stackframe(String str, String str2, Number number, Boolean bool, Map<String, String> map, Number number2) {
        this.method = str;
        this.file = str2;
        this.lineNumber = number;
        this.inProject = bool;
        this.code = map;
        this.columnNumber = number2;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        Long l2 = this.loadAddress;
        Long l3 = this.symbolAddress;
        Long l4 = this.frameAddress;
        jsonStream.beginObject();
        jsonStream.name("method");
        jsonStream.value(this.method);
        jsonStream.name("file");
        jsonStream.value(this.file);
        jsonStream.name("lineNumber");
        jsonStream.value(this.lineNumber);
        Boolean bool = this.inProject;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            jsonStream.name("inProject");
            jsonStream.value(zBooleanValue);
        }
        jsonStream.name("columnNumber");
        jsonStream.value(this.columnNumber);
        if (l4 != null) {
            jsonStream.name("frameAddress");
            JsonHelper.INSTANCE.getClass();
            jsonStream.value(JsonHelper.ulongToHex(l4));
        }
        if (l3 != null) {
            jsonStream.name("symbolAddress");
            JsonHelper.INSTANCE.getClass();
            jsonStream.value(JsonHelper.ulongToHex(l3));
        }
        if (l2 != null) {
            jsonStream.name("loadAddress");
            JsonHelper.INSTANCE.getClass();
            jsonStream.value(JsonHelper.ulongToHex(l2));
        }
        String str = this.codeIdentifier;
        if (str != null) {
            jsonStream.name("codeIdentifier");
            jsonStream.value(str);
        }
        Boolean bool2 = this.isPC;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            jsonStream.name("isPC");
            jsonStream.value(zBooleanValue2);
        }
        ErrorType errorType = this.type;
        if (errorType != null) {
            jsonStream.name("type");
            jsonStream.value(errorType.getDesc());
        }
        Map<String, String> map = this.code;
        if (map != null) {
            jsonStream.name(EzetapConstants.CODE);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jsonStream.beginObject();
                jsonStream.name(entry.getKey());
                jsonStream.value(entry.getValue());
                jsonStream.endObject();
            }
        }
        jsonStream.endObject();
    }
}
