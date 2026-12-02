package sudoku.view;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

/**
 * Unit test for DifficultyEnum: each difficulty level must clear
 * a fixed number of fields from a fully solved board.
 */
class DifficultyEnumTest {

    // One test method, run once per row: difficulty name -> expected empty fields
    @ParameterizedTest(name = "{0} clears {1} fields")
    @CsvSource({"EASY, 30", "MEDIUM, 50", "HARD, 70"})
    void clearsExpectedNumberOfFields(DifficultyEnum difficulty, int expectedEmpty) {
        // Arrange: a fully solved 9x9 board, so no field is 0 yet
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        // Act: remove fields according to the difficulty
        difficulty.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        // Assert: count fields that are now empty (value 0)
        int empty = 0;
        for (int x = 0; x < SudokuBoard.BOARD_SIZE; x++) {
            for (int y = 0; y < SudokuBoard.BOARD_SIZE; y++) {
                if (board.getField(x, y).getValue() == 0) {
                    empty++;
                }
            }
        }
        assertEquals(expectedEmpty, empty);
    }
}