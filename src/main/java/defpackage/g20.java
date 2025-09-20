package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:g20.class */
public final class g20 extends Thread implements gj {
    public static int d;
    public static String[] b = {"OFF", "ON"};
    public static boolean e;

    public static String b() {
        return new StringBuffer("All dòng: ").append(b[d]).toString();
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
                    hr.t = abbb.z;
                    hr.r = abbb.q;
                    int n = hr.t.d ? 1 : 0;
                    short s = hr.t.a;
                    int n2 = hr.s.d ? 1 : 0;
                    short s2 = hr.s.a;
                    short s3 = hr.r.i;
                    go go2 = go.a();
                    abs abs2 = new abs((byte) -68);
                    try {
                        abs2.c().writeByte(5);
                        abs2.c().writeShort(s3);
                        abs2.c().writeShort(s2);
                        abs2.c().writeByte(n2);
                        abs2.c().writeShort(s);
                        abs2.c().writeByte(n);
                    } catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    go2.a.a(abs2);
                    yb.a(250L);
                    if (abbb.e.indexOf("Tăng tấn công") != -1 || abbb.e.indexOf("Giảm st ma") != -1 || abbb.e.indexOf("Giảm st vật") != -1 || abbb.e.indexOf("Phản st") != -1 || abbb.e.indexOf("Xuyên giáp") != -1) {
                        d = 0;
                        abj.a("Ra rồi kìa...........");
                    }
                    hr hr = new hr();
                    hr.a((byte) 4, true);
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
