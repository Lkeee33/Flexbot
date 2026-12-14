package org.apache.commons.math3.exception.util;

import java.io.Serializable;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes20.dex */
public final class ExceptionContext implements Serializable {
    private static final long serialVersionUID = -6024911025449780478L;
    public final ArrayList msgPatterns = new ArrayList();
    public final ArrayList msgArguments = new ArrayList();

    public ExceptionContext() {
        new HashMap();
    }

    public final void addMessage(Localizable localizable, Object... objArr) {
        this.msgPatterns.add(localizable);
        this.msgArguments.add(ArgUtils.flatten(objArr));
    }

    public final String getMessage(Locale locale) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.msgPatterns;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(new MessageFormat(((Localizable) arrayList.get(i3)).getLocalizedString(locale), locale).format((Object[]) this.msgArguments.get(i3)));
            i2++;
            if (i2 < size) {
                sb.append(": ");
            }
        }
        return sb.toString();
    }
}
