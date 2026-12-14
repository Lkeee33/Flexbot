package com.bugsnag.android;

import com.bugsnag.android.internal.dag.Provider;
import java.io.IOException;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: classes27.dex */
public class App implements JsonStream.Streamable {
    public final String binaryArch;
    public final Provider<String> buildUuidProvider;
    public final String codeBundleId;
    public final String id;
    public final String releaseStage;
    public final String type;
    public final String version;
    public final Number versionCode;

    public App(String str, String str2, String str3, String str4, String str5, Provider<String> provider, String str6, Number number) {
        this.binaryArch = str;
        this.id = str2;
        this.releaseStage = str3;
        this.version = str4;
        this.codeBundleId = str5;
        this.type = str6;
        this.versionCode = number;
        this.buildUuidProvider = provider;
    }

    public void serialiseFields$bugsnag_android_core_release(JsonStream jsonStream) throws IOException {
        jsonStream.name("binaryArch");
        jsonStream.value(this.binaryArch);
        jsonStream.name("buildUUID");
        Provider<String> provider = this.buildUuidProvider;
        jsonStream.value(provider != null ? provider.getOrNull() : null);
        jsonStream.name("codeBundleId");
        jsonStream.value(this.codeBundleId);
        jsonStream.name("id");
        jsonStream.value(this.id);
        jsonStream.name("releaseStage");
        jsonStream.value(this.releaseStage);
        jsonStream.name("type");
        jsonStream.value(this.type);
        jsonStream.name("version");
        jsonStream.value(this.version);
        jsonStream.name("versionCode");
        jsonStream.value(this.versionCode);
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        jsonStream.beginObject();
        serialiseFields$bugsnag_android_core_release(jsonStream);
        jsonStream.endObject();
    }
}
