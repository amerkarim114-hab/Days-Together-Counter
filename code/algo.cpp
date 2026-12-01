// Days Together Counter. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long dfc(long long y, long long m, long long d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  long long era = (y/400);
  long long yoe = (y - (era * 400));
  long long mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  long long doy = (((((153 * mp) + 2)/5) + d) - 1);
  long long doe = ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
long long next_milestone(long long days) {
  long long a = (((days/100) + 1) * 100);
  long long b = (((days/365) + 1) * 365);
  if ((a < b)) {
    return a;
  }
  return b;
}
int main() {
  long long s = dfc(2023, 2, 14);
  long long e = dfc(2026, 12, 1);
  long long n = (e - s);
  std::cout << ("days together: " + std::to_string(n)) << "\n";
  std::cout << ("next milestone: day " + std::to_string(next_milestone(n))) << "\n";
  std::cout << ("days to go: " + std::to_string((next_milestone(n) - n))) << "\n";
  return 0;
}
