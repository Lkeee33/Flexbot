package net.zetetic.database;

import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.StaleDataException;

/* JADX INFO: loaded from: classes20.dex */
public abstract class AbstractWindowedCursor extends AbstractCursor {
    public CursorWindow mWindow;

    public final void checkPosition() {
        if (-1 == this.mPos || getCount() == this.mPos) {
            throw new CursorIndexOutOfBoundsException(this.mPos, getCount());
        }
        if (this.mWindow == null) {
            throw new StaleDataException("Attempting to access a closed CursorWindow.Most probable cause: cursor is deactivated prior to calling this method.");
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public final void copyStringToBuffer(int i2, CharArrayBuffer charArrayBuffer) {
        CursorWindow cursorWindow = this.mWindow;
        int i3 = this.mPos;
        if (charArrayBuffer == null) {
            cursorWindow.getClass();
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        char[] charArray = cursorWindow.getString(i3, i2).toCharArray();
        charArrayBuffer.data = charArray;
        charArrayBuffer.sizeCopied = charArray.length;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public final byte[] getBlob(int i2) {
        checkPosition();
        return this.mWindow.getBlob(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final double getDouble(int i2) {
        checkPosition();
        return this.mWindow.getDouble(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final float getFloat(int i2) {
        checkPosition();
        return (float) this.mWindow.getDouble(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final int getInt(int i2) {
        checkPosition();
        return (int) this.mWindow.getLong(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final long getLong(int i2) {
        checkPosition();
        return this.mWindow.getLong(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final short getShort(int i2) {
        checkPosition();
        return (short) this.mWindow.getLong(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final String getString(int i2) {
        checkPosition();
        return this.mWindow.getString(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final int getType(int i2) {
        return this.mWindow.getType(this.mPos, i2);
    }

    @Override // android.database.Cursor
    public final boolean isNull(int i2) {
        return this.mWindow.getType(this.mPos, i2) == 0;
    }

    @Override // net.zetetic.database.AbstractCursor
    public final void onDeactivateOrClose() {
        super.onDeactivateOrClose();
        CursorWindow cursorWindow = this.mWindow;
        if (cursorWindow != null) {
            cursorWindow.releaseReference();
            this.mWindow = null;
        }
    }
}
