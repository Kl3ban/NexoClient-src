package nx;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class co {
   public static final List<cn> a = new ArrayList<>();
   public static cg b;
   public static dv c;
   public static ab d;
   public static an e;
   public static af f;
   public static ag g;
   public static ci h;
   public static ai i;
   public static s j;
   public static dt k;
   public static ad l;
   public static du m;
   public static al n;
   public static dm o;
   public static dc p;
   public static y q;
   public static av r;
   public static am s;
   public static bm t;
   public static bk u;
   public static cx v;
   public static bj w;
   public static ah x;
   public static cv y;
   public static cu z;
   public static t A;
   public static x B;
   public static bi C;
   public static bg D;
   public static bh E;
   public static cr F;
   public static dr G;
   public static be H;
   public static bo I;
   public static bu J;
   public static ck K;
   public static dl L;
   public static dn M;
   public static dw N;
   public static db O;
   public static bd P;
   public static dx Q;
   public static dd R;
   public static ax S;
   public static bt T;
   public static ds U;
   public static cd V;
   public static ch W;
   public static bb X;
   public static aa Y;
   public static ao Z;
   public static br aa;
   public static dh ab;
   public static dk ac;
   public static ct ad;
   public static ae ae;
   public static v af;
   public static az ag;
   public static aj ah;
   public static cl ai;
   public static di aj;
   public static da ak;
   public static ak al;
   public static bl am;
   public static ac an;
   public static w ao;
   public static ba ap;
   public static df aq;
   public static cp ar;
   public static dy as;
   public static cm at;
   public static cb au;
   public static ca av;
   public static as aw;
   public static bs ax;
   public static u ay;
   public static dq az;
   public static ap aA;
   public static bq aB;
   public static dz aC;
   public static cq aD;
   public static dj aE;
   public static z aF;
   public static bf aG;
   public static cy aH;
   public static cw aI;
   public static at aJ;
   public static bw aK;
   public static bp aL;
   public static cz aM;

   private co() {
   }

   public static void a() {
      b = a(new cg());
      c = a(new dv());
      d = a(new ab());
      e = a(new an());
      f = a(new af());
      g = a(new ag());
      h = a(new ci());
      i = a(new ai());
      j = a(new s());
      k = a(new dt());
      l = a(new ad());
      m = a(new du());
      n = a(new al());
      s = a(new am());
      t = a(new bm());
      u = a(new bk());
      v = a(new cx());
      w = a(new bj());
      x = a(new ah());
      y = a(new cv());
      z = a(new cu());
      A = a(new t());
      B = a(new x());
      C = a(new bi());
      D = a(new bg());
      E = a(new bh());
      F = a(new cr());
      G = a(new dr());
      H = a(new be());
      I = a(new bo());
      J = a(new bu());
      K = a(new ck());
      L = a(new dl());
      M = a(new dn());
      N = a(new dw());
      O = a(new db());
      P = a(new bd());
      Q = a(new dx());
      R = a(new dd());
      S = a(new ax());
      T = a(new bt());
      U = a(new ds());
      V = a(new cd());
      W = a(new ch());
      X = a(new bb());
      Y = a(new aa());
      Z = a(new ao());
      aa = a(new br());
      ab = a(new dh());
      ac = a(new dk());
      ad = a(new ct());
      ae = a(new ae());
      af = a(new v());
      ag = a(new az());
      ah = a(new aj());
      ai = a(new cl());
      aj = a(new di());
      ak = a(new da());
      al = a(new ak());
      am = a(new bl());
      an = a(new ac());
      ao = a(new w());
      ap = a(new ba());
      aq = a(new df());
      ar = a(new cp());
      as = a(new dy());
      at = a(new cm());
      au = a(new cb());
      aw = a(new as());
      ax = a(new bs());
      ay = a(new u());
      az = a(new dq());
      aA = a(new ap());
      aB = a(new bq());
      aC = a(new dz());
      aD = a(new cq());
      aE = a(new dj());
      o = a(new dm());
      aF = a(new z());
      aG = a(new bf());
      aH = a(new cy());
      aI = a(new cw());
      p = a(new dc());
      q = a(new y());
      av = a(new ca());
      r = a(new av());
      by.a(co::a);
      aJ = a(new at());
      aK = a(new bw());
      aL = a(new bp());
      aM = a(new cz());
      nx.a.a();
      nx.r.a(FabricLoader.getInstance().getConfigDir());
   }

   public static void a(Entity var0, int var1) {
      if (var0 != null) {
         if (var1 == 35 && az != null && az.m()) {
            az.a(var0);
         }

         if (var1 == 3 && var0 instanceof LivingEntity var2) {
            a(var2);
         }
      }
   }

   public static void a(LivingEntity var0) {
      if (W != null) {
         W.a(var0);
      }

      if (az != null) {
         az.b(var0);
      }
   }

   public static void a(Component var0) {
      if (var0 != null && W != null) {
         W.a(var0.getString());
      }
   }

   private static <M extends cn> M a(M var0) {
      a.add(var0);
      return (M)var0;
   }

   public static List<cn> a(ar var0) {
      return a.stream().filter(var1 -> var1.A == var0).toList();
   }

   public static void b() {
      for (cn var1 : a) {
         if (!var1.a_()) {
            var1.a_(false);
         }
      }
   }
}
