package defpackage;

import java.io.IOException;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:acv.class */
public final class acv extends Canvas implements Runnable, CommandListener {
    public static acv a;
    private static boolean N;
    public static boolean b;
    public static boolean f;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    private static boolean O;
    public static aae q;
    public static boolean r;
    public static abj s;
    public static xw v;
    public static hc w;
    private static we P;
    public static gy y;
    public static boolean A;
    public static Image C;
    private static Command Q;
    public static int D;
    public static int E;
    public static boolean F;
    public static boolean H;
    public static ju I;
    public static kj J;
    public static boolean K;
    private int T;
    public static s L;
    public static boolean[] c = new boolean[14];
    public static boolean[] d = new boolean[14];
    public static boolean[] e = new boolean[14];
    public static Random t = new Random(System.currentTimeMillis());
    public static dp u = new dp();
    public static pp x = new pp();
    public static boolean z = false;
    public static boolean B = false;
    private static Object R = new Object();
    public static boolean G = false;
    private static boolean S = false;
    public static String[] M = {"t_hang", "t_thanh"};
    private static pp U = new pp();
    private static int V = 0;

    public acv() {
        z = true;
        a = this;
        this.T = aai.c("loadClearRMS");
        if (this.T == -1) {
            aai.a();
            aai.a("loadClearRMS", 1);
        }
        setFullScreenMode(true);
        System.gc();
        O = getKeyCode(8) == -20;
        k();
        new Thread(yi.S).start();
        a();
        boolean z2 = System.getProperty("microedition.platform").indexOf("RIM") == 0;
        A = z2;
        if (z2) {
            setCommandListener(this);
            Q = new Command("Menu", 1, 1);
            addCommand(Q);
        }
        I = new ju();
        if (m * n >= 70400) {
            K = hasPointerEvents();
        }
        if (m < 200) {
            r = true;
        }
        if (aai.a(M[0]) == null) {
            b = true;
        }
    }

    public static Image a() {
        Image imageCreateImage = C;
        if (imageCreateImage == null) {
            try {
                imageCreateImage = Image.createImage("/logo.png");
                C = imageCreateImage;
            } catch (IOException e2) {
                imageCreateImage.printStackTrace();
            }
        }
        return C;
    }

    public static void b() {
        String string = new StringBuffer("socket://").append(yv.c[yv.a]).append(":").append((int) yv.d[yv.a]).toString();
        System.out.println(new StringBuffer("ket noi ").append(string).toString());
        if (A) {
            string = B ? new StringBuffer(String.valueOf(string)).append(";interface=wifi").toString() : new StringBuffer(String.valueOf(string)).append(";deviceside=true").toString();
        }
        aco.a().a(string);
    }

    public final void c() {
        s = new abj();
        v = new xw();
        y = new gy();
        J = new kj();
        L = new s("", new wb(this));
    }

    private static void k() {
        m = a.getWidth();
        n = a.getHeight();
    }

    public final void sizeChanged(int i2, int i3) {
        k();
        if (hasPointerEvents()) {
            if (bg.m == null) {
                acf.b("/main.sh");
                bg.m = acf.a("bpa");
                we.b = aab.a("ar2", 4, 6);
            }
            P = new we();
            F = false;
        }
        o = m / 2;
        p = n / 2;
        if (q != null) {
            if (q == v) {
                v.b();
            }
            s.b();
            if (q == nu.a) {
                nu.e().b();
            }
            if (q == na.a) {
                na.e().b();
            }
            if (q == wc.a) {
                wc.e().b();
            }
            if (q == act.a) {
                act.e().b();
            }
            if (q == g.a) {
                g.e().b();
            }
            q.b();
            yi.a();
            if (w == y) {
                y.a();
            }
        }
    }

