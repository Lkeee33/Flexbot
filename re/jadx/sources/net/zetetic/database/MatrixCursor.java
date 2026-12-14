package net.zetetic.database;

import android.database.CursorIndexOutOfBoundsException;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes20.dex */
public class MatrixCursor extends AbstractCursor {
    public final int columnCount;
    public final String[] columnNames;
    public final Object[] data;

    public class RowBuilder {
    }

    public MatrixCursor(String[] strArr) {
        this(strArr, 16);
    }

    public MatrixCursor(String[] strArr, int i2) {
        this.columnNames = strArr;
        int length = strArr.length;
        this.columnCount = length;
        this.data = new Object[length * (i2 < 1 ? 1 : i2)];
    }

    public final Object get(int i2) {
        int i3 = this.columnCount;
        if (i2 < 0 || i2 >= i3) {
            throw new CursorIndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "Requested column: ", ", # of columns: "));
        }
        int i4 = this.mPos;
        if (i4 < 0) {
            throw new CursorIndexOutOfBoundsException("Before first row.");
        }
        if (i4 >= 0) {
            throw new CursorIndexOutOfBoundsException("After last row.");
        }
        return this.data[(i4 * i3) + i2];
    }

    @Override // android.database.Cursor
    public final String[] getColumnNames() {
        return this.columnNames;
    }

    @Override // android.database.Cursor
    public final int getCount() {
        return 0;
    }

    @Override // android.database.Cursor
    public final double getDouble(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return 0.0d;
        }
        return obj instanceof Number ? ((Number) obj).doubleValue() : Double.parseDouble(obj.toString());
    }

    @Override // android.database.Cursor
    public final float getFloat(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return 0.0f;
        }
        return obj instanceof Number ? ((Number) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    @Override // android.database.Cursor
    public final int getInt(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return 0;
        }
        return obj instanceof Number ? ((Number) obj).intValue() : Integer.parseInt(obj.toString());
    }

    @Override // android.database.Cursor
    public final long getLong(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return 0L;
        }
        return obj instanceof Number ? ((Number) obj).longValue() : Long.parseLong(obj.toString());
    }

    @Override // android.database.Cursor
    public final short getShort(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return (short) 0;
        }
        return obj instanceof Number ? ((Number) obj).shortValue() : Short.parseShort(obj.toString());
    }

    @Override // android.database.Cursor
    public final String getString(int i2) {
        Object obj = get(i2);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // android.database.Cursor
    public final int getType(int i2) {
        return DatabaseUtils.getTypeOfObject(get(i2));
    }

    @Override // android.database.Cursor
    public final boolean isNull(int i2) {
        return get(i2) == null;
    }

    @Override // net.zetetic.database.AbstractCursor
    public final void onMove(int i2) {
    }
}
