// Days Together Counter. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long dfc(long y, long m, long d) {
  if ((m <= 2L)) {
    y = (y - 1L);
  }
  long era = (y/400L);
  long yoe = (y - (era * 400L));
  long mp = 9L;
  if ((m > 2L)) {
    mp = (m - 3L);
  } else {
    mp = (m + 9L);
  }
  long doy = (((((153L * mp) + 2L)/5L) + d) - 1L);
  long doe = ((((yoe * 365L) + (yoe/4L)) - (yoe/100L)) + doy);
  return (((era * 146097L) + doe) - 719468L);
}
static long next_milestone(long days) {
  long a = (((days/100L) + 1L) * 100L);
  long b = (((days/365L) + 1L) * 365L);
  if ((a < b)) {
    return a;
  }
  return b;
}
public static void main(String[] args) {
  long s = dfc(2023L, 2L, 14L);
  long e = dfc(2026L, 12L, 1L);
  long n = (e - s);
  System.out.println(("days together: " + String.valueOf(n)));
  System.out.println(("next milestone: day " + String.valueOf(next_milestone(n))));
  System.out.println(("days to go: " + String.valueOf((next_milestone(n) - n))));
}
}
