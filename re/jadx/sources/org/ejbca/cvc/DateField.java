package org.ejbca.cvc;

import androidx.media3.common.C;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes21.dex */
public final class DateField extends AbstractDataField {
    private static final int DATE_ARRAY_SIZE = 6;
    private static final DateFormat FORMAT_PRINTABLE;
    private static final TimeZone GMTTIMEZONE;
    private static final long serialVersionUID = 6092901788235446614L;
    public final Date date;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        GMTTIMEZONE = timeZone;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        FORMAT_PRINTABLE = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
    }

    public DateField(CVCTagEnum cVCTagEnum, Date date) {
        super(cVCTagEnum);
        Calendar calendar = Calendar.getInstance(GMTTIMEZONE);
        calendar.setTimeInMillis(date.getTime());
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.clear();
        calendar.set(i2, i3, i4);
        this.date = calendar.getTime();
    }

    public DateField(CVCTagEnum cVCTagEnum, byte[] bArr) {
        super(cVCTagEnum);
        if (bArr == null || bArr.length != 6) {
            StringBuilder sb = new StringBuilder("data argument must have length 6, was ");
            sb.append(bArr != null ? bArr.length : 0);
            throw new IllegalArgumentException(sb.toString());
        }
        int i2 = (bArr[0] * 10) + 2000 + bArr[1];
        int i3 = ((bArr[2] * 10) + bArr[3]) - 1;
        int i4 = (bArr[4] * 10) + bArr[5];
        Calendar calendar = Calendar.getInstance(GMTTIMEZONE);
        calendar.clear();
        if (cVCTagEnum == CVCTagEnum.EFFECTIVE_DATE) {
            calendar.set(i2, i3, i4, 0, 0, 0);
        } else {
            calendar.set(i2, i3, i4, 23, 59, 59);
        }
        this.date = calendar.getTime();
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final byte[] getEncoded() {
        Calendar calendar = Calendar.getInstance(GMTTIMEZONE);
        calendar.setTimeInMillis(this.date.getTime());
        int i2 = calendar.get(1) + C.PRIORITY_PROCESSING_FOREGROUND;
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(5);
        return new byte[]{(byte) (i2 / 10), (byte) (i2 % 10), (byte) (i3 / 10), (byte) (i3 % 10), (byte) (i4 / 10), (byte) (i4 % 10)};
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public final String valueAsText() {
        return FORMAT_PRINTABLE.format(this.date);
    }
}
