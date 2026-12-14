package io.ktor.http;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import io.ktor.util.StringValuesBuilderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/HeadersBuilder;", "Lio/ktor/util/StringValuesBuilderImpl;", "ktor-http"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HeadersBuilder extends StringValuesBuilderImpl {
    public HeadersBuilder() {
        this(0);
    }

    public HeadersBuilder(int i2) {
        super(true, 8);
    }

    public final HeadersImpl build() {
        return new HeadersImpl(this.values);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    public final void validateName(String headerName) {
        Intrinsics.checkNotNullParameter(headerName, "name");
        super.validateName(headerName);
        HttpHeaders.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(headerName, "name");
        int i2 = 0;
        int i3 = 0;
        while (i2 < headerName.length()) {
            char cCharAt = headerName.charAt(i2);
            int i4 = i3 + 1;
            if (Intrinsics.compare((int) cCharAt, 32) <= 0 || HttpHeadersKt.isDelimiter(cCharAt)) {
                Intrinsics.checkNotNullParameter(headerName, "headerName");
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Header name '", headerName, "' contains illegal character '");
                sbM.append(headerName.charAt(i3));
                sbM.append("' (code ");
                throw new IllegalHeaderNameException(SieveCache$$ExternalSyntheticOutline0.m(sbM, headerName.charAt(i3) & 255, ')'));
            }
            i2++;
            i3 = i4;
        }
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    public final void validateValue(String headerValue) {
        Intrinsics.checkNotNullParameter(headerValue, "value");
        super.validateValue(headerValue);
        HttpHeaders.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(headerValue, "value");
        int i2 = 0;
        int i3 = 0;
        while (i2 < headerValue.length()) {
            char cCharAt = headerValue.charAt(i2);
            int i4 = i3 + 1;
            if (Intrinsics.compare((int) cCharAt, 32) < 0 && cCharAt != '\t') {
                Intrinsics.checkNotNullParameter(headerValue, "headerValue");
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Header value '", headerValue, "' contains illegal character '");
                sbM.append(headerValue.charAt(i3));
                sbM.append("' (code ");
                throw new IllegalHeaderValueException(SieveCache$$ExternalSyntheticOutline0.m(sbM, headerValue.charAt(i3) & 255, ')'));
            }
            i2++;
            i3 = i4;
        }
    }
}
