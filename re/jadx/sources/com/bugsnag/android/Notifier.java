package com.bugsnag.android;

import com.amazonaws.services.s3.internal.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: Notifier.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/bugsnag/android/Notifier;", "Lcom/bugsnag/android/JsonStream$Streamable;", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Notifier implements JsonStream.Streamable {
    public List<Notifier> dependencies;
    public String name;
    public String url;
    public String version;

    public Notifier() {
        this(0);
    }

    public /* synthetic */ Notifier(int i2) {
        this("Android Bugsnag Notifier", "6.26.0", "https://bugsnag.com");
    }

    public Notifier(String str, String str2, String str3) {
        this.name = str;
        this.version = str2;
        this.url = str3;
        this.dependencies = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        jsonStream.name("name");
        jsonStream.value(this.name);
        jsonStream.name("version");
        jsonStream.value(this.version);
        jsonStream.name(Constants.URL_ENCODING);
        jsonStream.value(this.url);
        if (!this.dependencies.isEmpty()) {
            jsonStream.name("dependencies");
            jsonStream.beginArray();
            Iterator<T> it = this.dependencies.iterator();
            while (it.hasNext()) {
                jsonStream.value((Notifier) it.next());
            }
            jsonStream.endArray();
        }
        jsonStream.endObject();
    }
}
