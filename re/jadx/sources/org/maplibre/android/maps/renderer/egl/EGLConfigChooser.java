package org.maplibre.android.maps.renderer.egl;

import android.opengl.GLSurfaceView;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import org.maplibre.android.constants.MapLibreConstants;
import org.maplibre.android.log.Logger;
import org.maplibre.android.utils.Compare;

/* JADX INFO: loaded from: classes21.dex */
public class EGLConfigChooser implements GLSurfaceView.EGLConfigChooser {
    private static final int EGL_OPENGL_ES3_BIT = 64;
    private static final String TAG = "Mbgl-EGLConfigChooser";
    public final boolean translucentSurface;

    /* JADX INFO: renamed from: org.maplibre.android.maps.renderer.egl.EGLConfigChooser$1Config, reason: invalid class name */
    public final class C1Config implements Comparable<C1Config> {
        public final BufferFormat bufferFormat;
        public final EGLConfig config;
        public final DepthStencilFormat depthStencilFormat;
        public final int index;
        public final boolean isCaveat;

        public C1Config(BufferFormat bufferFormat, DepthStencilFormat depthStencilFormat, boolean z2, int i2, EGLConfig eGLConfig) {
            this.bufferFormat = bufferFormat;
            this.depthStencilFormat = depthStencilFormat;
            this.isCaveat = z2;
            this.index = i2;
            this.config = eGLConfig;
        }

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull C1Config c1Config) {
            C1Config c1Config2 = c1Config;
            int iCompare = Compare.compare(this.bufferFormat.value, c1Config2.bufferFormat.value);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Compare.compare(this.depthStencilFormat.value, c1Config2.depthStencilFormat.value);
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Compare.compare(this.isCaveat, c1Config2.isCaveat);
            if (iCompare3 != 0) {
                return iCompare3;
            }
            int iCompare4 = Compare.compare(this.index, c1Config2.index);
            if (iCompare4 != 0) {
                return iCompare4;
            }
            return 0;
        }
    }

    public enum BufferFormat {
        Format16Bit(3),
        Format32BitNoAlpha(1),
        Format32BitAlpha(2),
        Format24Bit(0),
        Unknown(4);

        int value;

        BufferFormat(int i2) {
            this.value = i2;
        }
    }

    public enum DepthStencilFormat {
        Format16Depth8Stencil(1),
        Format24Depth8Stencil(0);

        int value;

        DepthStencilFormat(int i2) {
            this.value = i2;
        }
    }

    public EGLConfigChooser() {
        this(false);
    }

    public EGLConfigChooser(boolean z2) {
        this.translucentSurface = z2;
    }

    public static int getConfigAttr(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i2) {
        int[] iArr = new int[1];
        if (!egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i2, iArr)) {
            Logger.e(TAG, String.format(MapLibreConstants.MAPLIBRE_LOCALE, "eglGetConfigAttrib(%d) returned error %d", Integer.valueOf(i2), Integer.valueOf(egl10.eglGetError())));
        }
        return iArr[0];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public final EGLConfig chooseConfig(@NonNull EGL10 egl10, EGLDisplay eGLDisplay) {
        boolean z2;
        EGLConfig eGLConfig;
        BufferFormat bufferFormat;
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            z2 = true;
        } else {
            String str2 = Build.MODEL;
            if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Android SDK built for x86") || ((Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT) || System.getProperty("ro.kernel.qemu") != null || Build.MANUFACTURER.contains("Genymotion"))) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        Logger.i(TAG, "In emulator: " + z2);
        int[] iArr = {12327, 12344, 12339, 4, 12320, 16, 12324, 5, 12323, 6, 12322, 5, 12321, this.translucentSurface ? 8 : 0, 12325, 16, 12326, 8, z2 ? 12344 : 12351, 12430, 12352, 64, 12344};
        int[] iArr2 = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, iArr, null, 0, iArr2)) {
            Logger.e(TAG, String.format(MapLibreConstants.MAPLIBRE_LOCALE, "eglChooseConfig(NULL) returned error %d", Integer.valueOf(egl10.eglGetError())));
        }
        if (iArr2[0] < 1) {
            Logger.e(TAG, "eglChooseConfig() returned no configs.");
        }
        int i2 = iArr2[0];
        EGLConfig[] eGLConfigArr = new EGLConfig[i2];
        EGL10 egl11 = egl10;
        EGLDisplay eGLDisplay2 = eGLDisplay;
        if (!egl11.eglChooseConfig(eGLDisplay2, iArr, eGLConfigArr, i2, iArr2)) {
            Logger.e(TAG, String.format(MapLibreConstants.MAPLIBRE_LOCALE, "eglChooseConfig() returned error %d", Integer.valueOf(egl11.eglGetError())));
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            EGLConfig eGLConfig2 = eGLConfigArr[i3];
            if (eGLConfig2 != null) {
                int i5 = i4 + 1;
                int configAttr = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12327);
                int configAttr2 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12320);
                int configAttr3 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12324);
                int configAttr4 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12323);
                int configAttr5 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12322);
                int configAttr6 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12321);
                getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12350);
                int configAttr7 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12325);
                int configAttr8 = getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12326);
                if ((configAttr7 == 24 || configAttr7 == 16) & (configAttr8 == 8) & (getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12338) == 0) & (getConfigAttr(egl11, eGLDisplay2, eGLConfig2, 12337) == 0)) {
                    if (configAttr2 == 16 && configAttr3 == 5 && configAttr4 == 6 && configAttr5 == 5 && configAttr6 == 0) {
                        bufferFormat = BufferFormat.Format16Bit;
                    } else if (configAttr2 == 32 && configAttr3 == 8 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 0) {
                        bufferFormat = BufferFormat.Format32BitNoAlpha;
                    } else if (configAttr2 == 32 && configAttr3 == 8 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8) {
                        bufferFormat = BufferFormat.Format32BitAlpha;
                    } else {
                        bufferFormat = (configAttr2 == 24 && configAttr3 == 8 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 0) ? BufferFormat.Format24Bit : BufferFormat.Unknown;
                    }
                    BufferFormat bufferFormat2 = bufferFormat;
                    DepthStencilFormat depthStencilFormat = (configAttr7 == 16 && configAttr8 == 8) ? DepthStencilFormat.Format16Depth8Stencil : DepthStencilFormat.Format24Depth8Stencil;
                    boolean z3 = configAttr != 12344;
                    if (bufferFormat2 != BufferFormat.Unknown) {
                        arrayList.add(new C1Config(bufferFormat2, depthStencilFormat, z3, i5, eGLConfig2));
                    }
                }
                i4 = i5;
            }
            i3++;
            egl11 = egl10;
            eGLDisplay2 = eGLDisplay;
            eGLConfigArr = eGLConfigArr;
        }
        Collections.sort(arrayList);
        if (arrayList.size() == 0) {
            Logger.e(TAG, "No matching configurations after filtering");
            eGLConfig = null;
        } else {
            C1Config c1Config = (C1Config) arrayList.get(0);
            if (c1Config.isCaveat) {
                Logger.w(TAG, "Chosen config has a caveat.");
            }
            eGLConfig = c1Config.config;
        }
        if (eGLConfig == null) {
            Logger.e(TAG, "No config chosen");
        }
        return eGLConfig;
    }
}
