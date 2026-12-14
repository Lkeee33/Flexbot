package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.id.data.IdSide;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeIdImages {

    @DjinniGenerated
    public static final class CppProxy extends NativeIdImages {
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

        private native byte[] native_getCroppedDocument(long j2, IdSide idSide);

        private native byte[] native_getFace(long j2);

        private native NativeFrameData native_getFrame(long j2, IdSide idSide);

        private native void native_setCroppedDocument(long j2, IdSide idSide, byte[] bArr);

        private native void native_setFace(long j2, byte[] bArr);

        private native void native_setFrame(long j2, IdSide idSide, NativeFrameData nativeFrameData);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public byte[] getCroppedDocument(IdSide idSide) {
            return native_getCroppedDocument(this.nativeRef, idSide);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public byte[] getFace() {
            return native_getFace(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public NativeFrameData getFrame(IdSide idSide) {
            return native_getFrame(this.nativeRef, idSide);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public void setCroppedDocument(IdSide idSide, byte[] bArr) {
            native_setCroppedDocument(this.nativeRef, idSide, bArr);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public void setFace(byte[] bArr) {
            native_setFace(this.nativeRef, bArr);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeIdImages
        public void setFrame(IdSide idSide, NativeFrameData nativeFrameData) {
            native_setFrame(this.nativeRef, idSide, nativeFrameData);
        }
    }

    public static native NativeIdImages create();

    public abstract byte[] getCroppedDocument(IdSide idSide);

    public abstract byte[] getFace();

    public abstract NativeFrameData getFrame(IdSide idSide);

    public abstract void setCroppedDocument(IdSide idSide, byte[] bArr);

    public abstract void setFace(byte[] bArr);

    public abstract void setFrame(IdSide idSide, NativeFrameData nativeFrameData);
}
