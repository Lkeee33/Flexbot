package com.google.android.play.core.splitinstall.internal;

import a.Q$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.google.android.play.core.splitinstall.SplitInstallException;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzbx extends RuntimeException {
    public static Object zzc(Callable callable) {
        callable.getClass();
        try {
            return callable.call();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new zzbx("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", e3);
        }
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized Exception getCause() {
        Throwable cause;
        cause = super.getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public final Exception zzb() {
        int iIndexOf;
        String strM;
        Class[] clsArr = {SplitInstallException.class};
        int i2 = 0;
        for (int i3 = 0; i3 <= 0; i3++) {
            Class cls = clsArr[i3];
            if (RuntimeException.class.isAssignableFrom(cls)) {
                Object[] objArr = new Object[2];
                objArr[0] = "getCause";
                objArr[1] = cls;
                for (int i4 = 0; i4 < 2; i4++) {
                    Object obj = objArr[i4];
                    if (obj == null) {
                        strM = "null";
                    } else {
                        try {
                            strM = obj.toString();
                        } catch (Exception e2) {
                            String strM2 = Exif$$ExternalSyntheticOutline0.m(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM2), (Throwable) e2);
                            strM = Q$$ExternalSyntheticOutline0.m("<", strM2, " threw ", e2.getClass().getName(), ">");
                        }
                    }
                    objArr[i4] = strM;
                }
                StringBuilder sb = new StringBuilder(118);
                int i5 = 0;
                while (i2 < 2 && (iIndexOf = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", i5)) != -1) {
                    sb.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i5, iIndexOf);
                    sb.append(objArr[i2]);
                    i5 = iIndexOf + 2;
                    i2++;
                }
                sb.append((CharSequence) "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", i5, 86);
                if (i2 < 2) {
                    sb.append(" [");
                    sb.append(objArr[i2]);
                    for (int i6 = i2 + 1; i6 < 2; i6++) {
                        sb.append(", ");
                        sb.append(objArr[i6]);
                    }
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
                throw new IllegalArgumentException(sb.toString());
            }
        }
        if (SplitInstallException.class.isInstance(getCause())) {
            return (Exception) SplitInstallException.class.cast(getCause());
        }
        Exception cause = getCause();
        ClassCastException classCastException = new ClassCastException(MetricSchema$$ExternalSyntheticOutline3.m(SplitInstallException.class, "getCause(", ") doesn't match underlying exception"));
        classCastException.initCause(cause);
        throw classCastException;
    }
}