    public final void d() {
        if (!S) {
            new Thread(this).start();
        }
        S = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        N = true;
        while (true) {
            Object r0 = N;
            if (r0 == 0) {
                return;
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = l + 1;
                l = i2;
                if (i2 > 10000) {
                    l = 0;
                }
                if (G) {
                    P.a();
                }
                if (u.a) {
                    u.b();
                    u.d();
                }
                if (w != null) {
                    w.b();
                }
                if (q != null) {
                    q.d();
                    if (!u.a && w == null) {
                        q.c();
                    }
                }
                if (V > 0) {
                    int i3 = V - 1;
                    V = i3;
                    if (i3 == 0 && w == null) {
                        w = U;
                    }
                }
                f();
                repaint();
                if (A) {
                    r0 = R;
                    synchronized (r0) {
                        try {
                            r0 = R;
                            r0.wait(1000L);
                        } catch (InterruptedException e2) {
                            r0.printStackTrace();
                        }
                    }
                } else {
                    serviceRepaints();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 < 40) {
                    try {
                        Thread.sleep(40 - jCurrentTimeMillis2);
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Thread.sleep(1L);
                }
            } catch (Exception e3) {
                r0.printStackTrace();
            }
        }
    }

    public final void keyPressed(int i2) {
        if (z) {
            return;
        }
        if (!O) {
            if (A) {
                switch (i2) {
                    case -8:
                        boolean[] zArr = e;
                        c[5] = true;
                        zArr[5] = true;
                        return;
                    case 1:
                        boolean[] zArr2 = e;
                        c[2] = true;
                        zArr2[2] = true;
                        return;
                    case 2:
                        boolean[] zArr3 = e;
                        c[4] = true;
                        zArr3[4] = true;
                        return;
                    case 5:
                        boolean[] zArr4 = e;
                        c[6] = true;
                        zArr4[6] = true;
                        return;
                    case 6:
                        boolean[] zArr5 = e;
                        c[8] = true;
                        zArr5[8] = true;
                        return;
                    default:
                        if (q == s) {
                            switch (i2) {
                                case 101:
                                    boolean[] zArr6 = e;
                                    c[2] = true;
                                    zArr6[2] = true;
                                    break;
                                case 102:
                                    boolean[] zArr7 = e;
                                    c[6] = true;
                                    zArr7[6] = true;
                                    break;
                                case 115:
                                    boolean[] zArr8 = e;
                                    c[4] = true;
                                    zArr8[4] = true;
                                    break;
                                case 120:
                                    boolean[] zArr9 = e;
                                    c[8] = true;
                                    zArr9[8] = true;
                                    break;
                            }
                            return;
                        }
                        break;
                }
            }
        } else {
            switch (i2) {
                case -23:
                    i2 = -8;
                    break;
                case -22:
                case 22:
                    i2 = -7;
                    break;
                case -21:
                case 21:
                    i2 = -6;
                    break;
                case -20:
                    i2 = -5;
                    break;
                case -6:
                    i2 = -2;
                    break;
                case -5:
                    i2 = -4;
                    break;
                case -2:
                    i2 = -3;
                    break;
            }
        }
        if (i2 == 10) {
            i2 = -5;
        }
        if (!q.a(i2)) {
            int i3 = i2;
            switch (i3) {
                case -22:
                case -7:
                    boolean[] zArr10 = e;
                    c[13] = true;
                    zArr10[13] = true;
                    break;
                case -21:
                case -6:
                    boolean[] zArr11 = e;
                    c[12] = true;
                    zArr11[12] = true;
                    break;
                case -5:
                    boolean[] zArr12 = e;
                    c[5] = true;
                    zArr12[5] = true;
                    break;
                case 35:
                    boolean[] zArr13 = e;
                    c[11] = true;
                    zArr13[11] = true;
                    break;
                case 42:
                    boolean[] zArr14 = e;
                    c[10] = true;
                    zArr14[10] = true;
                    break;
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    if (w == null && q == s && !A && (!G || !we.a)) {
                        e[i3 - 48] = true;
                        c[i3 - 48] = true;
                        break;
                    }
                    break;
                default:
                    if (i3 < 65 || i3 > 122) {
                        switch (getGameAction(i3)) {
                            case 1:
                                boolean[] zArr15 = e;
                                c[2] = true;
                                zArr15[2] = true;
                                break;
                            case 2:
                                boolean[] zArr16 = e;
                                c[4] = true;
                                zArr16[4] = true;
                                break;
                            case 5:
                                boolean[] zArr17 = e;
                                c[6] = true;
                                zArr17[6] = true;
                                break;
                            case 6:
                                boolean[] zArr18 = e;
                                c[8] = true;
                                zArr18[8] = true;
                                break;
                            case 8:
                                boolean[] zArr19 = e;
                                c[5] = true;
                                zArr19[5] = true;
                                break;
                        }
                    }
                    break;
            }
        }
        if (w != null) {
            w.a(i2);
        }
    }

    public final void keyReleased(int i2) {
        if (z) {
        }
        if (O) {
            switch (i2) {
                case -23:
                    i2 = -8;
                    break;
                case -22:
                case 22:
                    i2 = -7;
                    break;
                case -21:
                case 21:
                    i2 = -6;
                    break;
                case -20:
                    i2 = -5;
                    break;
                case -6:
                    i2 = -2;
                    break;
                case -5:
                    i2 = -4;
                    break;
                case -2:
                    i2 = -3;
                    break;
            }
        } else if (A) {
            if (i2 == 27) {
                i2 = -7;
            }
            if (q == s) {
                switch (i2) {
                    case 101:
                        boolean[] zArr = e;
                        c[2] = false;
                        zArr[2] = false;
                        d[2] = true;
                        break;
                    case 102:
                        boolean[] zArr2 = e;
                        c[6] = false;
                        zArr2[6] = false;
                        d[6] = true;
                        break;
                    case 115:
                        boolean[] zArr3 = e;
                        c[4] = false;
                        zArr3[4] = false;
                        d[4] = true;
                        break;
                    case 120:
                        boolean[] zArr4 = e;
                        c[8] = false;
                        zArr4[8] = false;
                        d[8] = true;
                        break;
                }
            }
        }
        int i3 = i2;
        switch (i3) {
            case -22:
            case -7:
                e[13] = false;
                d[13] = true;
                break;
            case -21:
            case -6:
                e[12] = false;
                d[12] = true;
                break;
            case -5:
            case 10:
                e[5] = false;
                d[5] = true;
                break;
            case 35:
                e[11] = false;
                d[11] = true;
                break;
            case 42:
                e[10] = false;
                d[10] = true;
                break;
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                e[i3 - 48] = false;
                d[i3 - 48] = true;
                break;
            default:
                switch (getGameAction(i3)) {
                    case 1:
                        e[2] = false;
                        d[2] = true;
                        break;
                    case 2:
                        e[4] = false;
                        d[4] = true;
                        break;
                    case 5:
                        e[6] = false;
                        d[6] = true;
                        break;
                    case 6:
                        e[8] = false;
                        d[8] = true;
                        break;
                    case 8:
                        e[5] = false;
                        d[5] = true;
                        break;
                }
        }
    }

    protected final void pointerDragged(int i2, int i3) {
        j = i2;
        k = i3;
    }

    protected final void pointerPressed(int i2, int i3) {
        f = true;
        h = true;
        j = i2;
        k = i3;
        E = i2;
        D = i3;
    }

    protected final void pointerReleased(int i2, int i3) {
        f = false;
        g = true;
        H = true;
        h = false;
        i = true;
        j = i2;
        k = i3;
    }

    public static void e() {
        for (int i2 = 0; i2 < 14; i2++) {
            e[i2] = false;
        }
    }

    public static void f() {
        g = false;
        H = false;
        i = false;
        for (int i2 = 0; i2 < 14; i2++) {
            c[i2] = false;
        }
    }

    public static void a(Graphics graphics) {
        graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
        graphics.setClip(0, 0, m, n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    protected final void paint(Graphics graphics) {
        try {
            if (q != null) {
                q.a(graphics);
            }
            if (w != null) {
                w.a(graphics);
            }
            if (u.a) {
                u.b(graphics);
            }
            if (z) {
                a(graphics);
                graphics.setColor(0);
                graphics.fillRect(0, 0, getWidth(), getHeight());
                graphics.drawImage(C, getWidth() >> 1, getHeight() >> 1, 3);
            }
            if (G) {
                P.a(graphics);
            }
            if (A) {
                Object r0 = R;
                synchronized (r0) {
                    R.notify();
                    r0 = r0;
                }
            }
            abj.c(graphics);
        } catch (Exception unused) {
        }
        a(graphics);
    }

    public static int a(int i2) {
        return i2 > 0 ? i2 : -i2;
    }

    public static void g() {
        w = null;
    }

    public static void a(String str, String[] strArr, gj gjVar, gj gjVar2) {
        x.a = false;
        x.a(str, strArr, new s("Có", gjVar), new s("", gjVar), new s("Không", gjVar2));
        w = x;
    }

    public static void a(String str, boolean z2) {
        abbb.e = str;
        abbb.ee = str;
        x.a = z2;
        x.a(str, new s("OK", new wf()), (s) null, (s) null);
        w = x;
    }

    public static void a(String[] strArr) {
        x.a = false;
        x.a(strArr, new s("OK", new wd()), (s) null, (s) null);
        w = x;
    }

    public static void a(String str) {
        a(str, false);
    }

    public static void a(String str, gj gjVar, gj gjVar2) {
        x.a = false;
        x.a(str, new s("Có", gjVar), new s("", gjVar), new s("Không", gjVar2));
        w = x;
    }

    public static void b(String str, boolean z2) {
        x.a = z2;
        x.a(str, (s) null, new s("Cancel", new wh()), (s) null);
        w = x;
    }

    public static void h() {
        x.a = false;
        x.a("Xin chờ...", (s) null, new s("Cancel", new wg()), (s) null);
        w = x;
    }

    public static void a(String str, boolean z2, int i2) {
        U.a = false;
        U.a(str, (s) null, new s("OK", new wj()), (s) null);
        V = i2;
    }

    public static void a(String str, gj gjVar) {
        x.a = false;
        x.a(str, (s) null, new s("OK", gjVar), (s) null);
        w = x;
    }

    public static void b(String str, gj gjVar) {
        x.a = false;
        x.a(str, new s("Có", gjVar), new s("", gjVar), new s("Không", new wi()));
        w = x;
    }

    public static boolean b(int i2) {
        if (!c[i2]) {
            return false;
        }
        c[i2] = false;
        return true;
    }

    public static String a(long j2) {
        String string = "";
        long j3 = (j2 / 1000) + 1;
        int i2 = 0;
        while (true) {
            if (i2 >= j3) {
                break;
            }
            if (j2 < 1000) {
                string = new StringBuffer(String.valueOf(j2)).append(string).toString();
                break;
            }
            long j4 = j2 % 1000;
            string = j4 == 0 ? new StringBuffer(".000").append(string).toString() : j4 < 10 ? new StringBuffer(".00").append(j4).append(string).toString() : j4 < 100 ? new StringBuffer(".0").append(j4).append(string).toString() : new StringBuffer(".").append(j4).append(string).toString();
            j2 /= 1000;
            i2++;
        }
        return string;
    }

    public static int i() {
        if (a(0, n - (aae.an << 1), 50, aae.an << 1)) {
            return 0;
        }
        if (a(o - 25, n - (aae.an << 1), 50, aae.an << 1)) {
            return 1;
        }
        return a(m - 50, n - (aae.an << 1), 50, aae.an << 1) ? 2 : -1;
    }

    public static boolean a(int i2, int i3, int i4, int i5) {
        return (f || g) && j >= i2 && j <= i2 + i4 && k >= i3 && k <= i3 + i5;
    }

    public static String a(long j2, int i2) {
        String string;
        string = "";
        string = j2 > 0 ? new StringBuffer(String.valueOf(string)).append(a(j2)).append("Xu").toString() : "";
        if (i2 > 0) {
            if (j2 > 0) {
                string = new StringBuffer(String.valueOf(string)).append(" - ").toString();
            }
            string = new StringBuffer(String.valueOf(string)).append(a(i2)).append("Luong").toString();
        }
        return string;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == Q) {
            c[12] = true;
        }
    }

    public static boolean b(int i2, int i3, int i4, int i5) {
        return (h || i) && j >= i2 && j <= i2 + i4 && k >= i3 && k <= i3 + i5;
    }

    public static int a(int i2, int i3) {
        return i2 + t.nextInt(i3 - i2);
    }

    public static boolean j() {
        return Math.abs(j - E) < 10 && Math.abs(k - D) < 10;
    }
}
