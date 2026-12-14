package net.minidev.asm;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes20.dex */
public class BasicFiledFilter implements FieldFilter {
    public static final BasicFiledFilter SINGLETON = new BasicFiledFilter();

    @Override // net.minidev.asm.FieldFilter
    public final boolean canUse(Method method) {
        return true;
    }
}
