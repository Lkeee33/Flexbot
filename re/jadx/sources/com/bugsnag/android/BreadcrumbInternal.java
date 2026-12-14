package com.bugsnag.android;

import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import java.util.Map;

/* JADX INFO: compiled from: BreadcrumbInternal.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class BreadcrumbInternal implements JsonStream.Streamable {
    public String message;
    public Map<String, Object> metadata;
    public final Date timestamp;
    public BreadcrumbType type;

    public BreadcrumbInternal(String str, BreadcrumbType breadcrumbType, Map<String, Object> map, Date date) {
        this.message = str;
        this.type = breadcrumbType;
        this.metadata = map;
        this.timestamp = date;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        jsonStream.name(KirchhoffDaoConstants.COLUMN_TIMESTAMP);
        jsonStream.value(this.timestamp);
        jsonStream.name("name");
        jsonStream.value(this.message);
        jsonStream.name("type");
        jsonStream.value(this.type.getType());
        jsonStream.name("metaData");
        jsonStream.value(this.metadata, true);
        jsonStream.endObject();
    }
}
