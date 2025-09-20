package defpackage;

/* loaded from: KPAH_225.jar:gz.class */
public final class gz {
    public short a;
    public short b;
    private int e;
    public int c = 0;
    public boolean d = false;

    public gz() {
    }

    public gz(int i) {
        this.a = (byte) i;
    }

    public static gz a(short s) {
        for (int i = 0; i < sc.g.size(); i++) {
            gz gzVar = (gz) sc.g.elementAt(i);
            if (gzVar.a == s) {
                return gzVar;
            }
        }
        return null;
    }

    public static gz b(short s) {
        for (int i = 0; i < sc.g.size(); i++) {
            gz gzVar = (gz) sc.g.elementAt(i);
            if (gzVar.b == s) {
                return gzVar;
            }
        }
        return null;
    }

    public static gz a(gz gzVar, gz gzVar2) {
        gzVar2.a = gzVar.a;
        gzVar2.c = gzVar.c;
        gzVar2.e = gzVar.e;
        gzVar2.b = gzVar.b;
        return gzVar2;
    }
}
