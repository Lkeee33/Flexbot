package com.amazon.rabbit.coral;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes26.dex */
public class JsonReaderException extends IllegalStateException {
    private final ArrayList<String> mParsedObjectDescs;

    public JsonReaderException(IllegalStateException illegalStateException, String str) {
        super(illegalStateException);
        ArrayList<String> arrayList = new ArrayList<>();
        this.mParsedObjectDescs = arrayList;
        arrayList.add(str);
    }

    public void addObjectDesc(String str) {
        this.mParsedObjectDescs.add(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder("Stack of parsed objects:");
        int i2 = 1;
        for (String str : this.mParsedObjectDescs) {
            sb.append("\n#");
            sb.append(i2);
            sb.append(" ");
            sb.append(str.toString());
            i2++;
        }
        return sb.toString();
    }

    public ArrayList getParsedObjectDescs() {
        return this.mParsedObjectDescs;
    }
}
