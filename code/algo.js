// Days Together Counter. Author: Amer Karim
function dfc(y, m, d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  let era = Math.floor(y/400);
  let yoe = (y - (era * 400));
  let mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  let doy = ((Math.floor(((153 * mp) + 2)/5) + d) - 1);
  let doe = ((((yoe * 365) + Math.floor(yoe/4)) - Math.floor(yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
function next_milestone(days) {
  let a = ((Math.floor(days/100) + 1) * 100);
  let b = ((Math.floor(days/365) + 1) * 365);
  if ((a < b)) {
    return a;
  }
  return b;
}
function main() {
  let s = dfc(2023, 2, 14);
  let e = dfc(2026, 12, 1);
  let n = (e - s);
  console.log(("days together: " + String(n)));
  console.log(("next milestone: day " + String(next_milestone(n))));
  console.log(("days to go: " + String((next_milestone(n) - n))));
}
main();
