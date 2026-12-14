package com.amazon.lastmile.dvicphotomodule;

import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: loaded from: classes25.dex */
public abstract class NativeDvicPhotoModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DvicPhotoModule";

    public NativeDvicPhotoModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @DoNotStrip
    @ReactMethod
    public abstract void commitInspectionPhotos(String str, Promise promise);

    @DoNotStrip
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String fetchThumbnail(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @DoNotStrip
    @ReactMethod
    public abstract void removePhoto(String str, Promise promise);

    @DoNotStrip
    @ReactMethod
    public abstract void resumeUpload();

    @DoNotStrip
    @ReactMethod
    public abstract void storePhoto(String str, String str2, ReadableMap readableMap, Promise promise);
}
