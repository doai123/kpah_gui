package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:x30.class */
public final class x30 extends Thread implements gj {
    public static int d;
    public static String[] b = {"OFF", "ON"};
    public static boolean e;

    public static String b() {
        return new StringBuffer("Băng Lan 0.4% : ").append(b[d]).toString();
    }

    @Override // defpackage.gj
    public final void a() {
        int i = d + 1;
        d = i;
        if (i >= b.length) {
            d = 0;
        }
        acv.u.c = 3;
        if (d == 1) {
            start();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        while (d != 0 && d < b.length) {
            switch (d) {
                case 1:
                    hr.s = abbb.k;
                    hr.r = abbb.q;
                    go.a().a(hr.r.i, 1, (int) hr.s.a, hr.s.d ? 1 : 0);
                    yb.a(250L);
                    if (abbb.e.indexOf("Băng") != -1 && (abbb.e.indexOf("0.4") != -1 || abbb.e.indexOf("0.5") != -1)) {
                        d = 0;
                        abj.a("Ra rồi kia.........");
                    }
                    hr hr = new hr();
                    hr.a((byte) 0, true);
                    try {
                        Thread.sleep(100L);
                        break;
                    } catch (Exception e2) {
                        break;
                    }
                    break;
            }
        }
    }

    public static void cinitclone() {
        d = 0;
        b = new String[]{"OFF", "ON"};
    }

    public static void clears() {
        d = 0;
        b = null;
        e = false;
    }
}
