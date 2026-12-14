package com.scandit.datacapture.tools.internal.module.mapmaker;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes19.dex */
public abstract class S {
    public static void a(boolean z2, String str, t tVar) {
        String string;
        if (z2) {
            return;
        }
        int i2 = 0;
        Object[] objArr = {tVar};
        try {
            string = String.valueOf(tVar);
        } catch (Exception e2) {
            String str2 = tVar.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(tVar));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e2);
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("<", str2, " threw ");
            sbM.append(e2.getClass().getName());
            sbM.append(">");
            string = sbM.toString();
        }
        objArr[0] = string;
        StringBuilder sb = new StringBuilder(str.length() + 16);
        int i3 = 0;
        while (i2 < 1) {
            int iIndexOf = str.indexOf("%s", i3);
            if (iIndexOf == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i2]);
            i3 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < 1) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i4 = i2 + 1; i4 < 1; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(AbstractJsonLexerKt.END_LIST);
        }
        throw new IllegalStateException(sb.toString());
    }
}
