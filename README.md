# Days Together Counter

Counts the exact days since a special date and shows the next milestone.

An endless HTML5 canvas page (JavaScript): it keeps cycling through examples by itself, accepts your own input, saves it in localStorage, and pauses when the tab is hidden. `?warm=N` pre-runs N frames.

The algorithm is written once and shipped in five languages in `code/` (Python, C++, Go, Java, JavaScript). `bash code/run_all.sh` runs all five and checks that they print identical output. GitHub Actions runs the same check on every push.

## What the algorithm does
Converts a calendar date to a day number with the civil-from-days algorithm (era, year-of-era, day-of-year), subtracts two day numbers, then finds the next milestone (every 100 days, and each 365-day anniversary).

Built with JavaScript, HTML5 Canvas, Python, C++, Go, Java, GitHub Actions. Author: Amer Karim.
