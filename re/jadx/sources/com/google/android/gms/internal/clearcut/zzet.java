package com.google.android.gms.internal.clearcut;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes8.dex */
public final class zzet {
    public static String zzc(zzbb zzbbVar) {
        String str;
        StringBuilder sb = new StringBuilder(zzbbVar.size());
        for (int i2 = 0; i2 < zzbbVar.size(); i2++) {
            int iZzj = zzbbVar.zzj(i2);
            if (iZzj == 34) {
                str = "\\\"";
            } else if (iZzj == 39) {
                str = "\\'";
            } else if (iZzj != 92) {
                switch (iZzj) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iZzj < 32 || iZzj > 126) {
                            sb.append(AbstractJsonLexerKt.STRING_ESC);
                            sb.append((char) (((iZzj >>> 6) & 3) + 48));
                            sb.append((char) (((iZzj >>> 3) & 7) + 48));
                            iZzj = (iZzj & 7) + 48;
                        }
                        sb.append((char) iZzj);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
