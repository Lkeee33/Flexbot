package net.zetetic.database.sqlcipher;

import android.text.TextUtils;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes20.dex */
public class SQLiteQueryBuilder {
    private static final String TAG = "SQLiteQueryBuilder";
    private static final Pattern sLimitPattern = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    private static void appendClause(StringBuilder sb, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sb.append(str);
        sb.append(str2);
    }

    public static void appendColumns(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            if (str != null) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
            }
        }
        sb.append(' ');
    }

    public static String buildQueryString(boolean z2, String str, String[] strArr, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        if (!TextUtils.isEmpty(str6) && !sLimitPattern.matcher(str6).matches()) {
            throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("invalid LIMIT clauses:", str6));
        }
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(120, "SELECT ");
        if (z2) {
            sbM.append("DISTINCT ");
        }
        if (strArr == null || strArr.length == 0) {
            sbM.append("* ");
        } else {
            appendColumns(sbM, strArr);
        }
        sbM.append("FROM ");
        sbM.append(str);
        appendClause(sbM, " WHERE ", str2);
        appendClause(sbM, " GROUP BY ", str3);
        appendClause(sbM, " HAVING ", str4);
        appendClause(sbM, " ORDER BY ", str5);
        appendClause(sbM, " LIMIT ", str6);
        return sbM.toString();
    }
}
