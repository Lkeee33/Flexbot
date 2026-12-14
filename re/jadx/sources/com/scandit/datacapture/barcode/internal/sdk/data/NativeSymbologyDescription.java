package com.scandit.datacapture.barcode.internal.sdk.data;

import com.scandit.datacapture.barcode.data.Checksum;
import com.scandit.datacapture.barcode.data.Symbology;
import com.scandit.datacapture.core.data.Range;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSymbologyDescription {

    @DjinniGenerated
    public static final class CppProxy extends NativeSymbologyDescription {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native Range native_getActiveSymbolCountRange(long j2);

        private native HashSet<String> native_getAllExtensions(long j2);

        private native Range native_getDefaultSymbolCountRange(long j2);

        private native String native_getIdentifier(long j2);

        private native HashSet<String> native_getPublicExtensions(long j2);

        private native String native_getReadableName(long j2);

        private native EnumSet<Checksum> native_getSupportedChecksumsBits(long j2);

        private native Symbology native_getSymbology(long j2);

        private native boolean native_isAvailable(long j2);

        private native boolean native_isColorInvertible(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public Range getActiveSymbolCountRange() {
            return native_getActiveSymbolCountRange(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public HashSet<String> getAllExtensions() {
            return native_getAllExtensions(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public Range getDefaultSymbolCountRange() {
            return native_getDefaultSymbolCountRange(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public String getIdentifier() {
            return native_getIdentifier(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public HashSet<String> getPublicExtensions() {
            return native_getPublicExtensions(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public String getReadableName() {
            return native_getReadableName(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public EnumSet<Checksum> getSupportedChecksumsBits() {
            return native_getSupportedChecksumsBits(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public Symbology getSymbology() {
            return native_getSymbology(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public boolean isAvailable() {
            return native_isAvailable(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public boolean isColorInvertible() {
            return native_isColorInvertible(this.nativeRef);
        }

        @Override // com.scandit.datacapture.barcode.internal.sdk.data.NativeSymbologyDescription
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeSymbologyDescription create(Symbology symbology);

    public static native NativeSymbologyDescription symbologyDescriptionFromIdentifier(String str);

    public static native Symbology symbologyFromIdentifier(String str);

    public abstract Range getActiveSymbolCountRange();

    public abstract HashSet<String> getAllExtensions();

    public abstract Range getDefaultSymbolCountRange();

    public abstract String getIdentifier();

    public abstract HashSet<String> getPublicExtensions();

    public abstract String getReadableName();

    public abstract EnumSet<Checksum> getSupportedChecksumsBits();

    public abstract Symbology getSymbology();

    public abstract boolean isAvailable();

    public abstract boolean isColorInvertible();

    public abstract String toJson();
}
