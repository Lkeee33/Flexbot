package com.scandit.datacapture.core.internal.sdk.source;

import com.scandit.datacapture.core.internal.module.common.geometry.NativeAxis;
import com.scandit.datacapture.core.internal.sdk.data.NativeCameraCaptureParameters;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeCameraFrameData {

    @DjinniGenerated
    public static final class CppProxy extends NativeCameraFrameData {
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

        private native NativeFrameData native_asFrameData(long j2);

        private native NativeCameraCaptureParameters native_getCaptureParameters(long j2);

        private native void native_release(long j2);

        private native void native_retain(long j2);

        private native byte[] native_takeBuffer(long j2);

        private native void native_update(long j2, int i2, int i3, byte[] bArr, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i4, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);

        private native void native_updateNv21(long j2, int i2, int i3, byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4, int i5, int i6, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i7, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public NativeFrameData asFrameData() {
            return native_asFrameData(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public NativeCameraCaptureParameters getCaptureParameters() {
            return native_getCaptureParameters(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public void release() {
            native_release(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public void retain() {
            native_retain(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public byte[] takeBuffer() {
            return native_takeBuffer(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public void update(int i2, int i3, byte[] bArr, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i4, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2) {
            native_update(this.nativeRef, i2, i3, bArr, nativeCameraFrameDataPool, i4, nativeAxis, nativeCameraCaptureParameters, l2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.source.NativeCameraFrameData
        public void updateNv21(int i2, int i3, byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4, int i5, int i6, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i7, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2) {
            native_updateNv21(this.nativeRef, i2, i3, bArr, byteBuffer, byteBuffer2, byteBuffer3, i4, i5, i6, nativeCameraFrameDataPool, i7, nativeAxis, nativeCameraCaptureParameters, l2);
        }
    }

    public static native NativeCameraFrameData create(int i2, int i3, byte[] bArr, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i4, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);

    public static native NativeCameraFrameData createEmpty();

    public static native NativeCameraFrameData createNv21FrameData(int i2, int i3, byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4, int i5, int i6, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i7, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);

    public static native byte[] getByteBuffer(NativeFrameData nativeFrameData);

    public abstract NativeFrameData asFrameData();

    public abstract NativeCameraCaptureParameters getCaptureParameters();

    public abstract void release();

    public abstract void retain();

    public abstract byte[] takeBuffer();

    public abstract void update(int i2, int i3, byte[] bArr, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i4, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);

    public abstract void updateNv21(int i2, int i3, byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4, int i5, int i6, NativeCameraFrameDataPool nativeCameraFrameDataPool, int i7, NativeAxis nativeAxis, NativeCameraCaptureParameters nativeCameraCaptureParameters, Long l2);
}
