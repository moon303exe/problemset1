# Problem Set 1, problems 2 and 3 (optional)

Only static methods, every method at most 7-8 lines. Java 21.

## 2. Second-degree polynomial solver (`problemset.Polynomial`)

Commands are read from the standard input, one per line:

    CHANGE a TO 2.3
    REMOVE b
    INCREASE c BY 2.1
    PRINT
    DISCRIMINANT
    NUMBER_OF_DIFFERENT_ROOTS      (the spelling NUMBER_OF_DIFFFERENT_ROOTS also works)
    SOLVE
    EXIT

Run in IntelliJ: type the commands in the Run window, or use
`java -cp target/classes problemset.Polynomial < tests/poly_example.txt`

Example (`tests/poly_example.txt`):

    0.0*x^2+0.0*x+0.0          (PRINT, a, b, c are zero at the start)
    2.3*x^2+0.0*x+2.1          (PRINT after the changes)
    -19.32                     (DISCRIMINANT)
    0                          (NUMBER_OF_DIFFERENT_ROOTS)
    No real roots              (SOLVE)

## 3. Sudoku checker (`problemset.SudokuChecker`)

Input file: N (1..5), then N*N lines with N*N integers. Output: VALID or INVALID.

Run: `java -cp target/classes problemset.SudokuChecker tests/sudoku_valid_n3.txt`
(without argument it reads `input.txt`).

Tests: `tests/sudoku_valid_n1..n5.txt` give VALID, all `tests/sudoku_bad_*.txt` give INVALID.
