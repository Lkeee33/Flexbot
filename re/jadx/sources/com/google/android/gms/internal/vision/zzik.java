package com.google.android.gms.internal.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes10.dex */
public final class zzik {
    public static String zzd(zzeo zzeoVar) {
        StringBuilder sb = new StringBuilder(zzeoVar.size());
        for (int i2 = 0; i2 < zzeoVar.size(); i2++) {
            byte bZzai = zzeoVar.zzai(i2);
            if (bZzai == 34) {
                sb.append("\\\"");
            } else if (bZzai == 39) {
                sb.append("\\'");
            } else if (bZzai != 92) {
                switch (bZzai) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZzai < 32 || bZzai > 126) {
                            sb.append(AbstractJsonLexerKt.STRING_ESC);
                            sb.append((char) (((bZzai >>> 6) & 3) + 48));
                            sb.append((char) (((bZzai >>> 3) & 7) + 48));
                            sb.append((char) ((bZzai & 7) + 48));
                        } else {
                            sb.append((char) bZzai);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
