package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import com.facebook.react.bridge.ReactContext;
import java.util.HashMap;

/* JADX INFO: loaded from: classes15.dex */
@SuppressLint({"ViewConstructor"})
public class FilterPrimitiveView extends DefinitionView {
    public final FilterRegion mFilterSubregion;
    public String mResult;

    public FilterPrimitiveView(ReactContext reactContext) {
        super(reactContext);
        this.mFilterSubregion = new FilterRegion();
    }

    public static Bitmap getSource(HashMap<String, Bitmap> map, Bitmap bitmap, String str) {
        Bitmap bitmap2 = str != null ? map.get(str) : null;
        return bitmap2 != null ? bitmap2 : bitmap;
    }

    public Bitmap applyFilter(HashMap<String, Bitmap> map, Bitmap bitmap) {
        return null;
    }

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
    }
}
