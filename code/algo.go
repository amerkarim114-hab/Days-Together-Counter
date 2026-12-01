// Days Together Counter. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func dfc(y int, m int, d int) int {
  if (m <= 2) {
    y = (y - 1)
  }
  era := (y/400)
  yoe := (y - (era * 400))
  mp := 9
  if (m > 2) {
    mp = (m - 3)
  } else {
    mp = (m + 9)
  }
  doy := (((((153 * mp) + 2)/5) + d) - 1)
  doe := ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy)
  return (((era * 146097) + doe) - 719468)
}
func next_milestone(days int) int {
  a := (((days/100) + 1) * 100)
  b := (((days/365) + 1) * 365)
  if (a < b) {
    return a
  }
  return b
}
func main() {
  s := dfc(2023, 2, 14)
  e := dfc(2026, 12, 1)
  n := (e - s)
  fmt.Println(("days together: " + strconv.Itoa(n)))
  fmt.Println(("next milestone: day " + strconv.Itoa(next_milestone(n))))
  fmt.Println(("days to go: " + strconv.Itoa((next_milestone(n) - n))))
}

var _ = strconv.Itoa
