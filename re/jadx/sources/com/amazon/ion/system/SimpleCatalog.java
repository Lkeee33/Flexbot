package com.amazon.ion.system;

import com.amazon.ion.IonMutableCatalog;
import com.amazon.ion.SymbolTable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes24.dex */
public class SimpleCatalog implements IonMutableCatalog, Iterable<SymbolTable> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Map<String, TreeMap<Integer, SymbolTable>> myTablesByName = new HashMap();

    public static Integer bestMatch(int i2, Iterable<Integer> iterable) {
        Integer num = null;
        int i3 = i2;
        for (Integer num2 : iterable) {
            int iIntValue = num2.intValue();
            if (i2 < i3) {
                if (i2 < iIntValue && iIntValue < i3) {
                    num = num2;
                    i3 = iIntValue;
                }
            } else if (i3 >= i2 || i3 < iIntValue) {
                num = num2;
                i3 = iIntValue;
            }
        }
        return num;
    }

    @Override // com.amazon.ion.IonCatalog
    public SymbolTable getTable(String str) {
        TreeMap<Integer, SymbolTable> treeMap;
        SymbolTable symbolTable;
        if (str == null) {
            throw new IllegalArgumentException("name is null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("name is empty");
        }
        synchronized (this.myTablesByName) {
            treeMap = this.myTablesByName.get(str);
        }
        if (treeMap == null) {
            return null;
        }
        synchronized (treeMap) {
            symbolTable = treeMap.get(treeMap.lastKey());
        }
        return symbolTable;
    }

    @Override // com.amazon.ion.IonCatalog
    public SymbolTable getTable(String str, int i2) {
        TreeMap<Integer, SymbolTable> treeMap;
        SymbolTable symbolTable;
        if (str == null) {
            throw new IllegalArgumentException("name is null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("name is empty");
        }
        if (i2 < 1) {
            throw new IllegalArgumentException("version is < 1");
        }
        synchronized (this.myTablesByName) {
            treeMap = this.myTablesByName.get(str);
        }
        if (treeMap == null) {
            return null;
        }
        synchronized (treeMap) {
            try {
                symbolTable = treeMap.get(Integer.valueOf(i2));
                if (symbolTable == null) {
                    symbolTable = treeMap.get(bestMatch(i2, treeMap.keySet()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return symbolTable;
    }

    @Override // java.lang.Iterable
    public Iterator<SymbolTable> iterator() {
        ArrayList arrayList;
        synchronized (this.myTablesByName) {
            try {
                arrayList = new ArrayList(this.myTablesByName.size());
                for (TreeMap<Integer, SymbolTable> treeMap : this.myTablesByName.values()) {
                    synchronized (treeMap) {
                        arrayList.addAll(treeMap.values());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList.iterator();
    }

    @Override // com.amazon.ion.IonMutableCatalog
    public void putTable(SymbolTable symbolTable) {
        if (symbolTable.isLocalTable() || symbolTable.isSystemTable() || symbolTable.isSubstitute()) {
            throw new IllegalArgumentException("table cannot be local or system or substitute table");
        }
        String name = symbolTable.getName();
        int version = symbolTable.getVersion();
        synchronized (this.myTablesByName) {
            try {
                TreeMap<Integer, SymbolTable> treeMap = this.myTablesByName.get(name);
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    this.myTablesByName.put(name, treeMap);
                }
                synchronized (treeMap) {
                    treeMap.put(Integer.valueOf(version), symbolTable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SymbolTable removeTable(String str, int i2) {
        SymbolTable symbolTableRemove;
        synchronized (this.myTablesByName) {
            try {
                TreeMap<Integer, SymbolTable> treeMap = this.myTablesByName.get(str);
                if (treeMap != null) {
                    synchronized (treeMap) {
                        try {
                            symbolTableRemove = treeMap.remove(Integer.valueOf(i2));
                            if (treeMap.isEmpty()) {
                                this.myTablesByName.remove(str);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    symbolTableRemove = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return symbolTableRemove;
    }
}
