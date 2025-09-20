package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:abm.class */
public final class abm extends Vector {
    public static abm a = new abm();
    public static abm b = new abm();

    public final void a() {
        for (int size = size() - 1; size >= 0; size--) {
            di diVar = (di) elementAt(size);
            if (diVar != null) {
                diVar.a();
                if (diVar.i) {
                    removeElementAt(size);
                }
            }
        }
    }

    public final void a(Graphics graphics) {
        for (int i = 0; i < size(); i++) {
            di diVar = (di) elementAt(i);
            if (diVar != null) {
                diVar.a(graphics);
            }
        }
    }

    public static void a(int i, int i2, int i3) {
        b.addElement(new di(i, i2, i3));
    }

    public static void a(di diVar) {
        b.addElement(diVar);
    }

    public static void b(int i, int i2, int i3) {
        a.addElement(new di(i, i2, i3));
    }

    public static void b(di diVar) {
        a.addElement(diVar);
    }
}
