package com.bugsnag.android;

import androidx.annotation.IntRange;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.io.IOException;

/* JADX INFO: loaded from: classes27.dex */
public final class Response extends AbstractHttpEntity implements JsonStream.Streamable {
    public final int statusCode;

    public Response(@IntRange(from = 0) int i2) {
        this.statusCode = i2;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        jsonStream.beginObject();
        jsonStream.name("statusCode");
        jsonStream.value(this.statusCode);
        jsonStream.name(ExtendedNewsfeedRow.BODY);
        jsonStream.value(this.body);
        long j2 = this.bodyLength;
        if (j2 >= 0) {
            jsonStream.name("bodyLength");
            jsonStream.value(j2);
        }
        jsonStream.name("headers");
        jsonStream.value(this.headers, true);
        jsonStream.endObject();
    }
}
