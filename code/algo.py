# Days Together Counter. Author: Amer Karim
def dfc(y: int, m: int, d: int) -> int:
    if m <= 2:
        y = y - 1
    era = y // 400
    yoe = y - era * 400
    mp = 9
    if m > 2:
        mp = m - 3
    else:
        mp = m + 9
    doy = (153 * mp + 2) // 5 + d - 1
    doe = yoe * 365 + yoe // 4 - yoe // 100 + doy
    return era * 146097 + doe - 719468

def next_milestone(days: int) -> int:
    a = (days // 100 + 1) * 100
    b = (days // 365 + 1) * 365
    if a < b:
        return a
    return b

def main():
    s = dfc(2023, 2, 14)
    e = dfc(2026, 12, 1)
    n = e - s
    print("days together: " + str(n))
    print("next milestone: day " + str(next_milestone(n)))
    print("days to go: " + str(next_milestone(n) - n))

main()
